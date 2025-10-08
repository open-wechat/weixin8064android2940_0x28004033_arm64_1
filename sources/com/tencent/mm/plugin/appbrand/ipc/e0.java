package com.tencent.mm.plugin.appbrand.ipc;

/* loaded from: classes8.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f73987d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f73988e;

    public e0(MMToClientEvent mMToClientEvent, String str, Object obj) {
        this.f73987d = str;
        this.f73988e = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        zc1.a0 a0Var = MMToClientEvent.f73966r;
        a0Var.getClass();
        String str = this.f73987d;
        if (str != null) {
            for (i0 i0Var : a0Var.c(str)) {
                if (i0Var != null) {
                    i0Var.a(this.f73988e);
                }
            }
        }
    }
}
