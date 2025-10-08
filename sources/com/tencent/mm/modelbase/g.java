package com.tencent.mm.modelbase;

import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class g extends n1 {

    /* renamed from: d */
    public u0 f66540d = null;

    /* renamed from: e */
    public final n1 f66541e = this;

    /* renamed from: f */
    public final long f66542f;

    /* renamed from: g */
    public o f66543g;

    /* renamed from: h */
    public WeakReference f66544h;

    /* renamed from: i */
    public final i f66545i;

    /* renamed from: m */
    public final com.tencent.mm.network.l0 f66546m;

    public g(i iVar) {
        boolean z16 = x8.f182599a;
        this.f66542f = System.currentTimeMillis();
        this.f66546m = new h(this);
        this.f66545i = iVar;
    }

    public final void K(int i16, int i17, String str) {
        e65.u.j((e65.b) this.f66544h.get(), f.a(i16, i17, str, this.f66543g.f66621b.f66604a, this, this.f66545i));
    }

    @Override // com.tencent.mm.modelbase.n1
    public void callbackErrorIfNeed(final int i16, final int i17, final String str) {
        super.callbackErrorIfNeed(i16, i17, str);
        boolean zEquals = "1".equals(qy1.d.g().j("clicfg_cgi_async_resume_callback", "1", false, false));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Cgi", "doAsyncResumeCallback %s", Boolean.valueOf(zEquals));
        if (zEquals) {
            ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.modelbase.g$$a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f66547d.K(i16, i17, str);
                }
            }, "do_cgi_resume_callback");
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f66540d = u0Var;
        int iDispatch = dispatch(sVar, this.f66543g, this.f66546m);
        Integer numValueOf = Integer.valueOf(this.f66541e.hashCode());
        Integer numValueOf2 = Integer.valueOf(this.f66543g.f66623d);
        Integer numValueOf3 = Integer.valueOf(iDispatch);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Cgi", "Start doScene:%d func:%d netid:%d time:%d", numValueOf, numValueOf2, numValueOf3, Long.valueOf(System.currentTimeMillis() - this.f66542f));
        if (iDispatch < 0) {
            K(3, -1, "");
        }
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.network.v0 getReqResp() {
        com.tencent.mm.network.v0 reqResp = super.getReqResp();
        return reqResp != null ? reqResp : this.f66543g;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return this.f66543g.f66623d;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        this.f66545i.getClass();
        return 1;
    }
}
