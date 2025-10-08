package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes10.dex */
public final class r1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f164285d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f164286e;

    public r1(t1 t1Var, int i16) {
        this.f164285d = t1Var;
        this.f164286e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f164285d.g(this.f164286e, false);
    }
}
