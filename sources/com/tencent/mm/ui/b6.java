package com.tencent.mm.ui;

import wq4.f96;
import wq4.fa6;
import wq4.kr2;

/* loaded from: classes9.dex */
public final class b6 {

    /* renamed from: a, reason: collision with root package name */
    public final FindMoreFriendsUI f185615a;

    /* renamed from: b, reason: collision with root package name */
    public String f185616b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f185617c;

    /* renamed from: d, reason: collision with root package name */
    public final at4.a f185618d;

    public b6(FindMoreFriendsUI findMoreFriendsUI) {
        kotlin.jvm.internal.o.g(findMoreFriendsUI, "findMoreFriendsUI");
        this.f185615a = findMoreFriendsUI;
        this.f185618d = new z5(this);
    }

    public static final kr2 a(b6 b6Var, boolean z16, boolean z17, pp2.z8 z8Var, f96 f96Var) {
        kr2 kr2VarG0;
        b6Var.getClass();
        kr2 kr2Var = null;
        if (z16) {
            kr2 kr2VarG02 = z8Var.G0("NewLife.MentionEntrance");
            if (kr2VarG02 != null) {
                int i16 = kr2VarG02.f403373e;
                if (i16 > 0) {
                    f96Var.f398894d += i16;
                }
                kr2Var = kr2VarG02;
            }
            kr2 kr2VarG03 = z8Var.G0("NewLife.OfficialMsgEntrance");
            if (kr2VarG03 != null) {
                int i17 = kr2VarG03.f403373e;
                if (i17 > 0) {
                    f96Var.f398894d += i17;
                }
                kr2Var = kr2VarG03;
            }
        }
        if (!z17 || (kr2VarG0 = z8Var.G0("K1k.MentionEntrance")) == null) {
            return kr2Var;
        }
        int i18 = kr2VarG0.f403373e;
        if (i18 > 0) {
            f96Var.f398894d += i18;
        }
        return kr2VarG0;
    }

    public final boolean b(com.tencent.mm.plugin.finder.extension.reddot.ra raVar, kr2 kr2Var, fa6 fa6Var) {
        return raVar != null && kr2Var != null && ((wb3.v) ((f60.v) bv4.n0.c(f60.v.class))).da() && (fa6Var == null || ((long) raVar.N.getInteger(5)) * 1000 >= fa6Var.f398937r);
    }

    public final void c(TopStoryIconViewTipPreference preference) {
        kotlin.jvm.internal.o.g(preference, "preference");
        int i16 = f60.y.E0;
        ft4.f fVarMa = ((wb3.v) ((f60.v) bv4.n0.c(f60.v.class))).ma();
        if (fVarMa == null) {
            ((rd5.t0) rd5.t0.f344539d).B(new a6(this, preference));
            return;
        }
        fVarMa.o0(this.f185615a, this.f185618d);
        fVarMa.v(new g60.a());
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_topstory_reddot_check_disable, false);
        if (this.f185617c || zNa) {
            return;
        }
        this.f185617c = true;
        if (((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).ke().I0("NewLife.Entrance") != null) {
            fVarMa.v(new g60.i(null, false, null, "FindMoreTopStoryRedLogic init", 7, null));
        }
    }

    public final void d(TopStoryIconViewTipPreference preference) {
        kotlin.jvm.internal.o.g(preference, "preference");
        e(preference, false, false, null, null, null, null, null, null, "", new f96(), "", this.f185615a.f185060t.f221314g);
    }

    /* JADX WARN: Removed duplicated region for block: B:207:0x0605  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x06f7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0211 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0212  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(com.tencent.mm.ui.TopStoryIconViewTipPreference r40, boolean r41, boolean r42, com.tencent.mm.plugin.finder.extension.reddot.ra r43, com.tencent.mm.plugin.finder.extension.reddot.ra r44, com.tencent.mm.plugin.finder.extension.reddot.ra r45, com.tencent.mm.plugin.finder.extension.reddot.ra r46, wq4.kr2 r47, wq4.kr2 r48, java.lang.String r49, wq4.f96 r50, java.lang.String r51, boolean r52) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2090
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.b6.e(com.tencent.mm.ui.TopStoryIconViewTipPreference, boolean, boolean, com.tencent.mm.plugin.finder.extension.reddot.ra, com.tencent.mm.plugin.finder.extension.reddot.ra, com.tencent.mm.plugin.finder.extension.reddot.ra, com.tencent.mm.plugin.finder.extension.reddot.ra, wq4.kr2, wq4.kr2, java.lang.String, wq4.f96, java.lang.String, boolean):void");
    }
}
