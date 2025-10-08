package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.mm.plugin.finder.storage.a20;
import nt0.kc;
import org.json.JSONException;
import wq4.al2;
import wq4.kr2;
import wq4.lk2;

/* loaded from: classes9.dex */
public final class p9 {
    public p9(kotlin.jvm.internal.i iVar) {
    }

    public final int[] a(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
        kr2 kr2VarB0 = z8VarKe.b0("NotificationCenterLike", username);
        int i16 = kr2VarB0 != null ? kr2VarB0.f403373e : 0;
        kr2 kr2VarB02 = z8VarKe.b0("NotificationCenterComment", username);
        int i17 = kr2VarB02 != null ? kr2VarB02.f403373e : 0;
        kr2 kr2VarB03 = z8VarKe.b0("NotificationCenterFollow", username);
        int i18 = kr2VarB03 != null ? kr2VarB03.f403373e : 0;
        kr2 kr2VarB04 = z8VarKe.b0("AuthorProfileNotify", username);
        int i19 = kr2VarB04 != null ? kr2VarB04.f403373e : 0;
        kr2 kr2VarB05 = z8VarKe.b0("MemberNotificationCenterLike", username);
        int i26 = kr2VarB05 != null ? kr2VarB05.f403373e : 0;
        kr2 kr2VarB06 = z8VarKe.b0("MemberNotificationCenterComment", username);
        int i27 = kr2VarB06 != null ? kr2VarB06.f403373e : 0;
        kr2 kr2VarB07 = z8VarKe.b0("MemberNotificationCenterJoin", username);
        int i28 = kr2VarB07 != null ? kr2VarB07.f403373e : 0;
        kr2 kr2VarB08 = z8VarKe.b0("AuthorProfileMemberNotify", username);
        return new int[]{i16, i17, i18, i19, i26, i27, i28, kr2VarB08 != null ? kr2VarB08.f403373e : 0};
    }

