package com.tencent.mm.plugin.finder.convert;

/* loaded from: classes2.dex */
public final class bh extends h42.d {

    /* renamed from: g */
    public final /* synthetic */ ji f97446g;

    public bh(ji jiVar) {
        this.f97446g = jiVar;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        boolean z16 = ev5 instanceof h42.u;
        ji jiVar = this.f97446g;
        if (z16 && ((h42.u) ev5).f258976d == 1) {
            zc1.k0.b(new xg(ev5, jiVar));
            return;
        }
        if (ev5 instanceof h42.s) {
            int i16 = ((h42.s) ev5).f258965d;
            if (i16 == 6 || i16 == 5 || i16 == 0) {
                ah0.v.V(new yg(jiVar, ev5));
                if (i16 == 0) {
                    ah0.v.V(new zg(jiVar, ev5));
                }
            }
            ah0.v.V(new ah(jiVar, ev5));
        }
    }
}
