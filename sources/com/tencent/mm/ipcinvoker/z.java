package com.tencent.mm.ipcinvoker;

import android.os.Bundle;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Class f64472d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f64473e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Parcelable f64474f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r f64475g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f64476h;

    public z(Class cls, String str, Parcelable parcelable, r rVar, String str2) {
        this.f64472d = cls;
        this.f64473e = str;
        this.f64474f = parcelable;
        this.f64475g = rVar;
        this.f64476h = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        b0 b0Var;
        StringBuilder sb6 = new StringBuilder("invokeAsync run, task=");
        Class cls = this.f64472d;
        sb6.append(cls);
        sb6.append(", proc=");
        String str = this.f64473e;
        sb6.append(str);
        boolean zA = false;
        af0.c.b("IPC.IPCInvoker", sb6.toString(), new Object[0]);
        boolean zB = y.b(str);
        Parcelable parcelable = this.f64474f;
        r rVar = this.f64475g;
        if (zB) {
            j jVar = (j) v0.a(cls, j.class);
            if (jVar == null) {
                af0.c.a("IPC.IPCInvoker", "invokeAsync failed, newInstance(%s) return null.", cls);
                return;
            } else {
                jVar.invoke(parcelable, rVar);
                return;
            }
        }
        d0.l(cls);
        ue0.c cVarA = q.b().a(str, false);
        if (cVarA == null) {
            af0.c.a("IPC.IPCInvoker", "invokeAsync failed, get bridge is null by process(%s).", str);
            if (rVar instanceof s) {
                ((s) rVar).d();
            }
            d0.l(null);
            return;
        }
        try {
            zA = af0.a.a(cls, ve0.a.class);
        } catch (Exception unused) {
        }
        if (rVar != null) {
            try {
                try {
                    b0Var = new b0(str, rVar, zA);
                } catch (Exception e16) {
                    af0.c.f2836a.a(3, "IPC.IPCInvoker", "invokeAsync failed, ipc invoke error : %s", e16);
                    if (rVar instanceof s) {
                        ((s) rVar).b(e16);
                    }
                    d0.l(null);
                    return;
                }
            } catch (Throwable th6) {
                d0.l(null);
                throw th6;
            }
        } else {
            b0Var = null;
        }
        String str2 = this.f64476h;
        Bundle bundle = new Bundle();
        bundle.putParcelable("__remote_task_data", parcelable);
        if (str2 != null) {
            bundle.putString("__command_tag", str2);
        }
        cVarA.Ie(bundle, cls.getName(), b0Var);
        d0.l(null);
    }
}
