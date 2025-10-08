package com.tencent.mm.ipcinvoker;

import android.app.Application;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class e0 implements te0.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Application f64342a;

    public e0(Application application) {
        this.f64342a = application;
    }

    public void a(String str, Class cls) {
        q qVarB = q.b();
        String strA = af0.d.a(str, this.f64342a.getPackageName());
        qVarB.getClass();
        String str2 = strA + "/" + str;
        HashMap map = (HashMap) qVarB.f64388a;
        Class cls2 = (Class) map.get(str2);
        if (cls2 != null) {
            af0.c.c("IPC.IPCBridgeManager", "warning: override ipc service: %s -> %s", str2, cls2);
        }
        map.put(str2, cls);
    }
}
