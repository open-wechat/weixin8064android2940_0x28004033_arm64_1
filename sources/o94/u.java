package o94;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import bv4.n0;
import com.google.android.gms.common.Scopes;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.TopStoryEvent;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.repairer.config.search.RepairerConfigTopStoryTaskAffinity;
import com.tencent.mm.repairer.config.search.RepairerConfigTopStoryVideoLiteApp;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import h94.d0;
import iw1.e0;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;
import java.util.UUID;
import mh4.e3;
import mh4.i2;
import nt0.kc;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.ka;
import rg0.j1;
import tq4.lf;
import v55.c1;
import vn.w0;
import we2.u0;
import wq4.fa6;
import wq4.ia6;
import wq4.nk2;
import wq4.t20;
import wq4.x96;

/* loaded from: classes9.dex */
public abstract class u {

    /* renamed from: a */
    public static final wu0.g f317452a;

    /* renamed from: b */
    public static final wu0.g f317453b;

    /* renamed from: c */
    public static long f317454c;

    static {
        wu0.f fVar = new wu0.f();
        fVar.f417281b = true;
        fVar.f417282c = true;
        fVar.f417299t = true;
        fVar.f417294o = R.drawable.bhm;
        f317452a = fVar.a();
        wu0.f fVar2 = new wu0.f();
        fVar2.f417281b = true;
        fVar2.f417282c = true;
        fVar2.f417294o = R.drawable.bhm;
        f317453b = fVar2.a();
        f317454c = 0L;
    }

    public static void a(List list) {
        if (x8.L0(list)) {
            return;
        }
        y yVar = new y();
        yVar.f317460a = a3.f181960a.getResources().getString(R.string.lpz);
        yVar.f317461b = 20002;
        yVar.f317464e = m(20002);
        yVar.f317463d = 14;
        yVar.f317462c = 1011;
        list.add(yVar);
    }

    public static final void b(x96 x96Var, String str, long j16) {
        d0.f(x96Var, str, j16);
        LinkedList linkedList = x96Var.f414139q;
        if (linkedList.size() > 0) {
            ia6 ia6Var = new ia6();
            ia6Var.f401437d = str;
            ia6Var.f401438e = j16;
            linkedList.add(ia6Var);
        }
    }

    public static final String c(String str, long j16) {
        return str + "_" + j16;
    }

