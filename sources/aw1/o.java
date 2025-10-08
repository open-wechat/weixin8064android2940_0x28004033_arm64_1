package aw1;

import yv1.m0;
import yv1.t0;
import yv1.v0;

/* loaded from: classes10.dex */
public class o extends v0 {

    /* renamed from: d, reason: collision with root package name */
    public final p f10076d;

    /* renamed from: e, reason: collision with root package name */
    public final n f10077e;

    public o(mv1.d dVar, c cVar) {
        this.f10076d = null;
        this.f10077e = null;
        nh5.a.d(null, dVar);
        nh5.a.d(null, cVar);
        this.f10076d = new p(dVar);
        this.f10077e = new n(cVar);
    }

    @Override // yv1.w0
    public m0 A9() {
        n nVar = this.f10077e;
        nh5.a.d(null, nVar);
        return nVar;
    }

    @Override // yv1.w0
    public t0 getReqObj() {
        p pVar = this.f10076d;
        nh5.a.d(null, pVar);
        return pVar;
    }
}
