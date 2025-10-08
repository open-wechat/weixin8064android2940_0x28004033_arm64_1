package x94;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.common.Scopes;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.wxmm.v2helper;
import gl.d4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.w6;
import nt0.x7;
import org.json.JSONArray;
import org.json.JSONObject;
import r53.i3;
import wq4.da6;
import wq4.ea6;
import wq4.gt5;
import wq4.ja6;
import wq4.ka6;
import wq4.ma6;
import wq4.t20;
import wq4.ym0;

/* loaded from: classes14.dex */
public class z0 {

    /* renamed from: a */
    public b f421770a;

    /* renamed from: b */
    public boolean f421771b;

    /* renamed from: c */
    public int f421772c;

    /* renamed from: d */
    public k94.k f421773d;

    /* renamed from: e */
    public k94.h f421774e;

    /* renamed from: f */
    public final com.tencent.mm.modelbase.u0 f421775f = new v0(this);

    public static void a(z0 z0Var, JSONObject jSONObject, boolean z16) {
        z0Var.getClass();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("client_conf");
        if (jSONObjectOptJSONObject != null) {
            z0Var.f421772c = jSONObjectOptJSONObject.optInt("enable_prefetch", 0);
            jSONObjectOptJSONObject.optInt("max_report_exposed_cnt", 0);
            jSONObjectOptJSONObject.optInt("max_report_exposed_cnt", 0);
            m2.j("MicroMsg.TopStory.TopStoryVideoDataMgr", "parseAndSetPreFetchReportInfo %s", jSONObjectOptJSONObject.toString());
        }
        String strOptString = jSONObject.optString("searchID");
        m2.j("MicroMsg.TopStory.TopStoryVideoDataMgr", "fetch response newsearchid: %s originSearchId: %s", strOptString, z0Var.f421770a.v0().f402225m);
        if (!x8.K0(strOptString)) {
            z0Var.f421770a.v0().f402225m = strOptString;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
        boolean zOptBoolean = jSONObject.optBoolean("isSinglePage", false);
        z0Var.f421770a.v0().A = zOptBoolean;
        if (zOptBoolean) {
            z0Var.f421770a.M2();
        }
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            oh4.a.a(1);
            z0Var.f421770a.C4(-4, jSONObject.optString("nomoreText"));
            return;
        }
        try {
            List listK = k(z0Var.f421770a.j6(), jSONArrayOptJSONArray);
            if (((ArrayList) listK).size() == 0) {
                z0Var.f421770a.C4(-2, a3.f181960a.getString(R.string.hsj));
            } else {
                z0Var.f421770a.L1(listK, z16);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.TopStory.TopStoryVideoDataMgr", e16, "parseAndRequestVideoList error: %s", e16.getMessage());
            oh4.a.a(3);
            z0Var.f421770a.C4(-3, "ParseDataError");
        }
    }

    public static int c() {
        int i16 = w4.i(a3.f181960a);
        if (i16 == -1) {
            return 0;
        }
        if (i16 == 0) {
            return 1;
        }
        if (w4.o(a3.f181960a)) {
            return 2;
        }
        if (w4.p(a3.f181960a)) {
            return 3;
        }
        return w4.q(a3.f181960a) ? 4 : 0;
    }

    public static boolean f(ma6 ma6Var) {
        if (ma6Var == null) {
            return false;
        }
        if (ma6Var.f404812p0 != 1 || TextUtils.isEmpty(ma6Var.f404817u)) {
            return ma6Var.f404812p0 == 2 && !TextUtils.isEmpty(ma6Var.Z);
        }
        return true;
    }

    public static String g(String str, String str2, int i16, int i17, int i18) {
        if (x8.K0(str)) {
            return str;
        }
        return str + str2 + "Unicomtype=" + i16 + "&newnettype=" + i17 + "&Netoperator=" + i18;
    }

    public static boolean h(ma6 ma6Var, Context context) {
        if (ma6Var != null) {
            m2.j("MicroMsg.TopStory.TopStoryVideoDataMgr", "jumpToProfile sJumpType:%s", Integer.valueOf(ma6Var.f404812p0));
            int i16 = ma6Var.f404812p0;
            if (i16 == 1) {
                if (!x8.K0(ma6Var.f404817u)) {
                    Intent intent = new Intent();
                    intent.putExtra("rawUrl", ma6Var.f404817u);
                    oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
                    return true;
                }
            } else if (i16 == 2 && !TextUtils.isEmpty(ma6Var.Z)) {
                d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(ma6Var.Z, true);
                if (d3VarN == null || ((int) d3VarN.f61774x2) <= 0) {
                    m2.j("MicroMsg.TopStory.TopStoryVideoDataMgr", "jumpToProfile contact not exist, getNow", null);
                    boolean[] zArr = {false};
                    r3 r3VarP = tw4.e1.P(context, null, context.getString(R.string.gga), false, true, new w0(zArr));
                    try {
                        ((w6) x7.a()).a(ma6Var.Z, "", new x0(r3VarP, zArr, ma6Var, context));
                    } catch (Throwable th6) {
                        r3VarP.dismiss();
                        m2.e("MicroMsg.TopStory.TopStoryVideoDataMgr", "jumpToProfile err:%s", th6.getMessage());
                    }
                } else {
                    m2.j("MicroMsg.TopStory.TopStoryVideoDataMgr", "jumpToProfile contact exist", null);
                    Intent intent2 = new Intent();
                    intent2.putExtra("Contact_User", ma6Var.Z);
                    intent2.putExtra("biz_profile_tab_type", 1);
                    oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent2, null);
                }
                return true;
            }
        }
        return false;
    }

