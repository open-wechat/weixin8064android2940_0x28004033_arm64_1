package com.tencent.mm.plugin.appbrand;

/* loaded from: classes6.dex */
public class y7 implements r11.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f86905d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k6 f86906e;

    public y7(k6 k6Var, Runnable runnable) {
        this.f86906e = k6Var;
        this.f86905d = runnable;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        if (r11.b.DESTROYED == bVar) {
            this.f86905d.run();
        }
    }
}
