package com.tencent.mm.ipcinvoker;

import android.os.Bundle;
import android.os.Parcelable;
import os4.j$$a;

/* loaded from: classes6.dex */
public class b extends ue0.b {
    public b(BaseIPCService baseIPCService) {
    }

    @Override // ue0.c
    public void Ie(Bundle bundle, String str, ue0.f fVar) {
        if (str == null || str.length() == 0) {
            af0.c.a("IPC.BaseIPCService", "invokeAsync failed, class is null or nil.", new Object[0]);
            return;
        }
        if (bundle == null) {
            af0.c.a("IPC.BaseIPCService", "invokeAsync failed, data is null.", new Object[0]);
            return;
        }
        bundle.setClassLoader(BaseIPCService.class.getClassLoader());
        Parcelable parcelable = bundle.getParcelable("__remote_task_data");
        String string = bundle.getString("__command_tag");
        j jVar = (j) v0.b(str, j.class);
        if (jVar == null) {
            af0.c.a("IPC.BaseIPCService", "invokeAsync failed, can not newInstance by class %s.", str);
            return;
        }
        af0.c.b("IPC.BaseIPCService", "invokeAsync in target process, before ThreadPool.post, clazz=%s", str);
        a aVar = new a(this, jVar, parcelable, fVar, str);
        r0 r0Var = r0.f64395b;
        af0.c.b("IPC.IPCInvokeLogic", "getThreadPoolDelegate", new Object[0]);
        h hVar = y.f64470c;
        if (string == null || string.isEmpty() || hVar == null) {
            r0.a(aVar);
        } else {
            ((rd5.t0) ((j$$a) hVar).f322184a).h(aVar, string);
        }
    }

    @Override // ue0.c
    public Bundle S4(Bundle bundle, String str) {
        if (str == null || str.length() == 0) {
            af0.c.a("IPC.BaseIPCService", "invokeSync failed, class is null or nil.", new Object[0]);
            return null;
        }
        if (bundle == null) {
            af0.c.a("IPC.BaseIPCService", "invokeSync failed, data is null.", new Object[0]);
            return null;
        }
        k0 k0Var = (k0) v0.b(str, k0.class);
        if (k0Var == null) {
            af0.c.a("IPC.BaseIPCService", "invokeSync failed, can not newInstance by class %s.", str);
            return null;
        }
        bundle.setClassLoader(BaseIPCService.class.getClassLoader());
        Parcelable parcelable = bundle.getParcelable("__remote_task_data");
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("__remote_task_result_data", (Parcelable) k0Var.invoke(parcelable));
        return bundle2;
    }
}
