package com.tencent.mm.plugin.finder.view;

/* loaded from: classes3.dex */
public final class nb {

    /* renamed from: b */
    public static o55.r f124669b;

    /* renamed from: c */
    public static tw4.d5 f124670c;

    /* renamed from: a */
    public static final nb f124668a = new nb();

    /* renamed from: d */
    public static final oh5.g f124671d = oh5.h.a(hb.f124314d);

    public final boolean a() {
        o55.r rVar = f124669b;
        boolean z16 = true;
        if (rVar != null && rVar.d()) {
            o55.r rVar2 = f124669b;
            if (rVar2 != null) {
                rVar2.a();
            }
            tw4.d5 d5Var = f124670c;
            if (d5Var != null) {
                d5Var.dismiss();
            }
        } else {
            z16 = false;
        }
        f124669b = null;
        return z16;
    }

    public final boolean b() {
        o55.r rVar = f124669b;
        return rVar != null && rVar.d();
    }

    public final void c(int i16, eb ebVar, qb2.fd fdVar) {
        if (md2.k4.f304092a.A1()) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Zb(i16, fdVar);
            return;
        }
        boolean z16 = false;
        if (ebVar != null && ebVar.f124119f) {
            z16 = true;
        }
        if (z16) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Mb(i16, 1, ebVar.f124120g, ebVar.f124121h);
        } else {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Qb(i16, fdVar);
        }
    }

    public final void d(int i16, int i17) {
        lf0.g gVar = new lf0.g();
        gVar.o("type", i16);
        gVar.o(oa.b.SOURCE, 1);
        gVar.o("identity", i17);
        qb2.nc ncVar = qb2.nc.f334681a;
        tb2.e eVar = qb2.nc.E;
        int i18 = 0;
        if (eVar != null && ((zd2.v0) eVar.a(zd2.v0.class)).E3()) {
            i18 = 1;
        }
        gVar.o("display_type", i18 ^ 1);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        if (md2.k4.f304092a.A1()) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.Y1, string, null, 4, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.p0.Ma((yc2.p0) mVarC2, yc2.q3.A2, string, 0L, null, null, null, null, null, 252, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:409:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:479:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(tw4.n4 r36, tw4.t4 r37, android.widget.PopupWindow.OnDismissListener r38, com.tencent.mm.plugin.finder.view.eb r39, com.tencent.mm.plugin.finder.view.db r40, qb2.fd r41) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1486
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.nb.e(tw4.n4, tw4.t4, android.widget.PopupWindow$OnDismissListener, com.tencent.mm.plugin.finder.view.eb, com.tencent.mm.plugin.finder.view.db, qb2.fd):void");
    }
}