    public static int d(String str) throws JSONException {
        x xVar = new x();
        xVar.f317459a = ((xe2.f) ((ka) n0.c(ka.class))).fa();
        List listL = l(xVar);
        int i16 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) listL;
            if (i16 >= arrayList.size()) {
                return 0;
            }
            y yVar = (y) arrayList.get(i16);
            if (yVar.f317479t.equals(str)) {
                return yVar.f317461b;
            }
            i16++;
        }
    }

    public static int e(int i16) throws JSONException {
        x xVar = new x();
        xVar.f317459a = ((xe2.f) ((ka) n0.c(ka.class))).fa();
        List listL = l(xVar);
        int i17 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) listL;
            if (i17 >= arrayList.size()) {
                return 0;
            }
            y yVar = (y) arrayList.get(i17);
            if (yVar.f317478s == i16) {
                return yVar.f317461b;
            }
            i17++;
        }
    }

    public static JSONObject f(y yVar) throws JSONException {
        if (yVar == null) {
            return new JSONObject();
        }
        try {
            JSONArray jSONArray = i2.d("topstoryTopTabParam").getJSONArray("tabs");
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                if (jSONObject.getInt("category") == yVar.f317461b) {
                    return jSONObject;
                }
            }
        } catch (JSONException e16) {
            m2.s("MicroMsg.TopStory.TopStoryUILogic", "parse cur tab config failed: %s", e16.getMessage());
        }
        return new JSONObject();
    }

    public static int g() {
        int iK = k();
        int iU = ((g94.m) ((h94.v) n0.c(h94.v.class))).aa().u(iK);
        m2.j("MicroMsg.TopStory.TopStoryUILogic", "getEnterTabCategory, lastTabCategoryFix:%s enterTabCategory:%s", Integer.valueOf(iK), Integer.valueOf(iU));
        return iU;
    }

    public static int h(ra raVar) {
        int integer;
        if (raVar != null && raVar.field_ctrInfo.f404136f != null) {
            try {
                nk2 nk2Var = new nk2();
                com.tencent.mm.protobuf.g gVar = raVar.field_ctrInfo.f404136f;
                Objects.requireNonNull(gVar);
                nk2Var.parseFrom(gVar.f181696a);
                integer = nk2Var.getInteger(9);
                m2.j("MicroMsg.TopStory.TopStoryUILogic", "getEnterTabCategoryByRedDotCtrInfo: displayTabType:%s", Integer.valueOf(integer));
            } catch (Throwable th6) {
                m2.n("MicroMsg.TopStory.TopStoryUILogic", th6, "getEnterTabCategoryByRedDotCtrInfo", new Object[0]);
            }
            if (integer == 9) {
                return 20002;
            }
            switch (integer) {
                case 25:
                case 26:
                case 27:
                    return e(integer);
                default:
                    return 0;
            }
            m2.n("MicroMsg.TopStory.TopStoryUILogic", th6, "getEnterTabCategoryByRedDotCtrInfo", new Object[0]);
        }
        return 0;
    }

    public static final String i() {
        TopStoryEvent topStoryEvent = new TopStoryEvent();
        topStoryEvent.f52237g.f212353a = 3;
        topStoryEvent.e();
        x96 x96Var = topStoryEvent.f52238h.f212451b;
        String str = x96Var != null ? x96Var.f414138p : "";
        return x8.K0(str) ? UUID.randomUUID().toString() : str;
    }

    public static int j() {
        int iR = j1.u().d().r(y2.USERINFO_TOP_STORY_LAST_ENTER_TAB_REC_INT, 0);
        if (!h94.b0.l(iR) || j1.u().d().r(y2.USERINFO_TOP_STORY_HAS_HAOKAN_RESULT_INT, 1) == 1) {
            return iR;
        }
        return 700;
    }

    public static int k() {
        boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(iw1.d0.clicfg_topstory_tab_reddot_select, 0) == 0;
        ((f60.v) n0.c(f60.v.class)).getClass();
        m2.j("MicroMsg.TopStory.TopStoryUILogic", "getLastTabCategoryFix, haokanFirst:%s showNewLifeEntry:%s", Boolean.valueOf(z16), Boolean.FALSE);
        int iJ = j();
        return iJ == 0 ? z16 ? 110 : 100 : iJ;
    }

    public static List l(x xVar) throws JSONException {
        fa6 fa6Var;
        fa6 fa6VarR;
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = i2.d("topstoryTopTabParam").getJSONArray("tabs");
            boolean z16 = false;
            int i16 = 0;
            while (true) {
                boolean z17 = true;
                int i17 = 1;
                int i18 = 1;
                if (i16 < jSONArray.length()) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i16);
                    y yVar = new y();
                    yVar.f317461b = jSONObject.getInt("category");
                    yVar.f317462c = jSONObject.optInt("searchScene", 0);
                    yVar.f317463d = jSONObject.optInt("searchType", 0);
                    yVar.f317478s = jSONObject.optInt("reddotTabType", 0);
                    yVar.f317479t = jSONObject.optString("reddotPath", "");
                    yVar.f317480u = jSONObject.optInt("finderCommentScene", 0);
                    String strD = k2.d();
                    if (strD.equals("zh_TW")) {
                        yVar.f317460a = jSONObject.getString("wording_tw");
                    } else if (strD.equals("zh_HK")) {
                        yVar.f317460a = jSONObject.getString("wording_hk");
                    } else if (strD.equals("zh_CN")) {
                        yVar.f317460a = jSONObject.getString("wording_cn");
                    } else {
                        yVar.f317460a = jSONObject.getString("wording_en");
                    }
                    if (x8.K0(yVar.f317460a)) {
                        arrayList.clear();
                        return arrayList;
                    }
                    jSONObject.getInt("showWhenRedDot");
                    yVar.f317464e = jSONObject.getString("tabInfo");
                    if (h94.b0.l(yVar.f317461b)) {
                        if (!((g94.m) ((h94.v) n0.c(h94.v.class))).aa().b()) {
                            i17 = 0;
                        }
                        yVar.f317465f = i17;
                        int iS = ((g94.m) ((h94.v) n0.c(h94.v.class))).aa().s();
                        yVar.f317466g = iS;
                        if (iS > 0 && (fa6VarR = ((g94.m) ((h94.v) n0.c(h94.v.class))).aa().r()) != null) {
                            yVar.f317471l = fa6VarR.f398926d;
                        }
                        if (yVar.f317465f > 0 && (fa6Var = ((g94.m) ((h94.v) n0.c(h94.v.class))).aa().f236889b) != null) {
                            yVar.f317467h = fa6Var.f398926d;
                        }
                    } else if (h94.b0.m(yVar.f317461b)) {
                        if (!((g94.m) ((h94.v) n0.c(h94.v.class))).aa().d()) {
                            i18 = 0;
                        }
                        yVar.f317465f = i18;
                        if (i18 > 0) {
                            yVar.f317467h = ((g94.m) ((h94.v) n0.c(h94.v.class))).aa().f236888a.f398926d;
                        }
                    } else if (h94.b0.n(yVar.f317461b)) {
                        int i19 = ((g94.m) ((h94.v) n0.c(h94.v.class))).aa().f() ? 1 : 0;
                        yVar.f317465f = i19;
                        if (i19 > 0) {
                            yVar.f317467h = ((g94.m) ((h94.v) n0.c(h94.v.class))).aa().f236890c.f398926d;
                        }
                        if (xVar != null && xVar.f317459a == 1) {
                            yVar.f317460a = a3.f181960a.getResources().getString(R.string.lpz);
                            yVar.f317461b = 20002;
                            yVar.f317464e = m(20002);
                            yVar.f317481v = 50030;
                            yVar.f317482w = TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER;
                            ((xe2.f) ((ka) n0.c(ka.class))).getClass();
                            if (u0.f391427b) {
                                z17 = false;
                            }
                            yVar.f317483x = z17;
                            yVar.f317463d = 14;
                            yVar.f317462c = 1011;
                        }
                    }
                    arrayList.add(yVar);
                    if (h94.b0.n(yVar.f317461b) && xVar != null && xVar.f317459a == 2) {
                        a(arrayList);
                    }
                    i16++;
                } else if (xVar != null && xVar.f317459a == 1) {
                    if (!x8.L0(arrayList)) {
                        for (int i26 = 0; i26 < arrayList.size(); i26++) {
                            y yVar2 = (y) arrayList.get(i26);
                            if (!h94.b0.n(yVar2.f317461b) && !h94.b0.k(yVar2.f317461b)) {
                            }
                            z16 = true;
                        }
                    }
                    if (!z16) {
                        a(arrayList);
                    }
                }
            }
        } catch (Exception e16) {
            m2.s("MicroMsg.TopStory.TopStoryUILogic", "parse tabconfig failed: %s", e16.getMessage());
            arrayList.clear();
        }
        return arrayList;
    }

    public static final String m(int i16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("category", i16);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    public static y n(int i16, List list) {
        if (list == null) {
            return null;
        }
        for (int i17 = 0; i17 < list.size(); i17++) {
            if (((y) list.get(i17)).f317461b == i16 || (((y) list.get(i17)).f317461b == 700 && h94.b0.l(i16))) {
                return (y) list.get(i17);
            }
        }
        return null;
    }

    public static int o(int i16) {
        x xVar = new x();
        xVar.f317459a = ((xe2.f) ((ka) n0.c(ka.class))).fa();
        Iterator it = ((ArrayList) l(xVar)).iterator();
        while (it.hasNext()) {
            if (((y) it.next()).f317461b == i16) {
                return i16;
            }
        }
        return 700;
    }

    public static final String p(int i16) {
        String string = a3.f181960a.getString(R.string.k08);
        if (js4.b.b(a3.f181960a) >= is4.a.s(a3.f181960a)) {
            return string;
        }
        if (i16 > 0 && "zh_CN".equalsIgnoreCase(k2.f(a3.f181960a))) {
            if (i16 > 99999) {
                return string + String.format(" 10%s+", a3.f181960a.getString(R.string.jzv));
            }
            if (i16 > 9999) {
                return string + String.format(" %.1f%s", Float.valueOf(i16 / 10000.0f), a3.f181960a.getString(R.string.jzv));
            }
            return string + " " + i16;
        }
        if (i16 > 99999) {
            return string + String.format(" 100%s+", a3.f181960a.getString(R.string.jzu));
        }
        if (i16 > 999) {
            return string + String.format(" %.1f%s", Float.valueOf(i16 / 1000.0f), a3.f181960a.getString(R.string.jzu));
        }
        if (i16 <= 0) {
            return string;
        }
        return string + " " + i16;
    }

    public static boolean q() {
        if (!((oy1.e) ((e0) n0.c(e0.class))).Na(iw1.d0.clicfg_topstory_top_multitask, false) && c1.f378898a.g(new RepairerConfigTopStoryTaskAffinity()) != 1) {
            return false;
        }
        ((f60.v) n0.c(f60.v.class)).getClass();
        return !((xe2.f) ((ka) n0.c(ka.class))).aa();
    }

    public static boolean r() {
        return ((oy1.e) ((e0) n0.c(e0.class))).Na(iw1.d0.clicfg_topstory_videotab_liteapp_android, false) || c1.f378898a.g(new RepairerConfigTopStoryVideoLiteApp()) == 1;
    }

    public static void s(List list, String str, String str2, boolean z16) {
        t20 t20Var = new t20();
        t20Var.f410410d = "redPointMsgId";
        t20Var.f410412f = String.valueOf(str);
        list.add(t20Var);
        t20 t20Var2 = new t20();
        t20Var2.f410410d = "currentPage";
        t20Var2.f410411e = 1L;
        list.add(t20Var2);
        t20 t20Var3 = new t20();
        t20Var3.f410410d = "is_prefetch";
        t20Var3.f410411e = 0L;
        list.add(t20Var3);
        if (!x8.K0(str2)) {
            t20 t20Var4 = new t20();
            t20Var4.f410410d = TPReportKeys.Common.COMMON_SEQ;
            t20Var4.f410412f = str2;
            list.add(t20Var4);
            t20 t20Var5 = new t20();
            t20Var5.f410410d = "requestId";
            t20Var5.f410412f = str2;
            list.add(t20Var5);
        }
        t20 t20Var6 = new t20();
        t20Var6.f410410d = "recType";
        t20Var6.f410411e = 0L;
        list.add(t20Var6);
        if (z16) {
            t20 t20Var7 = new t20();
            t20Var7.f410410d = TencentLocation.EXTRA_DIRECTION;
            t20Var7.f410411e = 1L;
            list.add(t20Var7);
            t20 t20Var8 = new t20();
            t20Var8.f410410d = "time_zone_min";
            TimeZone timeZone = TimeZone.getDefault();
            t20Var8.f410412f = "" + (((0 - timeZone.getOffset(Calendar.getInstance(timeZone).getTimeInMillis())) / 1000) / 60);
            list.add(t20Var8);
        }
    }

    public static void t(Context context, String str) {
        e3.c("", 0, 0, 100);
        Intent intent = new Intent();
        intent.putExtra("setting_mode", str);
        if (q()) {
            o1.h(context, ".ui.home.TopStoryTabSettingAffinityUI", intent);
        } else {
            o1.h(context, ".ui.home.TopStorySettingUI", intent);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(46:355|(1:365)(1:364)|366|(1:379)(43:370|(42:(42:373|(0)|381|(2:391|392)(3:385|(2:(2:388|(0))(0)|392)|390)|(1:394)|395|(1:397)|398|(1:402)|403|(1:410)(1:409)|411|(1:413)(1:414)|415|(1:417)|418|(1:420)(1:421)|422|679|423|(3:425|(4:428|(2:430|699)(1:698)|434|426)|697)|436|(1:440)(1:441)|(4:677|443|(1:445)(1:446)|676)|681|450|451|685|(38:453|454|695|455|456|691|457|458|459|(1:(4:507|(1:514)(3:510|(1:512)|513)|(1:516)(1:(1:518)(1:519))|520)(9:(1:471)(1:472)|(1:474)(1:475)|476|(1:478)(1:479)|480|(1:493)(2:484|(1:(1:489)(1:(1:491)(1:492)))(1:487))|(1:499)|(1:505)|506))(1:463)|521|(1:523)(1:524)|(2:526|(1:528))(1:529)|530|(5:693|532|533|674|534)(1:537)|538|539|672|540|(3:542|689|543)(1:544)|545|546|683|547|(1:549)|(1:551)(1:552)|553|(2:(1:556)(1:557)|558)(1:559)|560|(1:565)(1:564)|(1:567)(1:568)|(1:572)(1:571)|573|574|687|575|576|577)(3:595|(1:597)(1:(1:599)(1:600))|601)|602|609|(1:611)(1:612)|613|(1:615)(1:616)|617|(1:619)(1:620)|(1:622)|(2:624|(1:626)(1:627))(0)|628|(2:630|(1:632))(3:633|(1:638)(1:637)|(8:649|650|(1:652)|653|(2:656|(5:658|(1:661)|662|(1:664)|665)(0))|666|(1:668)|669)(9:(10:641|(0)|648|650|(0)|653|(0)|666|(0)|669)(1:644)|(0)(1:648)|650|(0)|653|(0)|666|(0)|669))|670|671)|380|381|(3:383|391|392)(0)|(0)|395|(0)|398|(2:400|402)|403|(1:410)(0)|411|(0)(0)|415|(0)|418|(0)(0)|422|679|423|(0)|436|(1:440)(1:440)|(0)|681|450|451|685|(0)(0)|602|609|(0)(0)|613|(0)(0)|617|(0)(0)|(0)|(0)(0)|628|(0)(0)|670|671)(1:377)|378|381|(0)(0)|(0)|395|(0)|398|(0)|403|(0)(0)|411|(0)(0)|415|(0)|418|(0)(0)|422|679|423|(0)|436|(0)(0)|(0)|681|450|451|685|(0)(0)|602|609|(0)(0)|613|(0)(0)|617|(0)(0)|(0)|(0)(0)|628|(0)(0)|670|671)|376|380|381|(0)(0)|(0)|395|(0)|398|(0)|403|(0)(0)|411|(0)(0)|415|(0)|418|(0)(0)|422|679|423|(0)|436|(0)(0)|(0)|681|450|451|685|(0)(0)|602|609|(0)(0)|613|(0)(0)|617|(0)(0)|(0)|(0)(0)|628|(0)(0)|670|671) */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x031b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:435:0x0320, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TopStory.TopStoryUILogic", r0, "parse msg.params extReqParam", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:604:0x0741, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x0743, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:607:0x0744, code lost:
    
        r4 = r46;
        r8 = r5;
        r1 = r7;
        r6 = "MicroMsg.TopStory.TopStoryUILogic";
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x01b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:410:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x02d9 A[Catch: Exception -> 0x031b, TryCatch #3 {Exception -> 0x031b, blocks: (B:423:0x02cd, B:425:0x02d9, B:426:0x02df, B:428:0x02e5, B:430:0x02eb), top: B:679:0x02cd }] */
    /* JADX WARN: Removed duplicated region for block: B:438:0x0394 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0396 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0405 A[Catch: IOException -> 0x0743, TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x0743, blocks: (B:450:0x03c9, B:453:0x0405), top: B:681:0x03c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:595:0x06f8 A[Catch: IOException -> 0x0741, TryCatch #6 {IOException -> 0x0741, blocks: (B:577:0x068a, B:602:0x0737, B:595:0x06f8, B:601:0x0735), top: B:685:0x0403 }] */
    /* JADX WARN: Removed duplicated region for block: B:611:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x0762  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x077c  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x0785  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x0788  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x079a  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:630:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:633:0x07ed  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x0826  */
    /* JADX WARN: Removed duplicated region for block: B:652:0x0832  */
    /* JADX WARN: Removed duplicated region for block: B:656:0x084c  */
    /* JADX WARN: Removed duplicated region for block: B:661:0x086a  */
    /* JADX WARN: Removed duplicated region for block: B:668:0x0881  */
    /* JADX WARN: Removed duplicated region for block: B:677:0x039d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r1v19, types: [pp2.z8] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v33, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v75 */
    /* JADX WARN: Type inference failed for: r1v76 */
    /* JADX WARN: Type inference failed for: r1v79 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Class, java.lang.Class<h94.v>] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v52 */
    /* JADX WARN: Type inference failed for: r6v55 */
    /* JADX WARN: Type inference failed for: r6v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.os.BaseBundle] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v16, types: [com.tencent.mm.protobuf.f] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void u(android.content.Context r46, int r47, android.os.Bundle r48, java.lang.String r49, java.util.Map r50) {
        /*
            Method dump skipped, instructions count: 2253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o94.u.u(android.content.Context, int, android.os.Bundle, java.lang.String, java.util.Map):void");
    }

    public static void v(Context context, x96 x96Var) throws JSONException {
        String strValueOf = String.valueOf(kc.c());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, "good-look-history");
            jSONObject.put("subscene", 6);
            jSONObject.put("tagId", 10802);
            jSONObject.put("nickname", URLEncoder.encode(j1.u().d().l(4, null) != null ? (String) j1.u().d().l(4, null) : "", rv.f32703b));
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryUILogic", e16, "goUserProfiler", new Object[0]);
        }
        HashMap map = new HashMap();
        map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, String.valueOf(21));
        map.put("sessionId", x96Var.f414130e);
        map.put("extParams", jSONObject.toString());
        map.put("extInfo", ((g94.m) ((h94.v) n0.c(h94.v.class))).aa().y());
        map.put(Scopes.PROFILE, "1");
        map.put("requestId", strValueOf);
        map.put("pRequestId", strValueOf);
        map.put(TPReportKeys.Common.COMMON_SEQ, strValueOf);
        try {
            map.put("deviceName", URLEncoder.encode(lf.f366623d, "utf8"));
            map.put("deviceBrand", URLEncoder.encode(Build.BRAND, "utf8"));
            map.put("deviceModel", URLEncoder.encode(w0.m(), "utf8"));
            map.put("ostype", vn.q.f384896e);
        } catch (UnsupportedEncodingException e17) {
            m2.n("MicroMsg.TopStory.TopStoryUILogic", e17, "", new Object[0]);
        }
        x96 x96Var2 = new x96();
        x96Var2.f414138p = i();
        x96Var2.f414134i = 21;
        x96Var2.f414129d = "";
        x96Var2.f414133h = "";
        x96Var2.f414136n = strValueOf;
        x96Var2.f414130e = x96Var.f414130e;
        x96Var2.f414131f = x96Var.f414131f;
        x96Var2.f414143u = 2;
        x96Var2.f414135m = h94.b0.e(map);
        x96Var2.f414144v = context.getString(R.string.k09);
        x96Var2.f414141s = 10802;
        x96Var2.f414145w = o1.b();
        x96Var2.f414148z = context.getResources().getColor(R.color.aaw);
        t20 t20Var = new t20();
        t20Var.f410410d = "rec_category";
        int i16 = x96Var.f414141s;
        t20Var.f410411e = i16;
        t20Var.f410412f = String.valueOf(i16);
        LinkedList linkedList = x96Var2.f414137o;
        linkedList.add(t20Var);
        s(linkedList, "", strValueOf, false);
        w(context, x96Var2, strValueOf, false, 2);
    }

    public static void w(Context context, x96 x96Var, String str, boolean z16, int i16) {
        s(x96Var.f414137o, "", str, false);
        long jC = kc.c();
        d0.f(x96Var, "clickTopStory", jC);
        LinkedList linkedList = x96Var.f414139q;
        if (linkedList.size() == 0) {
            ia6 ia6Var = new ia6();
            ia6Var.f401437d = "clickTopStory";
            ia6Var.f401438e = jC;
            linkedList.add(ia6Var);
        }
        Intent intent = new Intent();
        try {
            intent.putExtra("key_context", x96Var.toByteArray());
        } catch (IOException unused) {
        }
        intent.putExtra("key_navbarbgcolortype", i16);
        o1.h(context, ".ui.home.TopStoryTabHomeUI", intent);
    }

    public static final String x(x96 x96Var) {
        LinkedList linkedList;
        Collections.sort(x96Var.f414139q, new v());
        StringBuffer stringBuffer = new StringBuffer();
        int i16 = 1;
        while (true) {
            linkedList = x96Var.f414139q;
            if (i16 >= linkedList.size()) {
                break;
            }
            int i17 = i16 - 1;
            stringBuffer.append(((ia6) linkedList.get(i17)).f401437d);
            stringBuffer.append("->");
            stringBuffer.append(((ia6) linkedList.get(i16)).f401437d);
            stringBuffer.append(":");
            stringBuffer.append(((ia6) linkedList.get(i16)).f401438e - ((ia6) linkedList.get(i17)).f401438e);
            stringBuffer.append("\n");
            i16++;
        }
        if (linkedList.size() > 2) {
            stringBuffer.append("TotalUseTime:");
            stringBuffer.append(((ia6) linkedList.get(linkedList.size() - 1)).f401438e - ((ia6) linkedList.get(0)).f401438e);
            stringBuffer.append("\n");
        }
        linkedList.clear();
        stringBuffer.append("============ TopStory Trace ============");
        return stringBuffer.toString();
    }

    public static final String y(x xVar, List list) {
        if (list == null || list.size() == 0) {
            if (xVar == null) {
                return "";
            }
            return "longVideoSwitch=" + xVar.f317459a;
        }
        StringBuilder sb6 = new StringBuilder();
        if (xVar != null) {
            sb6.append("longVideoSwitch=");
            sb6.append(xVar.f317459a);
            sb6.append(";");
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb6.append((y) it.next());
            sb6.append("\t");
        }
        return sb6.toString();
    }
}
