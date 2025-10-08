package m42;

import android.content.Context;
import android.media.AudioManager;
import android.provider.Settings;
import com.tencent.mm.autogen.mmdata.rpt.RedDotFeatureLogStruct;
import com.tencent.mm.plugin.finder.assist.j8;
import com.tencent.mm.plugin.finder.extension.reddot.f2;
import com.tencent.mm.plugin.finder.extension.reddot.r4;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import nt0.kc;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.ia;

/* loaded from: classes9.dex */
public final class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f302356d;

    public l0(g1 g1Var) {
        this.f302356d = g1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v26, types: [int] */
    /* JADX WARN: Type inference failed for: r11v31, types: [int] */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r11v44 */
    /* JADX WARN: Type inference failed for: r11v45 */
    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        String str;
        Object obj;
        String str2;
        int i16;
        int i17;
        boolean z16;
        g1 g1Var = this.f302356d;
        g1Var.getClass();
        oc0 oc0Var = oc0.f120146a;
        if (oc0Var.s()) {
            int iU = oc0Var.u();
            if (iU != 1) {
                if (iU > 1) {
                    int i18 = ji5.p.i(ji5.p.l(0, iU), hi5.e.f262034d);
                    if (g1Var.g()) {
                        m2.j("FinderKaraInfoManager", "hitProbability randomValue=" + i18, null);
                    }
                    if (i18 == 0) {
                    }
                }
                g1Var.f302304y = false;
            }
            g1Var.f302304y = true;
        } else {
            g1Var.f302304y = false;
        }
        if (g1Var.f302304y) {
            RedDotFeatureLogStruct redDotFeatureLogStruct = new RedDotFeatureLogStruct();
            p42.q0 q0Var = g1Var.g() ? new p42.q0("FinderKaraInfoManager_report") : null;
            if (q0Var != null) {
                q0Var.c();
            }
            Context context = a3.f181960a;
            redDotFeatureLogStruct.f56982e = redDotFeatureLogStruct.b("find_page_session_id", g1Var.f302301v, true);
            redDotFeatureLogStruct.f56983f = redDotFeatureLogStruct.b("click_find_tab_count", g1Var.i().d(), true);
            if (q0Var != null) {
                p42.q0.d(q0Var, "click_find_tab_count", false, 2, null);
            }
            redDotFeatureLogStruct.f56984g = redDotFeatureLogStruct.b("find_tab_exopse_count", g1Var.j().d(), true);
            if (q0Var != null) {
                p42.q0.d(q0Var, "find_tab_exopse_count", false, 2, null);
            }
            redDotFeatureLogStruct.f56985h = g1Var.f().f302379g;
            redDotFeatureLogStruct.f56986i = g1Var.f302300u;
            redDotFeatureLogStruct.f56987j = g1Var.B ? 1 : 0;
            redDotFeatureLogStruct.f56988k = g1Var.C;
            List list = s.f302389a;
            int i19 = Calendar.getInstance().get(7);
            redDotFeatureLogStruct.f56991n = (i19 == 1 || i19 == 7) ? 1 : 0;
            Calendar calendar = Calendar.getInstance();
            calendar.add(5, 1);
            int i26 = calendar.get(7);
            redDotFeatureLogStruct.f56992o = (i26 == 1 || i26 == 7) ? 1 : 0;
            Date time = Calendar.getInstance().getTime();
            redDotFeatureLogStruct.f56993p = time == null ? 0 : s.f302389a.contains(new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(time));
            Calendar calendar2 = Calendar.getInstance();
            calendar2.add(6, 1);
            Date time2 = calendar2.getTime();
            ?? Contains = time2 == null ? 0 : s.f302389a.contains(new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(time2));
            redDotFeatureLogStruct.f56994q = Contains;
            redDotFeatureLogStruct.f56989l = redDotFeatureLogStruct.f56991n | redDotFeatureLogStruct.f56993p;
            redDotFeatureLogStruct.f56990m = Contains | redDotFeatureLogStruct.f56992o;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Calendar calendar3 = Calendar.getInstance();
            calendar3.setTime(new Date(jCurrentTimeMillis));
            redDotFeatureLogStruct.f56995r = calendar3.get(11);
            if (q0Var != null) {
                p42.q0.d(q0Var, "before_sns_info", false, 2, null);
            }
            v1 v1VarN = g1Var.n();
            v1VarN.getClass();
            JSONObject jSONObject = new JSONObject();
            if (v1VarN.e()) {
                int iE = kc.e();
                jSONObject.put("is_open", v1VarN.e() ? 1 : 0);
                Integer numValueOf = Integer.valueOf(v1VarN.f302402a.f().a("album_dyna_photo_ui_title"));
                if (!(numValueOf.intValue() >= 0)) {
                    numValueOf = null;
                }
                jSONObject.put("location_index", numValueOf != null ? numValueOf.intValue() : 0);
                int i27 = v1VarN.f302411j;
                if (i27 > 0) {
                    jSONObject.put("exit_interval", iE - i27);
                }
                int i28 = v1VarN.f302412k;
                if (i28 > 0) {
                    jSONObject.put("consume_reddot_interval", iE - i28);
                }
                int i29 = v1VarN.f302413l;
                if (i29 > 0) {
                    jSONObject.put("exopse_reddot_interval", iE - i29);
                }
                List listB = v1VarN.a().b(iE);
                List listB2 = v1VarN.c().b(iE);
                jSONObject.put("click_with_reddot_count", l1.f(listB, (char) 0, 1, null));
                jSONObject.put("click_without_reddot_count", v1VarN.b().d());
                jSONObject.put("reddot_expose_count", l1.f(listB2, (char) 0, 1, null));
                jSONObject.put("reddot_ctr_value", l1.f(l1.a(listB, listB2), (char) 0, 1, null));
                JSONObject jSONObject2 = new JSONObject();
                String strD = v1VarN.d();
                jSONObject2.put("has", ((strD == null || strD.length() == 0) ? 1 : 0) ^ 1);
                cw3.d0 d0VarA = cw3.q0.a();
                jSONObject2.put("count", d0VarA != null ? ((com.tencent.mm.plugin.sns.storage.r1) d0VarA).S0() : 0);
                jSONObject.put("reddot_info", jSONObject2);
            }
            redDotFeatureLogStruct.f56996s = redDotFeatureLogStruct.b("sns_info", l1.e(jSONObject), true);
            if (q0Var != null) {
                p42.q0.d(q0Var, "sns_info", false, 2, null);
            }
            List list2 = g1Var.d().f302233d;
            if (!(list2 == null || list2.isEmpty())) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    jSONArray.put(((a) it.next()).a());
                }
                redDotFeatureLogStruct.f56997t = redDotFeatureLogStruct.b("action_sequence_list", l1.d(jSONArray), true);
            }
            if (q0Var != null) {
                p42.q0.d(q0Var, "action_sequence_list", false, 2, null);
            }
            LinkedList linkedList = new LinkedList();
            JSONObject jSONObjectK = ((c0) ((oh5.n) g1Var.f302291l).getValue()).k();
            linkedList.add(jSONObjectK);
            if (q0Var != null) {
                p42.q0.d(q0Var, "finder_info", false, 2, null);
            }
            JSONObject jSONObjectK2 = ((j1) ((oh5.n) g1Var.f302292m).getValue()).k();
            linkedList.add(jSONObjectK2);
            if (q0Var != null) {
                p42.q0.d(q0Var, "live_info", false, 2, null);
            }
            JSONObject jSONObjectK3 = ((i1) ((oh5.n) g1Var.f302293n).getValue()).k();
            linkedList.add(jSONObjectK3);
            str2 = "";
            if (q0Var != null) {
                p42.q0.d(q0Var, "ting_info", false, 2, null);
            }
            JSONObject jSONObjectK4 = ((k1) ((oh5.n) g1Var.f302294o).getValue()).k();
            linkedList.add(jSONObjectK4);
            String str3 = "has";
            String str4 = "reddot_info";
            if (q0Var != null) {
                p42.q0.d(q0Var, "browse_info", false, 2, null);
            }
            JSONObject jSONObjectK5 = ((m1) ((oh5.n) g1Var.f302295p).getValue()).k();
            linkedList.add(jSONObjectK5);
            if (q0Var != null) {
                p42.q0.d(q0Var, "search_info", false, 2, null);
            }
            JSONObject jSONObjectK6 = ((d0) ((oh5.n) g1Var.f302296q).getValue()).k();
            linkedList.add(jSONObjectK6);
            if (q0Var != null) {
                p42.q0.d(q0Var, "game_center_info", false, 2, null);
            }
            redDotFeatureLogStruct.f56998u = redDotFeatureLogStruct.b("finder_info", l1.e(jSONObjectK), true);
            redDotFeatureLogStruct.f56999v = redDotFeatureLogStruct.b("live_info", l1.e(jSONObjectK2), true);
            redDotFeatureLogStruct.f57000w = redDotFeatureLogStruct.b("ting_info", l1.e(jSONObjectK3), true);
            redDotFeatureLogStruct.f57001x = redDotFeatureLogStruct.b("browse_info", l1.e(jSONObjectK4), true);
            redDotFeatureLogStruct.f57002y = redDotFeatureLogStruct.b("search_info", l1.e(jSONObjectK5), true);
            redDotFeatureLogStruct.f57003z = redDotFeatureLogStruct.b("game_center_info", l1.e(jSONObjectK6), true);
            JSONObject jSONObject3 = new JSONObject();
            g1Var = g1Var;
            jSONObject3.put("useModelReplacePctr", ((r4) ((f2) g1Var.f302280a).f99697d).h() ? 1 : 0);
            jSONObject3.put("useModelUseLimit", oc0.f120146a.q() == 1 ? 1 : 0);
            redDotFeatureLogStruct.B = redDotFeatureLogStruct.b("experiment_info", l1.e(jSONObject3), true);
            List list3 = s.f302389a;
            int i36 = Calendar.getInstance().get(7);
            redDotFeatureLogStruct.C = i36 == 1 ? 7 : i36 - 1;
            redDotFeatureLogStruct.D = g1Var.e();
            Object systemService = a3.f181960a.getSystemService("audio");
            AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
            redDotFeatureLogStruct.E = audioManager != null ? audioManager.getStreamVolume(3) : 0;
            redDotFeatureLogStruct.F = Settings.System.getInt(a3.f181960a.getContentResolver(), "screen_brightness", 0);
            g1Var.l();
            redDotFeatureLogStruct.H = 0;
            redDotFeatureLogStruct.I = redDotFeatureLogStruct.b("open_wx_count", g1Var.m().d(), true);
            j8 j8Var = j8.f96799a;
            redDotFeatureLogStruct.f56980J = j8Var.a();
            int iC = j8Var.c();
            redDotFeatureLogStruct.K = iC;
            int i37 = redDotFeatureLogStruct.f56980J;
            redDotFeatureLogStruct.L = redDotFeatureLogStruct.b("screen_ratio", i37 > 0 ? String.valueOf(iC / i37) : str2, true);
            redDotFeatureLogStruct.M = redDotFeatureLogStruct.b(TPDownloadProxyEnum.USER_DEVICE_MODEL, vn.w0.m(), true);
            kotlin.jvm.internal.o.d(context);
            redDotFeatureLogStruct.N = dh.m.w(context) ? 1 : 0;
            redDotFeatureLogStruct.O = w4.i(context);
            redDotFeatureLogStruct.P = w4.n(context);
            if (linkedList.isEmpty()) {
                i16 = 0;
            } else {
                Iterator it5 = linkedList.iterator();
                i16 = 0;
                while (it5.hasNext()) {
                    String str5 = str4;
                    JSONObject jSONObjectOptJSONObject = ((JSONObject) it5.next()).optJSONObject(str5);
                    String str6 = str3;
                    if ((jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optInt(str6) == 1) && (i16 = i16 + 1) < 0) {
                        ph5.c0.o();
                        throw null;
                    }
                    str4 = str5;
                    str3 = str6;
                }
            }
            redDotFeatureLogStruct.Q = i16;
            if (q0Var != null) {
                i17 = 2;
                z16 = false;
                p42.q0.d(q0Var, "before_back_wx_count", false, 2, null);
            } else {
                i17 = 2;
                z16 = false;
            }
            redDotFeatureLogStruct.R = redDotFeatureLogStruct.b("back_wx_count", g1Var.o().d(), true);
            if (q0Var != null) {
                p42.q0.d(q0Var, "back_wx_count", z16, i17, null);
            }
            redDotFeatureLogStruct.S = redDotFeatureLogStruct.b("fore_wx_count", g1Var.p().d(), true);
            if (q0Var != null) {
                p42.q0.d(q0Var, "fore_wx_count", z16, i17, null);
            }
            redDotFeatureLogStruct.T = g1Var.f302302w;
            if (q0Var != null) {
                p42.q0.a(q0Var, null, 1, null);
            }
            g1Var.f302303x = redDotFeatureLogStruct;
            if (g1Var.g()) {
                StringBuilder sb6 = new StringBuilder("prepareReportData ");
                RedDotFeatureLogStruct redDotFeatureLogStruct2 = g1Var.f302303x;
                sb6.append(redDotFeatureLogStruct2 != null ? redDotFeatureLogStruct2.n() : null);
                str = "FinderKaraInfoManager";
                obj = null;
                m2.j(str, sb6.toString(), null);
            } else {
                str = "FinderKaraInfoManager";
                obj = null;
            }
        } else {
            str = "FinderKaraInfoManager";
            obj = null;
            str2 = "";
        }
        g1Var.c(true, g1Var.f302299t);
        g1Var.f302299t = str2;
        int iE2 = kc.e();
        a2.a(g1Var.j(), iE2, false, 2, obj);
        g1Var.C = g1Var.s();
        g1Var.B = ((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode();
        m2.j(str, "findTabExpose(" + Thread.currentThread().getName() + ") curTime=" + iE2, null);
    }
}
