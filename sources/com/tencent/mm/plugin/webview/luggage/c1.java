package com.tencent.mm.plugin.webview.luggage;

/* loaded from: classes6.dex */
public class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f172119d;

    public c1(e0 e0Var) {
        this.f172119d = e0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        zc.k kVar = (zc.k) ((zc.u) this.f172119d.f443408f).f443449a.f443459d.peek();
        if (kVar == null || !(kVar instanceof e0)) {
            return;
        }
        ((e0) kVar).l();
    }
}
