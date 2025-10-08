package com.tencent.mm.plugin.appbrand.widget.input;

/* loaded from: classes8.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o4 f86459d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f86460e;

    public y0(z0 z0Var, o4 o4Var, int i16) {
        this.f86459d = o4Var;
        this.f86460e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f86459d.f(this.f86460e);
    }
}
