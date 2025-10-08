package com.tencent.mm.ipcinvoker;

/* loaded from: classes6.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f64355d;

    public g0(String str) {
        this.f64355d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVarB = q.b();
        qVarB.getClass();
        String str = this.f64355d;
        if (y.b(str)) {
            af0.c.b("IPC.IPCBridgeManager", "the same process(%s), do not need to build IPCBridge.", str);
        } else {
            qVarB.a(str, false);
        }
    }
}
