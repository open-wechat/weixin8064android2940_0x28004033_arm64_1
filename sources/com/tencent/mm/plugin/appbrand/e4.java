package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class e4 extends ma5.g {
    public final /* synthetic */ String A;
    public final /* synthetic */ h3 B;

    public e4(h3 h3Var, String str) {
        this.B = h3Var;
        this.A = str;
    }

    @Override // e65.q, e65.g
    public synchronized e65.g a(f65.d dVar, e65.f fVar) {
        super.a(dVar, new d4(this, fVar, this));
        return this;
    }

    @Override // e65.q, e65.g
    public synchronized e65.g b(e65.f fVar) {
        f65.j jVar = f65.d.f226142a;
        a(f65.i.a(), fVar);
        return this;
    }

    @Override // e65.q, c65.a
    public void dead() {
        this.B.h("pipeline(%s) will be stopped", this.A);
        e(true);
    }
}
