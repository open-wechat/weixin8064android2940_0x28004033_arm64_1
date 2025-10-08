package com.tencent.mm.plugin.appbrand.report;

/* loaded from: classes8.dex */
public final class c1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g1 f82741d;

    /* renamed from: e */
    public final /* synthetic */ int f82742e;

    public c1(g1 g1Var, int i16) {
        this.f82741d = g1Var;
        this.f82742e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            g1.aa(this.f82741d, this.f82742e).k();
        } catch (Exception e16) {
            e16.getMessage();
        }
    }
}