    public final void b(String contextId, int i16, pp2.h9 dslRenderInfo) throws JSONException {
        kotlin.jvm.internal.o.g(contextId, "contextId");
        kotlin.jvm.internal.o.g(dslRenderInfo, "dslRenderInfo");
        if (((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().A()) {
            kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("FinderLiveEntrance");
            ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("FinderLiveEntrance");
            lk2 lk2Var = raVarI0 != null ? raVarI0.field_ctrInfo : null;
            if (kr2VarG0 == null || lk2Var == null) {
                return;
            }
            int i17 = (lk2Var.f404135e == 16 || kr2VarG0.f403372d == 6) ? 2 : 3;
            String str = "8001-" + kc.c();
            StringBuilder sb6 = new StringBuilder();
            ((v00.s) ((bc.n) bv4.n0.c(bc.n.class))).getClass();
            sb6.append(jg2.a.f279819a.a(0, 0));
            sb6.append('-');
            sb6.append(kc.c());
            String string = sb6.toString();
            fk2.q2 q2Var = fk2.q2.f230565a;
            kotlin.jvm.internal.o.d(raVarI0);
            fk2.q2.g(q2Var, "1", raVarI0, kr2VarG0, i17, contextId, i16, str, string, 0, dslRenderInfo, 256, null);
        }
    }

    public final void c(String contextId, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(contextId, "contextId");
        if (g12.g.f235098a.b() ? ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().z0() : ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().A()) {
            kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("NearbyEntrance");
            ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("NearbyEntrance");
            lk2 lk2Var = raVarI0 != null ? raVarI0.field_ctrInfo : null;
            if (kr2VarG0 == null || lk2Var == null) {
                return;
            }
            int i17 = (lk2Var.f404135e == 16 || kr2VarG0.f403372d == 6) ? 2 : 3;
            fk2.q2 q2Var = fk2.q2.f230565a;
            kotlin.jvm.internal.o.d(raVarI0);
            q2Var.e("1", raVarI0, kr2VarG0, i17, (192 & 16) != 0 ? "" : contextId, (192 & 32) != 0 ? 0 : i16, (192 & 64) != 0 ? 0 : 0, (192 & 128) != 0 ? 0 : 0);
        }
    }

    public final String d(String contextId, int i16, int i17, pp2.h9 dslRenderInfo) throws JSONException {
        kotlin.jvm.internal.o.g(contextId, "contextId");
        kotlin.jvm.internal.o.g(dslRenderInfo, "dslRenderInfo");
        if (!((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().f0()) {
            return null;
        }
        String strF = f("FinderEntrance", contextId, i16, i17, dslRenderInfo);
        f("FinderMentionEntrance", contextId, i16, i17, new pp2.h9(null, 0, false, null, 0, null, null, 127, null));
        return strF;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String f(java.lang.String r32, java.lang.String r33, int r34, int r35, pp2.h9 r36) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.p9.f(java.lang.String, java.lang.String, int, int, pp2.h9):java.lang.String");
    }

    public final void g(int i16, al2 contextObj, int i17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
        kr2 kr2VarG0 = z8VarKe.G0("TLFollow");
        ra raVarI0 = z8VarKe.I0("TLFollow");
        lk2 lk2Var = raVarI0 != null ? raVarI0.field_ctrInfo : null;
        if (kr2VarG0 == null || lk2Var == null) {
            return;
        }
        String str = lk2Var.f404138h;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        if (i16 == 2 && kotlin.jvm.internal.o.b(q9.f100005c, str2)) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3.ob((fk2.f3) mVarC, "2", 7, i16, 1, 0, 0, str2, null, lk2Var.C, contextObj, i17, z16 ? 1 : 0, 128, null);
        fk2.q2 q2Var = fk2.q2.f230565a;
        kotlin.jvm.internal.o.d(raVarI0);
        fk2.q2.h(q2Var, "2", raVarI0, kr2VarG0, i16, contextObj, z16 ? 1 : 0, i17, null, 0, 0, null, 0, null, 8064, null);
        if (i16 == 2) {
            q9.f100005c = str2;
        }
    }

    public final void h(int i16, al2 contextObj, int i17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
        kr2 kr2VarG0 = z8VarKe.G0("TLRecommendTab");
        ra raVarI0 = z8VarKe.I0("TLRecommendTab");
        lk2 lk2Var = raVarI0 != null ? raVarI0.field_ctrInfo : null;
        if (kr2VarG0 == null || lk2Var == null) {
            return;
        }
        String str = lk2Var.f404138h;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        if (i16 == 2 && kotlin.jvm.internal.o.b(q9.f100004b, str2)) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3.ob((fk2.f3) mVarC, "2", 8, i16, 1, 0, 0, str2, null, lk2Var.C, contextObj, i17, z16 ? 1 : 0, 128, null);
        fk2.q2 q2Var = fk2.q2.f230565a;
        kotlin.jvm.internal.o.d(raVarI0);
        fk2.q2.h(q2Var, "2", raVarI0, kr2VarG0, i16, contextObj, z16 ? 1 : 0, i17, null, 0, 0, null, 0, null, 8064, null);
        if (i16 == 2) {
            q9.f100004b = str2;
        }
    }

    public final void i(int i16, al2 contextObj) {
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
        kr2 kr2VarG0 = z8VarKe.G0("finder_tl_nearby_tab");
        ra raVarI0 = z8VarKe.I0("finder_tl_nearby_tab");
        lk2 lk2Var = raVarI0 != null ? raVarI0.field_ctrInfo : null;
        if (kr2VarG0 == null || lk2Var == null) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        String str = lk2Var.f404138h;
        if (str == null) {
            str = "";
        }
        fk2.f3.ob(f3Var, "2", 3, i16, 1, 1, 0, str, null, 0L, contextObj, 0, 0, 3456, null);
        fk2.q2 q2Var = fk2.q2.f230565a;
        kotlin.jvm.internal.o.d(raVarI0);
        fk2.q2.i(q2Var, "2", raVarI0, kr2VarG0, i16, contextObj, 0, null, 2, 0, com.tencent.mm.plugin.appbrand.jsapi.nfc.r.CTRL_INDEX, null);
    }

    public final void j(int i16, al2 contextObj, int i17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
        kr2 kr2VarG0 = z8VarKe.G0("finder_tl_hot_tab");
        ra raVarI0 = z8VarKe.I0("finder_tl_hot_tab");
        lk2 lk2Var = raVarI0 != null ? raVarI0.field_ctrInfo : null;
        if (kr2VarG0 == null || lk2Var == null) {
            return;
        }
        String str = lk2Var.f404138h;
        String str2 = str == null ? "" : str;
        if (i16 == 2 && kotlin.jvm.internal.o.b(q9.f100006d, str2)) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        String str3 = lk2Var.f404138h;
        String str4 = str2;
        fk2.f3.ob(f3Var, "2", 3, i16, 1, 2, 0, str3 == null ? "" : str3, null, 0L, contextObj, i17, z16 ? 1 : 0, 384, null);
        fk2.q2 q2Var = fk2.q2.f230565a;
        kotlin.jvm.internal.o.d(raVarI0);
        fk2.q2.h(q2Var, "2", raVarI0, kr2VarG0, i16, contextObj, z16 ? 1 : 0, i17, null, 0, 0, null, 0, null, 8064, null);
        if (i16 == 2) {
            q9.f100006d = str4;
        }
    }

    public final String k(int i16, al2 al2Var, String lastExposeTipsId) throws JSONException {
        String str;
        kotlin.jvm.internal.o.g(lastExposeTipsId, "lastExposeTipsId");
        pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
        kr2 kr2VarG0 = z8VarKe.G0("TLPersonalCenter");
        ra raVarI0 = z8VarKe.I0("TLPersonalCenter");
        lk2 lk2Var = raVarI0 != null ? raVarI0.field_ctrInfo : null;
        str = "";
        if (kr2VarG0 == null || lk2Var == null) {
            return "";
        }
        if (i16 == 1) {
            String str2 = lk2Var.f404138h;
            str = str2 != null ? str2 : "";
            if (kotlin.jvm.internal.o.b(lastExposeTipsId, str)) {
                return str;
            }
        }
        String str3 = str;
        fk2.q2 q2Var = fk2.q2.f230565a;
        kotlin.jvm.internal.o.d(raVarI0);
        fk2.q2.i(q2Var, "2", raVarI0, kr2VarG0, i16, al2Var, 0, null, 0, 0, 480, null);
        q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
        int i17 = bVarV2 != null ? bVarV2.field_systemMsgCount : 0;
        int i18 = ((Number) a20.f118939a.Z().p()).intValue() == 1 ? 0 : 2;
        if (i17 > 0) {
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3.ob((fk2.f3) mVarC, "2", 4, i16, 1, i18, i17, null, null, 0L, al2Var, 0, 0, 3520, null);
        } else {
            kr2 kr2VarG02 = z8VarKe.G0("Personal_Center_FavList_Entrance");
            ra raVarI02 = z8VarKe.I0("Personal_Center_FavList_Entrance");
            lk2 lk2Var2 = raVarI02 != null ? raVarI02.field_ctrInfo : null;
            if (kr2VarG02 != null && lk2Var2 != null) {
                bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                fk2.f3.ob((fk2.f3) mVarC2, "2", 6, i16, 1, 0, 0, null, null, 0L, al2Var, 0, 0, 3520, null);
                kotlin.jvm.internal.o.d(raVarI02);
                fk2.q2.i(q2Var, "2", raVarI02, kr2VarG02, i16, al2Var, 0, null, 0, 0, 480, null);
            }
            kr2 kr2VarG03 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("TLCamera");
            ra raVarI03 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("TLCamera");
            if (kr2VarG03 != null && raVarI03 != null) {
                bv4.m mVarC3 = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                fk2.f3.ob((fk2.f3) mVarC3, "2", 2, i16, 1, 1, 0, null, null, 0L, al2Var, 0, 0, 3520, null);
                fk2.q2.i(q2Var, "2", raVarI03, kr2VarG03, i16, al2Var, 0, null, 0, 0, 480, null);
            }
        }
        return str3;
    }

    public final void l(int i16, al2 al2Var, int i17, String clickSubTabContext) throws JSONException {
        String string;
        String string2;
        kotlin.jvm.internal.o.g(clickSubTabContext, "clickSubTabContext");
        pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
        kr2 kr2VarG0 = z8VarKe.G0("NearbyLiveTab");
        ra raVarI0 = z8VarKe.I0("NearbyLiveTab");
        lk2 lk2Var = raVarI0 != null ? raVarI0.field_ctrInfo : null;
        if (kr2VarG0 == null || lk2Var == null) {
            return;
        }
        String str = lk2Var.f404138h;
        String str2 = str == null ? "" : str;
        if (i16 == 2 && kotlin.jvm.internal.o.b(q9.f100013k, str2)) {
            return;
        }
        String str3 = (al2Var == null || (string2 = al2Var.getString(1)) == null) ? "" : string2;
        String str4 = (al2Var == null || (string = al2Var.getString(2)) == null) ? "" : string;
        fk2.q2 q2Var = fk2.q2.f230565a;
        kotlin.jvm.internal.o.d(raVarI0);
        fk2.q2.g(q2Var, "9", raVarI0, kr2VarG0, i16, str3, i17, str4, clickSubTabContext, 0, null, 768, null);
        if (i16 == 2) {
            q9.f100013k = str2;
        }
    }

    public final void m(int i16, al2 al2Var) throws JSONException {
        pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
        kr2 kr2VarG0 = z8VarKe.G0("NearbyPeopleTab");
        ra raVarI0 = z8VarKe.I0("NearbyPeopleTab");
        lk2 lk2Var = raVarI0 != null ? raVarI0.field_ctrInfo : null;
        if (kr2VarG0 == null || lk2Var == null) {
            return;
        }
        String str = lk2Var.f404138h;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        if (i16 == 3 && kotlin.jvm.internal.o.b(q9.f100014l, str2)) {
            return;
        }
        fk2.q2 q2Var = fk2.q2.f230565a;
        kotlin.jvm.internal.o.d(raVarI0);
        fk2.q2.i(q2Var, "9", raVarI0, kr2VarG0, i16, al2Var, 0, null, 0, 0, 480, null);
        if (i16 == 3) {
            q9.f100014l = str2;
        }
    }

    public final void n(int i16, al2 al2Var) throws JSONException {
        pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
        kr2 kr2VarG0 = z8VarKe.G0("NearbyFeedTab");
        ra raVarI0 = z8VarKe.I0("NearbyFeedTab");
        lk2 lk2Var = raVarI0 != null ? raVarI0.field_ctrInfo : null;
        if (kr2VarG0 == null || lk2Var == null) {
            return;
        }
        String str = lk2Var.f404138h;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        if (i16 == 2 && kotlin.jvm.internal.o.b(q9.f100012j, str2)) {
            return;
        }
        fk2.q2 q2Var = fk2.q2.f230565a;
        kotlin.jvm.internal.o.d(raVarI0);
        fk2.q2.i(q2Var, "9", raVarI0, kr2VarG0, i16, al2Var, 0, null, 0, 0, 480, null);
        if (i16 == 2) {
            q9.f100012j = str2;
        }
    }
}
