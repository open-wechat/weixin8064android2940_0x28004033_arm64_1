package com.tencent.mm.modelbase;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public class f3 extends n1 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f66531d = null;

    /* renamed from: e, reason: collision with root package name */
    public final n1 f66532e = this;

    /* renamed from: f, reason: collision with root package name */
    public final long f66533f;

    /* renamed from: g, reason: collision with root package name */
    public int f66534g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.network.l0 f66535h;

    /* renamed from: i, reason: collision with root package name */
    public final e4 f66536i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ o f66537m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Executor f66538n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ h3 f66539o;

    public f3(o oVar, Executor executor, h3 h3Var) {
        this.f66537m = oVar;
        this.f66538n = executor;
        this.f66539o = h3Var;
        boolean z16 = x8.f182599a;
        this.f66533f = System.currentTimeMillis();
        this.f66534g = 0;
        this.f66535h = new d3(this);
        this.f66536i = new e4(c3.f66497a.getLooper(), (d4) new e3(this), false);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f66531d = u0Var;
        com.tencent.mm.network.l0 l0Var = this.f66535h;
        o oVar = this.f66537m;
        int iDispatch = dispatch(sVar, oVar, l0Var);
        n1 n1Var = this.f66532e;
        Integer numValueOf = Integer.valueOf(n1Var.hashCode());
        Integer numValueOf2 = Integer.valueOf(oVar.f66623d);
        Integer numValueOf3 = Integer.valueOf(iDispatch);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RunCgi", "Start doScene:%d func:%d netid:%d time:%d", numValueOf, numValueOf2, numValueOf3, Long.valueOf(System.currentTimeMillis() - this.f66533f));
        h3 h3Var = this.f66539o;
        if (h3Var != null) {
            if (iDispatch < 0) {
                c3.a(this.f66538n, h3Var, 3, -1, "", this.f66537m, n1Var);
            } else {
                this.f66536i.c(60000L, 60000L);
            }
        }
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.network.v0 getReqResp() {
        com.tencent.mm.network.v0 reqResp = super.getReqResp();
        return reqResp != null ? reqResp : this.f66537m;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return this.f66537m.f66623d;
    }
}
