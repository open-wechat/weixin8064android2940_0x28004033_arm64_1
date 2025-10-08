package com.tencent.mm.plugin.webview.luggage;

/* loaded from: classes6.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f172170d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f172171e;

    public e1(e0 e0Var, boolean z16) {
        this.f172171e = e0Var;
        this.f172170d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f172171e.p(this.f172170d);
    }
}
