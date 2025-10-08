package md2;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.text.format.DateFormat;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.common.Scopes;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.pa;
import dz0.w6;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.j9;
import tw4.u7;
import wq4.hp1;
import wq4.hy1;
import wq4.ig1;
import wq4.jg1;
import wq4.k91;
import wq4.la0;
import wq4.lh1;
import wq4.q04;
import wq4.rv1;
import wq4.wb0;
import wq4.xz3;
import x52.nl;

/* loaded from: classes3.dex */
public final class j4 {

    /* renamed from: d */
    public static boolean f304082d;

    /* renamed from: a */
    public static final j4 f304079a = new j4();

    /* renamed from: b */
    public static final oh5.g f304080b = oh5.h.a(d4.f303999d);

    /* renamed from: c */
    public static final oh5.g f304081c = oh5.h.a(c4.f303986d);

    /* renamed from: e */
    public static final String f304083e = "https://dldir1v6.qq.com/weixin/checkresupdate/heart_9dad86cce3344f11ba624759a5a73420.png";

    public static final JSONObject L(List list) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Iterator it = list.iterator();
        long j16 = 0;
        while (it.hasNext()) {
            xz3 xz3Var = (xz3) it.next();
            jSONObject.put(xz3Var.getString(0), xz3Var.getLong(1) - j16);
            j16 = xz3Var.getLong(1);
        }
        return jSONObject;
    }

    public static /* synthetic */ lh1 d(j4 j4Var, hy1 hy1Var, LinkedList linkedList, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            hy1Var = null;
        }
        if ((i16 & 2) != 0) {
            linkedList = null;
        }
        return j4Var.c(hy1Var, linkedList);
    }

    public static /* synthetic */ void k(j4 j4Var, View view, int i16, int i17, long j16, di5.l lVar, int i18, Object obj) {
        if ((i18 & 8) != 0) {
            j16 = 300;
        }
        long j17 = j16;
        if ((i18 & 16) != 0) {
            lVar = null;
        }
        j4Var.j(view, i16, i17, j17, lVar);
    }

    public static /* synthetic */ String r(j4 j4Var, long j16, Boolean bool, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            bool = Boolean.FALSE;
        }
        Boolean bool2 = bool;
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        boolean z18 = z16;
        if ((i16 & 8) != 0) {
            z17 = false;
        }
        return j4Var.q(j16, bool2, z18, z17);
    }

    public static final String s(kotlin.jvm.internal.h0 h0Var, boolean z16, long j16, kotlin.jvm.internal.h0 h0Var2, Boolean bool) {
        String str = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getStringArray(R.array.ae)[(((Calendar) h0Var.f292782d).get(7) + 5) % 7];
        if (!kotlin.jvm.internal.o.b(bool, Boolean.FALSE)) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append((Object) DateFormat.format(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.fc2), j16));
            sb6.append(h0Var2.f292782d);
            return sb6.toString();
        }
        if (z16) {
            StringBuilder sb7 = new StringBuilder();
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            sb7.append(context.getString(R.string.dc4, DateFormat.format(context.getString(R.string.fc2), j16), str));
            sb7.append(h0Var2.f292782d);
            return sb7.toString();
        }
        StringBuilder sb8 = new StringBuilder();
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        sb8.append(context2.getString(R.string.dc5, DateFormat.format(context2.getString(R.string.fc2), j16)));
        sb8.append(h0Var2.f292782d);
        return sb8.toString();
    }

    public static String t(j4 j4Var, rv1 noticeInfo, int i16, boolean z16, boolean z17, boolean z18, int i17, Object obj) throws Resources.NotFoundException {
        if ((i17 & 2) != 0) {
            i16 = 0;
        }
        if ((i17 & 4) != 0) {
            z16 = false;
        }
        boolean z19 = (i17 & 8) != 0 ? true : z17;
        boolean z26 = (i17 & 16) != 0 ? false : z18;
        j4Var.getClass();
        kotlin.jvm.internal.o.g(noticeInfo, "noticeInfo");
        if (noticeInfo.getInteger(20) == 1) {
            return j4Var.v(noticeInfo.getInteger(0) * 1000);
        }
        String strQ = j4Var.q(noticeInfo.getInteger(0) * 1000, Boolean.valueOf(z16), z19, z26);
        if (i16 != 0) {
            strQ = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(i16, strQ);
        }
        kotlin.jvm.internal.o.d(strQ);
        return strQ;
    }

    public static final oh5.l u(kotlin.jvm.internal.h0 h0Var, boolean z16, String str, long j16, kotlin.jvm.internal.h0 h0Var2, Boolean bool) {
        return kotlin.jvm.internal.o.b(bool, Boolean.FALSE) ? z16 ? new oh5.l(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.dc4, DateFormat.format(str, j16), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getStringArray(R.array.ae)[(((Calendar) h0Var.f292782d).get(7) + 5) % 7]), h0Var2.f292782d) : new oh5.l(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.dc5, DateFormat.format(str, j16)), h0Var2.f292782d) : new oh5.l(DateFormat.format(str, j16).toString(), h0Var2.f292782d);
    }

    public final long A() {
        Calendar calendar = Calendar.getInstance();
        kotlin.jvm.internal.o.f(calendar, "getInstance(...)");
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(11, 0);
        calendar.set(13, 0);
        calendar.set(12, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public final int B(int i16) {
        nl nlVar = nl.f420402a;
        Object objP = ((o32.g) ((oh5.n) nl.W).getValue()).p();
        if (!(((Number) objP).intValue() > 0)) {
            objP = null;
        }
        Integer num = (Integer) objP;
        if (num == null) {
            return i16;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 1) {
            return 71;
        }
        if (iIntValue == 2) {
            return 81;
        }
        if (iIntValue == 3) {
            return 91;
        }
        if (iIntValue != 4) {
            return i16;
        }
        return 101;
    }

    public final boolean C(BaseFinderFeed item) {
        kotlin.jvm.internal.o.g(item, "item");
        return item.getFeedObject().getMediaType() == 9;
    }

    public final boolean D(tb2.e buContext) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        long jT = ((zd2.v0) buContext.a(zd2.v0.class)).P4 ? rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_GAME_LIVE_FUNC_SWITCH_FLAG_LONG_SYNC, 0L) : rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_FUNC_SWITCH_FLAG_LONG_SYNC, 0L);
        x52.c2 c2Var = x52.c2.f420104a;
        oh5.g gVar = x52.c2.F;
        boolean zY = true;
        if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() == -1) {
            zY = ah0.v.y((int) jT, 1);
        } else if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() != 1) {
            zY = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderUtil2", "flag = " + jT + " , localConfig = " + ((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() + " , result = " + zY, null);
        return zY;
    }

    public final boolean E() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return vs4.c.a();
    }

    public final boolean F(boolean z16) {
        long jT = z16 ? rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_GAME_LIVE_FUNC_SWITCH_FLAG_LONG_SYNC, 0L) : rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_FUNC_SWITCH_FLAG_LONG_SYNC, 0L);
        x52.c2 c2Var = x52.c2.f420104a;
        oh5.g gVar = x52.c2.L;
        boolean zY = ((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() == -1 ? ah0.v.y((int) jT, 64) : ((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() == 1;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderUtil2", "[isVipLiveEnable] flag = " + jT + " , localConfig = " + ((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() + " , result = " + zY, null);
        return zY;
    }

    public final void G(String bizUsername, String finderUsername, Context context, long j16, String liveId, int i16) {
        kotlin.jvm.internal.o.g(bizUsername, "bizUsername");
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liveId, "liveId");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderUtil2", "#liveJumpToBizContactProfile bizUsername=" + bizUsername + " sessionId=" + j16 + " liveId=" + liveId + " subScene=" + i16, null);
        if (bizUsername.length() == 0) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", bizUsername);
        intent.putExtra("Contact_Scene", 208);
        intent.putExtra("Contact_Sub_Scene", i16);
        intent.putExtra("force_get_contact", true);
        intent.putExtra("Contact_Finder_Buffer", ux1.o.f376758a.b(finderUsername));
        intent.putExtra("key_use_new_contact_profile", true);
        intent.putExtra("Contact_Scene_Note", liveId);
        intent.putExtra("biz_profile_tab_type", 1);
        intent.putExtra("biz_profile_enter_from_finder", true);
        oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
    }

    public final void H() {
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderUtil2", "loadPagLib account is not ready", null);
            return;
        }
        nl nlVar = nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) nl.C0).getValue()).p()).intValue() != 0) {
            I();
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).g(f4.f304040d);
    }

    public final void I() {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.B(1279L, 200L, 1L);
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderUtil2", "loadPagLib result:" + com.tencent.mm.plugin.expansions.i0.g("pag"), null);
        g0Var.B(1279L, 201L, 1L);
    }

    /* JADX WARN: Removed duplicated region for block: B:271:0x03db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean J(android.content.Context r30, com.tencent.mm.protocal.protobuf.FinderObject r31, android.view.View r32) {
        /*
            Method dump skipped, instructions count: 1200
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.j4.J(android.content.Context, com.tencent.mm.protocal.protobuf.FinderObject, android.view.View):boolean");
    }

    public final void K(String commentScene, long j16, String sessionId, long j17, LinkedList linkedList, xh0.f0 playStep, String extra) throws JSONException {
        boolean z16;
        JSONObject jSONObjectL;
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(playStep, "playStep");
        kotlin.jvm.internal.o.g(extra, "extra");
        ArrayList arrayListB = playStep.b();
        ArrayList arrayList = new ArrayList(ph5.d0.q(arrayListB, 10));
        Iterator it = arrayListB.iterator();
        while (true) {
            z16 = true;
            if (!it.hasNext()) {
                break;
            }
            oh5.l lVar = (oh5.l) it.next();
            xz3 xz3Var = new xz3();
            xz3Var.set(0, (String) lVar.f319907d);
            xz3Var.set(1, Long.valueOf(((Number) lVar.f319908e).longValue()));
            arrayList.add(xz3Var);
        }
        if (linkedList != null && !linkedList.isEmpty()) {
            z16 = false;
        }
        if (z16) {
            jSONObjectL = L(arrayList);
        } else if (arrayList.isEmpty()) {
            jSONObjectL = L(linkedList);
        } else {
            LinkedList linkedList2 = new LinkedList();
            linkedList2.addAll(linkedList);
            linkedList2.addAll(arrayList);
            ph5.g0.t(linkedList2, i4.f304067d);
            jSONObjectL = L(linkedList2);
        }
        j9 j9Var = (j9) bv4.n0.c(j9.class);
        long j18 = playStep.f423637d;
        playStep.f423637d = 0L;
        String string = jSONObjectL.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        ((fk2.f3) j9Var).Re(2, 0L, j18, 0, 0, 0L, 0L, 0L, j17, 0, 0, string, 0, 0, "", 0, 0, commentScene, extra, "", j16, 0L, sessionId);
    }

    public final int N(String rgbaColor) {
        int iL;
        kotlin.jvm.internal.o.g(rgbaColor, "rgbaColor");
        try {
            if (rgbaColor.length() != 9) {
                iL = j42.k.l(rgbaColor);
            } else {
                char cCharAt = rgbaColor.charAt(0);
                String strSubstring = rgbaColor.substring(1, 3);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                String strSubstring2 = rgbaColor.substring(3, 5);
                kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                String strSubstring3 = rgbaColor.substring(5, 7);
                kotlin.jvm.internal.o.f(strSubstring3, "substring(...)");
                String strSubstring4 = rgbaColor.substring(7, 9);
                kotlin.jvm.internal.o.f(strSubstring4, "substring(...)");
                iL = j42.k.l(cCharAt + strSubstring4 + strSubstring + strSubstring2 + strSubstring3);
            }
            return iL;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public final void O() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        u7.i(context, context.getString(R.string.epy), R.raw.icons_filled_error);
    }

    public final void P(String prefix) {
        kotlin.jvm.internal.o.g(prefix, "prefix");
        ((w6) ((f5) bv4.n0.c(f5.class))).Ze();
        boolean zC = com.tencent.mm.sdk.platformtools.a0.c();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderUtil2", prefix + " tryLoadPagLibrary pag start,gpVersion:" + zC + ",isPagEnable:true", null);
        if (zC) {
            H();
        } else {
            H();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderUtil2", prefix.concat(" tryLoadPagLibrary pag end"), null);
    }

    public final void a(tw4.g4 menu) {
        Object next;
        kotlin.jvm.internal.o.g(menu, "menu");
        LinkedList linkedListB = ld2.g2.f297647a.b();
        int integer = k12.b.f285577e.u1().getInteger(4);
        Iterator it = linkedListB.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((k91) next).getInteger(2) == integer) {
                    break;
                }
            }
        }
        k91 k91Var = (k91) next;
        String string = k91Var != null ? k91Var.getString(0) : null;
        if (f304082d) {
            menu.w(403, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.niu, string), R.raw.icons_outlined_exchange);
        } else {
            menu.g(403, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.niu, string), R.raw.icons_outlined_exchange);
        }
        f304082d = false;
    }

    public final jg1 b() {
        jg1 jg1Var = new jg1();
        ig1 ig1Var = new ig1();
        ig1Var.set(0, Integer.valueOf(CdnLogic.getRecentAverageSpeed(2)));
        jg1Var.set(0, ig1Var);
        return jg1Var;
    }

    public final lh1 c(hy1 hy1Var, LinkedList linkedList) {
        int i16;
        lh1 lh1Var = new lh1();
        lh1Var.set(0, Integer.valueOf(com.tencent.mm.sdk.platformtools.w4.i(com.tencent.mm.sdk.platformtools.a3.f181960a)));
        lh1Var.set(1, com.tencent.mm.sdk.platformtools.w4.l(com.tencent.mm.sdk.platformtools.a3.f181960a));
        lh1Var.set(2, Integer.valueOf(CdnLogic.getRecentAverageSpeed(2)));
        lh1Var.set(3, vn.w0.m());
        lh1Var.set(13, Build.CPU_ABI);
        lh1Var.set(4, Build.BRAND);
        lh1Var.set(5, Build.DISPLAY);
        lh1Var.set(6, Build.VERSION.RELEASE);
        if (hy1Var != null) {
            lh1Var.set(7, hy1Var);
        }
        if (!x8.L0(linkedList)) {
            lh1Var.set(8, linkedList);
        }
        ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).getClass();
        hu0.h1 h1VarKa = hu0.c3.Ka();
        synchronized (h1VarKa.f264946o) {
            i16 = h1VarKa.f264947p;
        }
        boolean z16 = i16 != 0;
        if (!z16 && ((Boolean) ((oh5.n) f304080b).getValue()).booleanValue()) {
            lh1Var.set(9, 1);
        }
        if (!z16 && ((Boolean) ((oh5.n) f304081c).getValue()).booleanValue()) {
            lh1Var.set(10, 1);
        }
        LinkedList list = lh1Var.getList(14);
        ((dz0.d2) ((pa) bv4.n0.c(pa.class))).getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = xm2.i4.f424954f;
        ArrayList arrayList = new ArrayList(ph5.d0.q(copyOnWriteArrayList, 10));
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            wb0 wb0Var = (wb0) it.next();
            xm2.i4 i4Var = xm2.i4.f424949a;
            kotlin.jvm.internal.o.d(wb0Var);
            i4Var.j(wb0Var);
            arrayList.add(wb0Var);
        }
        list.addAll(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderUtil2", "buildLiveClientStatus: isCodec1Limit=" + z16 + ", cpu_architecture=" + lh1Var.getString(13) + ", recent_finder_download_speed=" + lh1Var.getList(14).size(), null);
        return lh1Var;
    }

    public final long e(LinkedList linkedList, xh0.f0 playStep) {
        kotlin.jvm.internal.o.g(playStep, "playStep");
        if (linkedList == null) {
            return 0L;
        }
        long j16 = playStep.f423636c;
        playStep.f423636c = 0L;
        xz3 xz3Var = (xz3) linkedList.getFirst();
        long j17 = xz3Var != null ? xz3Var.getLong(1) : 0L;
        if (1 <= j17 && j17 < j16) {
            return j16 - j17;
        }
        return 0L;
    }

    public final oh5.l f(int i16, float f16, float f17, float f18, float f19) {
        oh5.l lVar;
        if (f17 == 0.0f) {
            return null;
        }
        if (f16 == 0.0f) {
            return null;
        }
        if (f19 == 0.0f) {
            return null;
        }
        if (f18 == 0.0f) {
            return null;
        }
        if (i16 == ImageView.ScaleType.FIT_CENTER.ordinal()) {
            if (f19 / f18 < f17 / f16) {
                return new oh5.l(Integer.valueOf((int) f16), Integer.valueOf((int) ((f19 * f16) / f18)));
            }
            lVar = new oh5.l(Integer.valueOf((int) ((f18 * f17) / f19)), Integer.valueOf((int) f17));
        } else {
            if (f19 / f18 > f17 / f16) {
                return new oh5.l(Integer.valueOf((int) f16), Integer.valueOf((int) ((f19 * f16) / f18)));
            }
            lVar = new oh5.l(Integer.valueOf((int) ((f18 * f17) / f19)), Integer.valueOf((int) f17));
        }
        return lVar;
    }

    public final boolean g() {
        boolean zE = E();
        nl nlVar = nl.f420402a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) nl.J1).getValue()).p()).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderUtil2", "canShowVisitorRoleEntrance isTest:" + zE + ",configValue:" + iIntValue, null);
        if (iIntValue == 0) {
            return true;
        }
        if (iIntValue != 1) {
            return false;
        }
        return zE;
    }

    public final HalfScreenConfig.CustomSubjectInfo h(la0 la0Var) {
        HalfScreenConfig.CustomSubjectInfo customSubjectInfo = HalfScreenConfig.CustomSubjectInfo.f72965f;
        StringBuilder sb6 = new StringBuilder("convertToCustomSubjectInfo page:");
        sb6.append(la0Var != null ? la0Var.getString(2) : null);
        sb6.append(", ");
        sb6.append(la0Var != null ? la0Var.getString(3) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderUtil2", sb6.toString(), null);
        if (la0Var != null) {
            String string = la0Var.getString(2);
            if (!(string == null || string.length() == 0)) {
                String string2 = la0Var.getString(3);
                if (!(string2 == null || string2.length() == 0)) {
                    String string3 = la0Var.getString(3);
                    if (string3 == null) {
                        string3 = "";
                    }
                    String string4 = la0Var.getString(2);
                    customSubjectInfo = new HalfScreenConfig.CustomSubjectInfo(string3, string4 != null ? string4 : "");
                }
            }
        }
        return customSubjectInfo;
    }

    public final la0 i(j11.w0 bundle) {
        kotlin.jvm.internal.o.g(bundle, "bundle");
        if (kotlin.jvm.internal.o.b(bundle.G.F, HalfScreenConfig.CustomSubjectInfo.f72965f)) {
            return null;
        }
        la0 la0Var = new la0();
        la0Var.set(2, bundle.G.F.f72967e);
        la0Var.set(3, bundle.G.F.f72966d);
        return la0Var;
    }

    public final void j(View view, int i16, int i17, long j16, di5.l lVar) {
        kotlin.jvm.internal.o.g(view, "view");
        if (view.getVisibility() != 0) {
            return;
        }
        kotlin.jvm.internal.e0 e0Var = new kotlin.jvm.internal.e0();
        kotlin.jvm.internal.e0 e0Var2 = new kotlin.jvm.internal.e0();
        e0Var2.f292774d = e0Var.f292774d;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i16, i17);
        valueAnimatorOfInt.setDuration(j16);
        valueAnimatorOfInt.addUpdateListener(new e4(i17, view, e0Var, e0Var2, lVar, i16, i17 - i16));
        valueAnimatorOfInt.start();
    }

    public final String l(int i16) {
        long j16 = i16;
        long j17 = j16 / 3600;
        if (j17 == 0) {
            String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j16 / 60), Long.valueOf(j16 % 60)}, 2));
            kotlin.jvm.internal.o.f(str, "format(...)");
            return str;
        }
        String str2 = String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j17), Long.valueOf((j16 % 3600) / 60), Long.valueOf(j16 % 60)}, 3));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        return str2;
    }

    public final String m() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(UUID.randomUUID());
        sb6.append('_');
        sb6.append(System.currentTimeMillis());
        String strA = com.tencent.mm.sdk.platformtools.z2.a(sb6.toString());
        kotlin.jvm.internal.o.f(strA, "getMD5String(...)");
        return strA;
    }

    public final String n() throws Resources.NotFoundException {
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.nhq);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public final String o(long j16) throws Resources.NotFoundException {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j16));
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dan, Integer.valueOf(calendar.get(1)), Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar.get(5)), com.tencent.mm.plugin.finder.assist.w2.p(com.tencent.mm.sdk.platformtools.a3.f181960a, j16));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public final String p(String str, String str2, boolean z16) {
        return ((dz0.d2) ((pa) bv4.n0.c(pa.class))).ma(str, str2, z16);
    }

    public final String q(long j16, Boolean bool, boolean z16, boolean z17) {
        Object objP;
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = Calendar.getInstance();
        Date date = new Date(j16);
        ((Calendar) h0Var.f292782d).setTime(date);
        int i16 = ((Calendar) h0Var.f292782d).get(6);
        Calendar calendar = Calendar.getInstance();
        Date date2 = new Date(kc.c());
        calendar.setTime(date2);
        int i17 = i16 - calendar.get(6);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderUtil2", "[getFinderLiveNoticeTips] dayDiff:" + i17 + ", bookTime:" + date + ", todayTime:" + date2, null);
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        if (z17) {
            objP = " " + ((Object) com.tencent.mm.plugin.finder.assist.w2.p(com.tencent.mm.sdk.platformtools.a3.f181960a, j16)) + ' ';
        } else {
            objP = com.tencent.mm.plugin.finder.assist.w2.p(com.tencent.mm.sdk.platformtools.a3.f181960a, j16);
        }
        h0Var2.f292782d = objP;
        if (!com.tencent.mm.sdk.platformtools.k2.j()) {
            int i18 = ((Calendar) h0Var.f292782d).get(1);
            int i19 = ((Calendar) h0Var.f292782d).get(2) + 1;
            int i26 = ((Calendar) h0Var.f292782d).get(5);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(i18);
            sb6.append('.');
            sb6.append(i19);
            sb6.append('.');
            sb6.append(i26);
            sb6.append(' ');
            sb6.append(h0Var2.f292782d);
            return sb6.toString();
        }
        Boolean bool2 = Boolean.FALSE;
        if (!kotlin.jvm.internal.o.b(bool, bool2)) {
            return s(h0Var, z16, j16, h0Var2, bool);
        }
        if (i17 == -1) {
            return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.fdi) + h0Var2.f292782d;
        }
        if (i17 == 0) {
            return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.fd_) + h0Var2.f292782d;
        }
        if (i17 == 1) {
            return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.fda) + h0Var2.f292782d;
        }
        if (i17 != 2) {
            return s(h0Var, z16, j16, h0Var2, bool2);
        }
        return com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.dc3) + h0Var2.f292782d;
    }

    public final String v(long j16) throws Resources.NotFoundException {
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.mq9, DateFormat.format(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.fc2), j16));
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    public final HashMap w(String jsonString) throws JSONException {
        kotlin.jvm.internal.o.g(jsonString, "jsonString");
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(jsonString);
            Iterator<String> itKeys = jSONObject.keys();
            kotlin.jvm.internal.o.f(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                String str = obj instanceof String ? (String) obj : null;
                if (str == null) {
                    str = "";
                }
                map.put(next, str);
            }
        } catch (JSONException unused) {
        }
        return map;
    }

    public final int x() {
        if (!E()) {
            return 0;
        }
        nl nlVar = nl.f420402a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) nl.A2).getValue()).p()).intValue();
        int i16 = 1;
        if (iIntValue != 1) {
            i16 = 2;
            if (iIntValue != 2) {
                return 0;
            }
        }
        return i16;
    }

    public final String y(q04 mediaObj, int i16) {
        Object next;
        kotlin.jvm.internal.o.g(mediaObj, "mediaObj");
        LinkedList list = mediaObj.getList(53);
        kotlin.jvm.internal.o.f(list, "getLive_cover_imgs(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((hp1) next).getInteger(5) == i16) {
                break;
            }
        }
        hp1 hp1Var = (hp1) next;
        StringBuilder sb6 = new StringBuilder();
        String string = hp1Var != null ? hp1Var.getString(0) : null;
        boolean z16 = x8.f182599a;
        if (string == null) {
            string = "";
        }
        sb6.append(string);
        String string2 = hp1Var != null ? hp1Var.getString(1) : null;
        sb6.append(string2 != null ? string2 : "");
        return sb6.toString();
    }

    public final String z(int i16) {
        if (i16 >= 10) {
            return String.valueOf(i16);
        }
        return "0" + i16;
    }
}
