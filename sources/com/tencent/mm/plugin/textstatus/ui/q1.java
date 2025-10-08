package com.tencent.mm.plugin.textstatus.ui;

/* loaded from: classes10.dex */
public final class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f164252d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f164253e;

    public q1(t1 t1Var, int i16) {
        this.f164252d = t1Var;
        this.f164253e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f164252d.g(this.f164253e, false);
    }
}