    public static void j(JSONArray jSONArray, ma6 ma6Var) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(0);
            ea6 ea6Var = new ea6();
            ma6Var.Y = ea6Var;
            ea6Var.f398079m = jSONObjectOptJSONObject.optString("bizuin");
            ma6Var.Y.f398077h = jSONObjectOptJSONObject.optString(d4.COL_ID);
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONArray("list").optJSONObject(0);
            ma6Var.Y.f398073d = jSONObjectOptJSONObject2.optInt("beginTime");
            ma6Var.Y.f398074e = jSONObjectOptJSONObject2.optInt("endTime");
            ma6Var.Y.f398075f = jSONObjectOptJSONObject2.optInt("minShowTime");
            ma6Var.Y.f398076g = jSONObjectOptJSONObject2.optInt("type");
            ma6Var.Y.f398078i = jSONObjectOptJSONObject2.optString(d4.COL_ID);
            JSONObject jSONObject = new JSONObject(jSONObjectOptJSONObject2.optString("dot"));
            ma6Var.Y.f398080n = new da6();
            ma6Var.Y.f398080n.f397253d = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            ma6Var.Y.f398080n.f397254e = jSONObject.optString("desc");
            ma6Var.Y.f398080n.f397255f = jSONObject.optString("relativeURL");
            ma6Var.Y.f398080n.f397256g = jSONObject.optString("originalId");
            ma6Var.Y.f398080n.f397257h = jSONObject.optString("weAppName");
            ma6Var.Y.f398080n.f397258i = jSONObject.optString("appId");
            ma6Var.Y.f398080n.f397259m = jSONObject.optString("avatar");
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List k(boolean r30, org.json.JSONArray r31) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 800
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x94.z0.k(boolean, org.json.JSONArray):java.util.List");
    }

    public static void l(JSONArray jSONArray, ma6 ma6Var) {
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            gt5 gt5Var = new gt5();
            gt5Var.f400285d = jSONArray.getJSONObject(i16).optString(d4.COL_ID);
            gt5Var.f400286e = jSONArray.getJSONObject(i16).optString("wording");
            gt5Var.f400287f = jSONArray.getJSONObject(i16).optLong("category");
            gt5Var.f400288g = jSONArray.getJSONObject(i16).optInt("actionType");
            gt5Var.f400289h = jSONArray.getJSONObject(i16).optString("url");
            gt5Var.f400290i = jSONArray.getJSONObject(i16).optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            gt5Var.f400291m = jSONArray.getJSONObject(i16).optString("subTitle");
            gt5Var.f400292n = jSONArray.getJSONObject(i16).optString("icon");
            ma6Var.D.add(gt5Var);
        }
    }

    public static void m(JSONObject jSONObject, ma6 ma6Var) {
        ka6 ka6Var = new ka6();
        ma6Var.T = ka6Var;
        ka6Var.f403008d = jSONObject.optString("detailWording");
        ma6Var.T.f403009e = jSONObject.optString("detailUrl");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("feedbackData");
        if (jSONArrayOptJSONArray != null) {
            for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                ym0 ym0Var = new ym0();
                ym0Var.f415324d = jSONArrayOptJSONArray.optJSONObject(i16).optString(d4.COL_ID, "");
                ym0Var.f415325e = jSONArrayOptJSONArray.optJSONObject(i16).optString("wording", "");
                ym0Var.f415326f = jSONArrayOptJSONArray.optJSONObject(i16).optBoolean("isUseToConfirm", false);
                ma6Var.T.f403010f.add(ym0Var);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void n(org.json.JSONObject r13, wq4.ma6 r14) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x94.z0.n(org.json.JSONObject, wq4.ma6):void");
    }

    public static void r(boolean z16, ma6 ma6Var, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("thumbUrl");
        ma6Var.f404804f = strOptString;
        if (z16) {
            ma6Var.f404807i = v2helper.VOIP_ENC_HEIGHT_LV1;
            ma6Var.f404808m = 640;
        } else {
            ma6Var.f404807i = com.tencent.mm.plugin.appbrand.jsapi.storage.e0.CTRL_INDEX;
            ma6Var.f404808m = CdnLogic.kAppTypeNewLife;
        }
        if (x8.K0(strOptString)) {
            ma6Var.f404804f = "http://shp.qpic.cn/qqvideo_ori/0/" + ma6Var.f404806h + String.format("_%s_%s/0", Integer.valueOf(ma6Var.f404807i), Integer.valueOf(ma6Var.f404808m));
        }
        m2.j("MicroMsg.TopStory.TopStoryVideoDataMgr", "setThumbnailUrl %s %s", ma6Var.f404806h, ma6Var.f404804f);
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x0062 A[Catch: all -> 0x01bd, TRY_LEAVE, TryCatch #3 {all -> 0x01bd, blocks: (B:139:0x0010, B:143:0x001a, B:168:0x0050, B:170:0x0062, B:175:0x0080, B:146:0x0027), top: B:258:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0080 A[Catch: all -> 0x01bd, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x01bd, blocks: (B:139:0x0010, B:143:0x001a, B:168:0x0050, B:170:0x0062, B:175:0x0080, B:146:0x0027), top: B:258:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x00a6 A[Catch: all -> 0x01b1, LOOP:0: B:179:0x00a0->B:181:0x00a6, LOOP_END, TryCatch #0 {all -> 0x01b1, blocks: (B:178:0x0096, B:179:0x00a0, B:181:0x00a6, B:182:0x00aa, B:184:0x00c1, B:187:0x00ca, B:189:0x00d0, B:191:0x00dd, B:192:0x00e6, B:193:0x00e9, B:195:0x00f2, B:197:0x00fb, B:199:0x0101, B:201:0x0107, B:203:0x011c, B:205:0x0125, B:208:0x012c, B:210:0x0132, B:212:0x0138, B:214:0x014c, B:216:0x0152, B:218:0x0158, B:220:0x0175, B:221:0x018c), top: B:252:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x00d0 A[Catch: all -> 0x01b1, TryCatch #0 {all -> 0x01b1, blocks: (B:178:0x0096, B:179:0x00a0, B:181:0x00a6, B:182:0x00aa, B:184:0x00c1, B:187:0x00ca, B:189:0x00d0, B:191:0x00dd, B:192:0x00e6, B:193:0x00e9, B:195:0x00f2, B:197:0x00fb, B:199:0x0101, B:201:0x0107, B:203:0x011c, B:205:0x0125, B:208:0x012c, B:210:0x0132, B:212:0x0138, B:214:0x014c, B:216:0x0152, B:218:0x0158, B:220:0x0175, B:221:0x018c), top: B:252:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0132 A[Catch: all -> 0x01b1, TryCatch #0 {all -> 0x01b1, blocks: (B:178:0x0096, B:179:0x00a0, B:181:0x00a6, B:182:0x00aa, B:184:0x00c1, B:187:0x00ca, B:189:0x00d0, B:191:0x00dd, B:192:0x00e6, B:193:0x00e9, B:195:0x00f2, B:197:0x00fb, B:199:0x0101, B:201:0x0107, B:203:0x011c, B:205:0x0125, B:208:0x012c, B:210:0x0132, B:212:0x0138, B:214:0x014c, B:216:0x0152, B:218:0x0158, B:220:0x0175, B:221:0x018c), top: B:252:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x00aa A[EDGE_INSN: B:261:0x00aa->B:182:0x00aa BREAK  A[LOOP:0: B:179:0x00a0->B:181:0x00a6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x00e9 A[EDGE_INSN: B:262:0x00e9->B:193:0x00e9 BREAK  A[LOOP:1: B:187:0x00ca->B:192:0x00e6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:270:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:271:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void s(wq4.ma6 r17, java.lang.String r18, java.lang.String r19) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x94.z0.s(wq4.ma6, java.lang.String, java.lang.String):void");
    }

    public List b() {
        return this.f421770a.v0().f402233u;
    }

    public ma6 d(int i16) {
        synchronized (this) {
            if (i16 >= 0) {
                if (i16 < ((LinkedList) b()).size()) {
                    return (ma6) ((LinkedList) b()).get(i16);
                }
            }
            return null;
        }
    }

    public int e() {
        return ((LinkedList) b()).size();
    }

    public void i() {
        if (this.f421773d != null) {
            rg0.j1.d().d(this.f421773d);
            this.f421773d = null;
        }
        if (this.f421774e != null) {
            rg0.j1.d().d(this.f421774e);
            this.f421774e = null;
        }
        rg0.j1.d().s(1943, this.f421775f);
    }

    public void o(int i16) {
        synchronized (this) {
            if (i16 >= 0) {
                if (i16 < ((LinkedList) b()).size()) {
                    ((LinkedList) b()).remove(i16);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean p(int i16) {
        byte b16;
        String string;
        if (this.f421771b) {
            m2.s("MicroMsg.TopStory.TopStoryVideoDataMgr", "RequestingData", null);
            return false;
        }
        m2.j("MicroMsg.TopStory.TopStoryVideoDataMgr", "requestData: %s", Integer.valueOf(i16));
        this.f421771b = true;
        ja6 ja6VarA = h94.b0.a(this.f421770a.v0());
        ja6VarA.f402231s = i16;
        if (!x8.K0(this.f421770a.v0().f402219d)) {
            t20 t20Var = new t20();
            t20Var.f410410d = "relevant_vid";
            t20Var.f410412f = this.f421770a.v0().f402219d;
            ja6VarA.f402229q.add(t20Var);
        }
        if (!x8.K0(this.f421770a.v0().f402220e)) {
            t20 t20Var2 = new t20();
            t20Var2.f410410d = "relevant_expand";
            t20Var2.f410412f = this.f421770a.v0().f402220e;
            ja6VarA.f402229q.add(t20Var2);
        }
        if (!x8.K0(this.f421770a.v0().f402221f)) {
            t20 t20Var3 = new t20();
            t20Var3.f410410d = "relevant_pre_searchid";
            t20Var3.f410412f = this.f421770a.v0().f402221f;
            ja6VarA.f402229q.add(t20Var3);
        }
        if (!x8.K0(this.f421770a.v0().f402222g)) {
            t20 t20Var4 = new t20();
            t20Var4.f410410d = "relevant_shared_openid";
            t20Var4.f410412f = this.f421770a.v0().f402222g;
            ja6VarA.f402229q.add(t20Var4);
        }
        if (this.f421770a.v0().f402228p != null) {
            t20 t20Var5 = new t20();
            t20Var5.f410410d = "rec_category";
            t20Var5.f410411e = this.f421770a.v0().f402228p.f400287f;
            ja6VarA.f402229q.add(t20Var5);
        } else {
            t20 t20Var6 = new t20();
            t20Var6.f410410d = "rec_category";
            t20Var6.f410411e = this.f421770a.v0().f402223h;
            ja6VarA.f402229q.add(t20Var6);
        }
        Iterator it = ja6VarA.f402229q.iterator();
        while (true) {
            if (!it.hasNext()) {
                b16 = true;
                break;
            }
            if ("show_tag_list".equals(((t20) it.next()).f410410d)) {
                b16 = false;
                break;
            }
        }
        if (this.f421770a.v0().f402228p != null && b16 != false) {
            t20 t20Var7 = new t20();
            t20Var7.f410410d = "show_tag_list";
            t20Var7.f410412f = this.f421770a.v0().f402228p.f400285d;
            ja6VarA.f402229q.add(t20Var7);
        }
        t20 t20Var8 = new t20();
        t20Var8.f410410d = "fetch_seed_videoinfo";
        if (this.f421770a.v0().f402228p == null || x8.K0(this.f421770a.v0().f402228p.f400285d)) {
            t20Var8.f410411e = 1L;
        } else {
            t20Var8.f410411e = 0L;
        }
        ja6VarA.f402229q.add(t20Var8);
        if (e() == 1) {
            ma6 ma6VarD = d(0);
            t20 t20Var9 = new t20();
            t20Var9.f410410d = "first_video_tag_list";
            t20Var9.f410412f = h94.b0.s(ma6VarD.D).toString();
            ja6VarA.f402229q.add(t20Var9);
        }
        HashMap map = (HashMap) this.f421770a.q4().f421613a;
        if (map.size() > 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(map.values());
            StringBuffer stringBuffer = new StringBuffer("");
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                j94.e eVar = (j94.e) it5.next();
                stringBuffer.append(eVar.f278724b ? 1 : 0);
                stringBuffer.append("_");
                stringBuffer.append(eVar.f278723a.f404806h);
                stringBuffer.append(";");
            }
            string = stringBuffer.toString();
        } else {
            string = null;
        }
        if (!x8.K0(string)) {
            t20 t20Var10 = new t20();
            t20Var10.f410410d = "client_exposed_info";
            t20Var10.f410412f = string;
            ja6VarA.f402229q.add(t20Var10);
        }
        t20 t20Var11 = new t20();
        t20Var11.f410410d = "is_prefetch";
        t20Var11.f410411e = this.f421772c;
        ja6VarA.f402229q.add(t20Var11);
        if (this.f421773d != null) {
            rg0.j1.d().d(this.f421773d);
            this.f421773d = null;
        }
        this.f421773d = new k94.k(ja6VarA);
        rg0.j1.d().g(this.f421773d);
        rg0.j1.d().a(1943, this.f421775f);
        oh4.a.a(0);
        return true;
    }

    public void q(ja6 ja6Var, int i16) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            List listB = b();
            if (!x8.L0(listB)) {
                LinkedList linkedList = (LinkedList) listB;
                if (i16 < linkedList.size()) {
                    int i17 = i16 > 0 ? i16 - 1 : 0;
                    for (int i18 = i17; i18 < linkedList.size() && i18 < i17 + 10; i18++) {
                        arrayList.add(((ma6) linkedList.get(i18)).f404806h);
                    }
                    k94.e eVar = new k94.e(ja6Var, arrayList);
                    rg0.j1.d().g(eVar);
                    rg0.j1.d().a(2579, new t0(this, eVar));
                }
            }
        }
    }
}
