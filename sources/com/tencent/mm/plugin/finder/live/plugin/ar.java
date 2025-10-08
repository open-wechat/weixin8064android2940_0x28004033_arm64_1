package com.tencent.mm.plugin.finder.live.plugin;

import wq4.tr1;
import wq4.uh2;

/* loaded from: classes3.dex */
public final class ar implements rb2.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nr f106008a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f106009b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f106010c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f106011d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f106012e;

    public ar(nr nrVar, String str, boolean z16, long j16, String str2) {
        this.f106008a = nrVar;
        this.f106009b = str;
        this.f106010c = z16;
        this.f106011d = j16;
        this.f106012e = str2;
    }

    @Override // rb2.h0
    public void a(int i16, int i17, String str, uh2 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        nr.G1(this.f106008a, i16, i17, this.f106009b, resp.getString(1), null, 16, null);
        nr nrVar = this.f106008a;
        if (nrVar.f107612p.getLiveRole() == 0 && i16 == 0 && i17 == 0) {
            xd2.x xVar = ((qe2.z2) ((zd2.v0) nrVar.P0(zd2.v0.class)).business(qe2.z2.class)).f336339m;
            String str2 = this.f106009b;
            if (xVar != null && xVar.f422775a == 1) {
                tr1 tr1Var = xVar.f422778d;
                if (kotlin.jvm.internal.o.b(str2, tr1Var != null ? tr1Var.getString(4) : null)) {
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("finder_live_reply_lucky_comment", nrVar.f107635z, null, 25561);
                }
            }
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.Md((yc2.p0) mVarC, yc2.c4.f433783h, this.f106009b, null, 0, null, 28, null);
            nr.x1(nrVar, this.f106010c, this.f106011d, str2);
        }
        ks ksVar = nrVar.U;
        if (ksVar != null) {
            ksVar.a("sendFastCommentMsg", this.f106012e, i16, i17);
        }
    }
}
