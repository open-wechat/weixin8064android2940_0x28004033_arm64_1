package com.tencent.mm.plugin.webview.model;

/* loaded from: classes6.dex */
public class w1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f173093d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x1 f173094e;

    public w1(x1 x1Var, int i16) {
        this.f173094e = x1Var;
        this.f173093d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        vk4.b bVar = vk4.b.INSTANCE;
        x1 x1Var = this.f173094e;
        if (this.f173093d == 1) {
            ((com.tencent.mm.plugin.webview.core.n2) x1Var.f173125a).d();
            String str = x1Var.f173126b;
            bVar.a(str == null ? "" : str, g2.f172853a, 0, 1, 0, 0, x1Var.f173127c);
        } else {
            ((com.tencent.mm.plugin.webview.core.n2) x1Var.f173125a).b(x1Var.f173128d, 9);
            String str2 = x1Var.f173126b;
            bVar.a(str2 == null ? "" : str2, g2.f172853a, 1, 1, 0, 0, x1Var.f173127c);
        }
        bVar.b(1, (int) (System.currentTimeMillis() - g2.f172853a), x1Var.f173127c);
    }
}
