package com.tencent.mm.pluginsdk.ui;

/* loaded from: classes9.dex */
public class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1 f180487d;

    public o1(t1 t1Var) {
        this.f180487d = t1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f180487d.invalidateSelf();
    }
}
