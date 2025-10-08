package h94;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import bv4.n0;
import com.eclipsesource.mmv8.Platform;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.dynamite.ProviderConstants;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import com.tencent.wxmm.v2helper;
import dz0.w6;
import gl.d4;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import r90.q3;
import tq4.lf;
import vn.w0;
import wq4.gt5;
import wq4.ha6;
import wq4.ja6;
import wq4.ka6;
import wq4.kq2;
import wq4.lk2;
import wq4.ma6;
import wq4.oa6;
import wq4.t20;
import wq4.ux6;
import wq4.ym0;

/* loaded from: classes14.dex */
public abstract class b0 {
    public static final ja6 a(ja6 ja6Var) {
        ja6 ja6Var2 = new ja6();
        ja6Var2.f402230r = ja6Var.f402230r;
        ja6Var2.f402224i = ja6Var.f402224i;
        ja6Var2.f402226n = ja6Var.f402226n;
        ja6Var2.f402225m = ja6Var.f402225m;
        ja6Var2.f402227o = ja6Var.f402227o;
        ja6Var2.f402223h = ja6Var.f402223h;
        ja6Var2.f402220e = ja6Var.f402220e;
        ja6Var2.f402221f = ja6Var.f402221f;
        ja6Var2.f402222g = ja6Var.f402222g;
        ja6Var2.f402219d = ja6Var.f402219d;
        ja6Var2.f402229q.addAll(ja6Var.f402229q);
        ja6Var2.f402236x = ja6Var.f402236x;
        ja6Var2.f402237y = ja6Var.f402237y;
        ja6Var2.f402238z = ja6Var.f402238z;
        return ja6Var2;
    }

