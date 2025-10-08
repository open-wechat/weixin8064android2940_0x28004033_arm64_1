package com.tencent.mm.ui.chatting.viewitems;

import java.util.Map;
import wq4.s12;

/* loaded from: classes2.dex */
public final class p implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s12 f192020a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f192021b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f192022c;

    public p(s12 s12Var, kotlin.jvm.internal.f0 f0Var, String str) {
        this.f192020a = s12Var;
        this.f192021b = f0Var;
        this.f192022c = str;
    }

    @Override // tq1.a
    public final Map b(String str) {
        long j16;
        oh5.l[] lVarArr = new oh5.l[6];
        if (this.f192020a.getInteger(13) == 1) {
            ((n40.n) ((o40.j) bv4.n0.c(o40.j.class))).getClass();
            yc2.s1 s1Var = yc2.s1.f434493e;
            j16 = 1;
        } else {
            ((n40.n) ((o40.j) bv4.n0.c(o40.j.class))).getClass();
            yc2.s1 s1Var2 = yc2.s1.f434493e;
            j16 = 2;
        }
        lVarArr[0] = new oh5.l("live_enter_status", Long.valueOf(j16));
        lVarArr[1] = new oh5.l("behaviour_session_id", ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya());
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        lVarArr[2] = new oh5.l("finder_context_id", fx1.b.c());
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        lVarArr[3] = new oh5.l("finder_tab_context_id", fx1.b.d());
        lVarArr[4] = new oh5.l("live_share_type", Integer.valueOf(this.f192021b.f292775d));
        lVarArr[5] = new oh5.l("share_username", this.f192022c);
        return ph5.c1.j(lVarArr);
    }
}
