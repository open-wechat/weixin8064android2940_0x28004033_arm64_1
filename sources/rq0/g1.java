package rq0;

import com.tencent.mm.modelgeo.Addr;

/* loaded from: classes.dex */
public final class g1 implements o20.e {

    /* renamed from: a */
    public final /* synthetic */ kotlinx.coroutines.q f347948a;

    public g1(kotlinx.coroutines.q qVar) {
        this.f347948a = qVar;
    }

    @Override // o20.e
    public void onLocationAddr(Addr addr) {
        com.tencent.mm.sdk.platformtools.m2.j("LocationUIC", "onLocationAddr: addr " + addr, null);
        ((ru0.g) ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).aa()).c(this);
        ao0.q.a(this.f347948a, addr);
    }
}
