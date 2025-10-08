package com.tencent.mm.plugin.finder.live.plugin;

import wq4.or1;
import wq4.tr1;
import wq4.uh2;

/* loaded from: classes3.dex */
public final class br implements rb2.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nr f106139a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f106140b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f106141c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f106142d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f106143e;

    public br(nr nrVar, String str, boolean z16, long j16, String str2) {
        this.f106139a = nrVar;
        this.f106140b = str;
        this.f106141c = z16;
        this.f106142d = j16;
        this.f106143e = str2;
    }

    @Override // rb2.h0
    public void a(int i16, int i17, String str, uh2 resp) {
        or1 or1Var;
        kotlin.jvm.internal.o.g(resp, "resp");
        nr nrVar = this.f106139a;
        String str2 = this.f106140b;
        nr.G1(nrVar, i16, i17, str2.toString(), resp.getString(1), null, 16, null);
        nr nrVar2 = this.f106139a;
        if (nrVar2.f107612p.getLiveRole() == 0 && i16 == 0 && i17 == 0) {
            xd2.x xVar = ((qe2.z2) nrVar2.P0(qe2.z2.class)).f336339m;
            if (xVar != null && xVar.f422775a == 1) {
                tr1 tr1Var = xVar.f422778d;
                if (kotlin.jvm.internal.o.b(str2, (tr1Var == null || (or1Var = (or1) tr1Var.getCustom(5)) == null) ? null : or1Var.getString(1))) {
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("finder_live_reply_lucky_comment", nrVar2.f107635z, null, 25561);
                }
            }
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.Md((yc2.p0) mVarC, yc2.c4.f433783h, str2.toString(), null, 0, null, 28, null);
            nr.x1(nrVar2, this.f106141c, this.f106142d, str2);
        }
        ks ksVar = nrVar2.U;
        if (ksVar != null) {
            ksVar.a("sendNormalMsg", this.f106143e, i16, i17);
        }
    }
}