    public static List b(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
            gt5 gt5Var = new gt5();
            gt5Var.f400285d = jSONObjectOptJSONObject.optString(d4.COL_ID, "");
            gt5Var.f400286e = jSONObjectOptJSONObject.optString("wording", "");
            gt5Var.f400287f = jSONObjectOptJSONObject.optLong("category", 0L);
            gt5Var.f400288g = jSONObjectOptJSONObject.optInt("actionType", 0);
            gt5Var.f400289h = jSONObjectOptJSONObject.optString("url", "");
            gt5Var.f400290i = jSONObjectOptJSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
            gt5Var.f400291m = jSONObjectOptJSONObject.optString("subTitle", "");
            gt5Var.f400292n = jSONObjectOptJSONObject.optString("icon", "");
            arrayList.add(gt5Var);
        }
        return arrayList;
    }

    public static String c(int i16, String str, String str2, String str3, String str4, String str5, int i17, int i18, String str6, String str7, boolean z16, long j16) {
        HashMap map = new HashMap();
        if (j16 > 0) {
            map.put(AppMeasurement.Param.TIMESTAMP, String.valueOf(j16));
        }
        if (!x8.K0(str4)) {
            map.put("redPointMsgId", str4);
        }
        if (!x8.K0(str)) {
            map.put("sessionId", str);
        }
        if (!x8.K0(str2)) {
            map.put("query", str2);
        }
        if (!x8.K0(str3)) {
            map.put("requestId", str3);
            map.put("pRequestId", str3);
            map.put(TPReportKeys.Common.COMMON_SEQ, str3);
        }
        if (!x8.K0(str7)) {
            map.put("extParams", str7);
        }
        map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, String.valueOf(i16));
        map.put("isPrerender", z16 ? "0" : "1");
        if (!x8.K0(str5)) {
            map.put("tabInfo", str5);
        }
        if (i17 > 0) {
            map.put("contentReddot", "" + i17);
        }
        if (i18 > 0) {
            map.put("numberReddot", "" + i18);
        }
        map.put(Scopes.PROFILE, "1");
        if (!x8.K0(str6)) {
            map.put("homeMsgId", str6);
        }
        try {
            map.put("deviceName", URLEncoder.encode(lf.f366623d, "utf8"));
            map.put("deviceBrand", URLEncoder.encode(Build.BRAND, "utf8"));
            map.put("deviceModel", URLEncoder.encode(w0.m(), "utf8"));
            map.put("ostype", vn.q.f384896e);
        } catch (UnsupportedEncodingException e16) {
            m2.n("MicroMsg.TopStory.TopStoryApiLogic", e16, "", new Object[0]);
        }
        return e(map);
    }

    public static HashMap d(Context context) {
        HashMap map = new HashMap();
        r(map);
        int i16 = lf.f366620a;
        map.put("ostype", vn.q.f384896e);
        try {
            map.put("deviceName", URLEncoder.encode(lf.f366623d, "utf8"));
            map.put("deviceBrand", URLEncoder.encode(Build.BRAND, "utf8"));
        } catch (UnsupportedEncodingException e16) {
            m2.n("MicroMsg.TopStory.TopStoryApiLogic", e16, "", new Object[0]);
        }
        ((q90.g) ((q3) n0.c(q3.class))).fa();
        map.put("imei", "");
        map.put("isOverseaApp", x8.P0(context) ? "1" : "0");
        return map;
    }

    public static String e(HashMap map) {
        r(map);
        StringBuffer stringBuffer = new StringBuffer("file://");
        stringBuffer.append(o1.f(1).l());
        stringBuffer.append("/app.html?");
        stringBuffer.append(o1.j(map));
        return stringBuffer.toString();
    }

    public static final oa6 f(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            oa6 oa6Var = (oa6) it.next();
            if (oa6Var != null && !x8.K0(oa6Var.f406399d)) {
                return oa6Var;
            }
        }
        return null;
    }

    public static String g() {
        return vj0.b.h() + "topstory/homecache/";
    }

    public static String h() {
        return vj0.b.h() + "topstory/negcache/";
    }

    public static String i() {
        return a3.f181960a.getCacheDir() + "/topstory/";
    }

    public static String j(String str) {
        return a3.f181960a.getCacheDir() + "/topstory/" + str + "/";
    }

    public static final boolean k(int i16) {
        return i16 == 20002;
    }

    public static final boolean l(int i16) {
        return i16 == 110 || i16 == 700;
    }

    public static final boolean m(int i16) {
        return i16 == 100;
    }

    public static final boolean n(int i16) {
        return i16 == 666;
    }

    public static final void o(List list, String str) {
        if (x8.K0(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                t20 t20Var = new t20();
                t20Var.f410410d = jSONObject.optString("key", "");
                t20Var.f410411e = jSONObject.optInt("uintValue", 0);
                t20Var.f410412f = jSONObject.optString("textValue", "");
                list.add(t20Var);
            }
        } catch (Exception unused) {
        }
    }

    public static final ja6 p(JSONObject jSONObject) {
        ja6 ja6Var = new ja6();
        ja6Var.f402226n = jSONObject.optString("query", "");
        ja6Var.f402224i = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 21);
        ja6Var.f402230r = UUID.randomUUID().toString();
        ja6Var.f402221f = jSONObject.optString("searchId", "");
        if (w4.s(a3.f181960a) && !w4.y(a3.f181960a)) {
            ja6Var.f402232t = true;
        }
        String strOptString = jSONObject.optString("videoId", "");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(jSONObject.optString("videoUrls", ""));
            if (jSONArray.length() > 0) {
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    oa6 oa6Var = new oa6();
                    oa6Var.f406399d = jSONArray.getString(i16);
                    arrayList.add(oa6Var);
                }
            }
        } catch (JSONException unused) {
        }
        if (!x8.K0(strOptString)) {
            ma6 ma6Var = new ma6();
            ja6Var.f402227o = ma6Var;
            ma6Var.f404802d = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
            ja6Var.f402227o.f404804f = jSONObject.optString("thumbUrl", "");
            ja6Var.f402227o.f404805g = jSONObject.optInt("mediaDuration", 0);
            ma6 ma6Var2 = ja6Var.f402227o;
            ma6Var2.f404806h = strOptString;
            ma6Var2.f404821y = jSONObject.optString("strPlayCount", "");
            ja6Var.f402227o.f404809n = jSONObject.optString("shareUrl", "");
            ja6Var.f402227o.f404810o = jSONObject.optString("shareTitle", "");
            ja6Var.f402227o.f404822z = jSONObject.optString("titleUrl", "");
            ja6Var.f402227o.f404811p = jSONObject.optString("shareDesc", "");
            ja6Var.f402227o.f404813q = jSONObject.optString("shareImgUrl", "");
            ja6Var.f402227o.f404814r = jSONObject.optString("shareString", "");
            ja6Var.f402227o.f404815s = jSONObject.optString("shareStringUrl", "");
            ja6Var.f402227o.f404816t = jSONObject.optString(oa.b.SOURCE, "");
            ja6Var.f402227o.f404817u = jSONObject.optString("sourceUrl", "");
            ja6Var.f402227o.f404818v = jSONObject.optInt("relevant_category", -1);
            ja6Var.f402227o.f404819w = jSONObject.optString("shareOpenId", "");
            ja6Var.f402227o.G = jSONObject.optString("docID", "");
            ja6Var.f402227o.f404801J = jSONObject.optInt("videoSize", 0);
            ja6Var.f402227o.E = SystemClock.elapsedRealtime();
            ja6Var.f402227o.A = jSONObject.optInt("itemType", 0);
            try {
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString("block", ""));
                ja6Var.f402227o.H = jSONObject2.optLong("resultType");
                ja6Var.f402227o.I = jSONObject2.optLong("type");
            } catch (JSONException unused2) {
            }
            ja6Var.f402227o.f404820x = jSONObject.optString("expand", "");
            ja6Var.f402227o.K.addAll(arrayList);
            oa6 oa6VarF = f(arrayList);
            if (oa6VarF != null) {
                ma6 ma6Var3 = ja6Var.f402227o;
                ma6Var3.f404803e = oa6VarF.f406399d;
                ma6Var3.U = oa6VarF.f406400e;
            }
            if (x8.K0(ja6Var.f402227o.f404804f)) {
                ja6Var.f402227o.f404804f = "http://shp.qpic.cn/qqvideo_ori/0/" + ja6Var.f402227o.f404806h + String.format("_%s_%s/0", Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.storage.e0.CTRL_INDEX), Integer.valueOf(CdnLogic.kAppTypeNewLife));
            }
            String strOptString2 = jSONObject.optString("tagList", "");
            if (!x8.K0(strOptString2)) {
                try {
                    ja6Var.f402227o.D.addAll(b(new JSONArray(strOptString2)));
                } catch (Exception unused3) {
                }
            }
            if (!jSONObject.optBoolean("not_show_feedback", false)) {
                ja6Var.f402227o.T = new ka6();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("feedbackObj");
                if (jSONObjectOptJSONObject != null) {
                    ja6Var.f402227o.T.f403008d = jSONObjectOptJSONObject.optString("detailWording");
                    ja6Var.f402227o.T.f403009e = jSONObjectOptJSONObject.optString("detailUrl");
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("feedbackData");
                    if (jSONArrayOptJSONArray != null) {
                        for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                            ym0 ym0Var = new ym0();
                            ym0Var.f415324d = jSONArrayOptJSONArray.optJSONObject(i17).optString(d4.COL_ID, "");
                            ym0Var.f415325e = jSONArrayOptJSONArray.optJSONObject(i17).optString("wording", "");
                            ja6Var.f402227o.T.f403010f.add(ym0Var);
                        }
                    }
                }
            }
            String strOptString3 = jSONObject.optString("show_tag_list", "");
            if (!x8.K0(strOptString3)) {
                try {
                    ja6Var.f402227o.D.addAll(b(new JSONArray(strOptString3)));
                } catch (JSONException unused4) {
                }
            }
            ja6Var.f402223h = ja6Var.f402227o.f404818v;
            ja6Var.f402220e = jSONObject.optString("expand", "");
            ja6Var.f402225m = "";
            ma6 ma6Var4 = ja6Var.f402227o;
            ja6Var.f402219d = ma6Var4.f404806h;
            ma6Var4.L = jSONObject.optInt("switchFlag", 0);
            ja6Var.f402227o.R = jSONObject.optJSONObject("colikeInfo") != null && jSONObject.optJSONObject("colikeInfo").optBoolean("isSelfThumb");
            ja6Var.f402227o.S = jSONObject.optJSONObject("colikeInfo") != null ? jSONObject.optJSONObject("colikeInfo").optString("byPass", "") : "";
            if (ja6Var.f402223h == 100203) {
                ma6 ma6Var5 = ja6Var.f402227o;
                ma6Var5.f404807i = v2helper.VOIP_ENC_HEIGHT_LV1;
                ma6Var5.f404808m = 640;
            } else {
                ma6 ma6Var6 = ja6Var.f402227o;
                ma6Var6.f404807i = com.tencent.mm.plugin.appbrand.jsapi.storage.e0.CTRL_INDEX;
                ma6Var6.f404808m = CdnLogic.kAppTypeNewLife;
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("secondVideoInfo");
            if (jSONObjectOptJSONObject2 != null) {
                ja6Var.f402227o.N = new ha6();
                ja6Var.f402227o.N.f400687d = jSONObjectOptJSONObject2.optInt("videoSecondType");
                ja6Var.f402227o.N.f400690g = jSONObjectOptJSONObject2.optInt("requestDuration");
                ja6Var.f402227o.N.f400691h = jSONObjectOptJSONObject2.optInt("requestPercent");
            }
            String strOptString4 = jSONObject.optString("videoChannelTitle", "");
            if (!x8.K0(strOptString4)) {
                long j16 = ja6Var.f402223h;
                if (j16 == 100202 || j16 == 100204 || j16 == 100205) {
                    gt5 gt5Var = new gt5();
                    ja6Var.f402228p = gt5Var;
                    gt5Var.f400290i = strOptString4;
                }
            }
            String strOptString5 = jSONObject.optString("extReqParams", "");
            if (!x8.K0(strOptString5)) {
                try {
                    JSONArray jSONArray2 = new JSONArray(strOptString5);
                    for (int i18 = 0; i18 < jSONArray2.length(); i18++) {
                        JSONObject jSONObject3 = jSONArray2.getJSONObject(i18);
                        t20 t20Var = new t20();
                        t20Var.f410410d = jSONObject3.optString("key", "");
                        t20Var.f410411e = jSONObject3.optInt("uintValue", 0);
                        t20Var.f410412f = jSONObject3.optString("textValue", "");
                        ja6Var.f402229q.add(t20Var);
                    }
                } catch (Exception unused5) {
                }
            }
            String strOptString6 = jSONObject.optString("preNetType", "");
            ja6Var.f402237y = strOptString6;
            if (strOptString6.equals("wangka")) {
                ja6Var.f402238z = 1;
            } else if (ja6Var.f402237y.equals("2g") || ja6Var.f402237y.equals("3g") || ja6Var.f402237y.equals("4g")) {
                ja6Var.f402238z = 2;
            } else {
                ja6Var.f402238z = 0;
            }
        }
        return ja6Var;
    }

    public static final ja6 q(ux6 ux6Var, int i16, String str) {
        ja6 ja6Var = new ja6();
        ja6Var.f402230r = UUID.randomUUID().toString();
        ma6 ma6Var = new ma6();
        ja6Var.f402227o = ma6Var;
        ma6Var.f404802d = ux6Var.f412064n;
        ma6Var.G = "video-" + ux6Var.f412057d;
        ma6 ma6Var2 = ja6Var.f402227o;
        ma6Var2.f404806h = ux6Var.f412057d;
        String str2 = ux6Var.f412075y;
        ma6Var2.f404804f = str2;
        if (x8.K0(str2)) {
            ja6Var.f402227o.f404804f = "http://shp.qpic.cn/qqvideo_ori/0/" + ux6Var.f412057d + String.format("_%s_%s/0", Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.storage.e0.CTRL_INDEX), Integer.valueOf(CdnLogic.kAppTypeNewLife));
        }
        ma6 ma6Var3 = ja6Var.f402227o;
        ma6Var3.f404821y = ux6Var.f412062i;
        ma6Var3.f404816t = ux6Var.f412069s;
        ma6Var3.f404817u = ux6Var.f412070t;
        String str3 = ux6Var.f412058e;
        ma6Var3.f404820x = str3;
        ma6Var3.B = str3;
        ma6Var3.f404814r = ux6Var.f412067q;
        if (ux6Var.f412074x == 100203) {
            ma6Var3.f404807i = v2helper.VOIP_ENC_HEIGHT_LV1;
            ma6Var3.f404808m = 640;
        } else {
            ma6Var3.f404807i = com.tencent.mm.plugin.appbrand.jsapi.storage.e0.CTRL_INDEX;
            ma6Var3.f404808m = CdnLogic.kAppTypeNewLife;
        }
        ma6Var3.E = System.currentTimeMillis();
        if (!x8.K0(ux6Var.f412073w)) {
            try {
                JSONArray jSONArray = new JSONArray(ux6Var.f412073w);
                for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i17);
                    gt5 gt5Var = new gt5();
                    gt5Var.f400285d = jSONObject.optString(d4.COL_ID);
                    gt5Var.f400286e = jSONObject.optString("wording");
                    gt5Var.f400287f = jSONObject.optLong("category");
                    gt5Var.f400288g = jSONObject.optInt("actionType");
                    gt5Var.f400289h = jSONObject.optString("url");
                    gt5Var.f400290i = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                    gt5Var.f400291m = jSONObject.optString("subTitle");
                    gt5Var.f400292n = jSONObject.optString("icon");
                    ja6Var.f402227o.D.add(gt5Var);
                }
            } catch (Exception unused) {
            }
        }
        ja6Var.f402219d = ux6Var.f412057d;
        ja6Var.f402220e = ux6Var.f412058e;
        ja6Var.f402221f = ux6Var.f412059f;
        ja6Var.f402222g = ux6Var.f412060g;
        long j16 = ux6Var.f412074x;
        ja6Var.f402223h = j16;
        if (j16 <= 0) {
            ja6Var.f402223h = 100201L;
        }
        ja6Var.f402232t = false;
        if (!x8.K0(ux6Var.f412072v)) {
            o(ja6Var.f402229q, ux6Var.f412072v);
        }
        ja6Var.f402225m = "";
        ja6Var.f402224i = i16;
        ja6Var.f402226n = str;
        if (!x8.K0(ux6Var.f412076z)) {
            gt5 gt5Var2 = new gt5();
            ja6Var.f402228p = gt5Var2;
            gt5Var2.f400290i = ux6Var.f412076z;
        }
        return ja6Var;
    }

    public static void r(HashMap map) {
        map.put("lang", k2.f(a3.f181960a));
        map.put("platform", Platform.ANDROID);
        map.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, String.valueOf(o1.f(1).b()));
        map.put(DownloadInfo.NETTYPE, o1.b());
        map.put("isClientLoading", "1");
        map.put("wechatVersion", com.tencent.mm.sdk.platformtools.z.f182622g);
        float fQ = is4.a.q(a3.f181960a);
        if (fQ != 1.0f && fQ != 0.8f && fQ != 1.1f && fQ != 1.12f && fQ != 1.125f && fQ != 1.4f && fQ != 1.55f && fQ != 1.65f) {
            fQ = 1.0f;
        }
        map.put("fontRatio", String.valueOf(fQ));
        ((f60.v) n0.c(f60.v.class)).getClass();
        map.put("showNewlife", "0");
        boolean zSa = ((wb3.v) ((f60.v) n0.c(f60.v.class))).sa();
        map.put("enableUniformReddot", zSa ? "1" : "0");
        if (zSa) {
            String str = ((wb3.v) ((f60.v) n0.c(f60.v.class))).f390370d;
            String str2 = "";
            try {
                ra raVarI0 = ((w6) ((f5) n0.c(f5.class))).ke().I0("NewLife.Entrance");
                if (raVarI0 != null) {
                    cc3.b bVar = new cc3.b();
                    lk2 lk2Var = raVarI0.field_ctrInfo;
                    String str3 = lk2Var != null ? lk2Var.f404138h : null;
                    if (str3 == null) {
                        str3 = "";
                    }
                    bVar.o(str3);
                    ((o94.z) ((a0) n0.c(a0.class))).getClass();
                    int iH = o94.u.h(raVarI0);
                    com.tencent.mm.protobuf.g byteString = raVarI0.N.getByteString(7);
                    if (byteString != null) {
                        kq2 kq2Var = new kq2();
                        kq2Var.parseFrom(byteString.f181696a);
                        com.tencent.mm.protobuf.g byteString2 = kq2Var.getByteString(4);
                        String strI = byteString2 != null ? byteString2.i() : null;
                        if (strI == null) {
                            strI = "";
                        }
                        bVar.k(strI);
                        bVar.m(iH);
                    }
                    String string = bVar.toJson().toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    m2.j(str, "getRedDotParamsJson: jsonString:".concat(string), null);
                    str2 = string;
                }
            } catch (Exception e16) {
                m2.e(str, "getRedDotParamsJson " + e16, null);
            }
            map.put("reddotParams", Uri.encode(str2));
        }
    }

    public static JSONArray s(List list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (int i16 = 0; i16 < list.size(); i16++) {
            try {
                JSONObject jSONObject = new JSONObject();
                gt5 gt5Var = (gt5) list.get(i16);
                jSONObject.put(d4.COL_ID, gt5Var.f400285d);
                jSONObject.put("wording", gt5Var.f400286e);
                jSONObject.put("category", gt5Var.f400287f);
                jSONObject.put("actionType", gt5Var.f400288g);
                jSONObject.put("url", gt5Var.f400289h);
                jSONObject.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, gt5Var.f400290i);
                jSONObject.put("subTitle", gt5Var.f400291m);
                jSONObject.put("icon", gt5Var.f400292n);
                jSONArray.put(jSONObject);
            } catch (Exception unused) {
            }
        }
        return jSONArray;
    }
}
