package wt3;

import android.content.Context;
import bv3.o0;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.d0;
import iw1.e0;
import java.util.Arrays;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import oy1.e;
import qr3.d;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a */
    public static final a f417221a = new a();

    public static final boolean a(String str) {
        SnsMethodCalculate.markStartTimeMs("checkParseCombineShareJson", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
        if (x8.K0(str)) {
            m2.j("CombineShareHelper", "checkParseCombineShareJson, xml is null", null);
            SnsMethodCalculate.markEndTimeMs("checkParseCombineShareJson", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("type") && o.b("ad_canvas_page", jSONObject.optString("type"))) {
                SnsMethodCalculate.markEndTimeMs("checkParseCombineShareJson", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
                return true;
            }
        } catch (JSONException e16) {
            m2.e("CombineShareHelper", "checkParseCombineShareJson, exp is " + e16, null);
        }
        SnsMethodCalculate.markEndTimeMs("checkParseCombineShareJson", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
        return false;
    }

    public static final boolean b(Context context, String str, String str2, String str3, Long l16, String str4) {
        SnsMethodCalculate.markStartTimeMs("doJumpAdLandingPageNativeUI", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
        if (context == null) {
            m2.e("CombineShareHelper", "doJumpAdLandingPageNativeUI, context is null", null);
            SnsMethodCalculate.markEndTimeMs("doJumpAdLandingPageNativeUI", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
            return false;
        }
        if (x8.K0(str)) {
            m2.j("CombineShareHelper", "doJumpAdLandingPageNativeUI, adParams is null", null);
            SnsMethodCalculate.markEndTimeMs("doJumpAdLandingPageNativeUI", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
            return false;
        }
        if (!f417221a.e()) {
            m2.j("CombineShareHelper", "doJumpAdLandingPageNativeUI, not support combine share", null);
            SnsMethodCalculate.markEndTimeMs("doJumpAdLandingPageNativeUI", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
            return false;
        }
        try {
            if (a(str)) {
                boolean zF = o0.f(f(str), 5, context, l16, str4, str2, str3);
                SnsMethodCalculate.markEndTimeMs("doJumpAdLandingPageNativeUI", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
                return zF;
            }
            m2.j("CombineShareHelper", "doJumpAdLandingPageNativeUI, adParams type is not support", null);
            SnsMethodCalculate.markEndTimeMs("doJumpAdLandingPageNativeUI", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
            return false;
        } catch (Throwable th6) {
            m2.e("CombineShareHelper", "doJumpAdLandingPageNativeUI, exp is " + th6, null);
            SnsMethodCalculate.markEndTimeMs("doJumpAdLandingPageNativeUI", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
            return false;
        }
    }

    public static final b f(String str) {
        String str2 = "parseCombineShareJson";
        String str3 = "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper";
        SnsMethodCalculate.markStartTimeMs("parseCombineShareJson", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
        if (x8.K0(str)) {
            m2.j("CombineShareHelper", "parseCombineShareJson, xml is null", null);
            SnsMethodCalculate.markEndTimeMs("parseCombineShareJson", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("pageId");
            String str4 = strOptString == null ? "" : strOptString;
            String strOptString2 = jSONObject.optString("uxInfo");
            String str5 = strOptString2 == null ? "" : strOptString2;
            String strOptString3 = jSONObject.optString("canvasDynamicInfo");
            String str6 = strOptString3 == null ? "" : strOptString3;
            String strOptString4 = jSONObject.optString("originSnsId");
            String str7 = strOptString4 == null ? "" : strOptString4;
            String strOptString5 = jSONObject.optString("originUxInfo");
            String str8 = strOptString5 == null ? "" : strOptString5;
            int iOptInt = jSONObject.optInt("originAdType");
            String strOptString6 = jSONObject.optString("originAid");
            if (strOptString6 == null) {
                strOptString6 = "";
            }
            String strOptString7 = jSONObject.optString("originTraceId");
            if (strOptString7 == null) {
                strOptString7 = "";
            }
            String strOptString8 = jSONObject.optString("originAdCanvasExt");
            if (strOptString8 == null) {
                strOptString8 = "";
            }
            int iOptInt2 = jSONObject.optInt("isInteractiveCanvas");
            try {
                m2.j("CombineShareHelper", "parseCombineShareJson, pageId is " + str4 + ", uxInfo is " + str5 + ", canvasDynamicInfo is " + str6 + ", originSnsId is " + str7 + ", originUxInfo is " + str8 + ", originAdType is " + iOptInt + ", originAid is " + strOptString6 + ", originTraceId is " + strOptString7 + ", originAdCanvasExt is " + strOptString8 + ", isInteractiveCanvas is " + iOptInt2, null);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("giveHBCardInfo");
                if (jSONObjectOptJSONObject == null) {
                    b bVar = new b(str4, str5, str6, str7, str8, iOptInt, strOptString6, strOptString7, strOptString8, iOptInt2, null);
                    SnsMethodCalculate.markEndTimeMs("parseCombineShareJson", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
                    return bVar;
                }
                d dVar = new d();
                dVar.f339401a = jSONObjectOptJSONObject.optString("twistCardId");
                dVar.f339402b = jSONObjectOptJSONObject.optString("giveCardId");
                dVar.f339403c = jSONObjectOptJSONObject.optString("senderUserName");
                dVar.f339404d = jSONObjectOptJSONObject.optString("senderNickName");
                dVar.f339405e = jSONObjectOptJSONObject.optInt("subCardType");
                try {
                    dVar.f339406f = jSONObjectOptJSONObject.optLong("shareTime");
                    m2.j("CombineShareHelper", "parseCombineShareJson, twistCardId is " + dVar.f339401a + ", giveCardId is " + dVar.f339402b + ", senderUserName is " + dVar.f339403c + ", senderNickName is " + dVar.f339404d + ", subCardType is " + dVar.f339405e + ", shareTime is " + dVar.f339406f, null);
                    b bVar2 = new b(str4, str5, str6, str7, str8, iOptInt, strOptString6, strOptString7, strOptString8, iOptInt2, dVar);
                    SnsMethodCalculate.markEndTimeMs("parseCombineShareJson", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
                    return bVar2;
                } catch (Throwable th6) {
                    th = th6;
                    str2 = "parseCombineShareJson";
                    str3 = "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper";
                    m2.e("CombineShareHelper", "parseCombineShareJson, exp is " + th, null);
                    SnsMethodCalculate.markEndTimeMs(str2, str3);
                    return null;
                }
            } catch (Throwable th7) {
                th = th7;
                str2 = "parseCombineShareJson";
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    public final String c(b bVar) {
        SnsMethodCalculate.markStartTimeMs("generateAdCanvasShareXml", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
        if (bVar == null) {
            m2.e("CombineShareHelper", "generateAdCanvasShareXml, combineShareParams is null", null);
            SnsMethodCalculate.markEndTimeMs("generateAdCanvasShareXml", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer("<canvasShareInfo>");
        SnsMethodCalculate.markStartTimeMs("getPageId", "com.tencent.mm.plugin.sns.ad.share.CombineShareParams");
        SnsMethodCalculate.markEndTimeMs("getPageId", "com.tencent.mm.plugin.sns.ad.share.CombineShareParams");
        String str = String.format("<canvasId>%s</canvasId>", Arrays.copyOf(new Object[]{bVar.f417222a}, 1));
        o.f(str, "format(...)");
        stringBuffer.append(str);
        SnsMethodCalculate.markStartTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.share.CombineShareParams");
        SnsMethodCalculate.markEndTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.share.CombineShareParams");
        String str2 = String.format("<uxInfo>%s</uxInfo>", Arrays.copyOf(new Object[]{bVar.f417223b}, 1));
        o.f(str2, "format(...)");
        stringBuffer.append(str2);
        SnsMethodCalculate.markStartTimeMs("getCanvasDynamicInfo", "com.tencent.mm.plugin.sns.ad.share.CombineShareParams");
        SnsMethodCalculate.markEndTimeMs("getCanvasDynamicInfo", "com.tencent.mm.plugin.sns.ad.share.CombineShareParams");
        boolean z16 = x8.f182599a;
        String str3 = bVar.f417224c;
        String str4 = str3 != null ? str3 : "";
        if (!x8.K0(str4)) {
            String str5 = String.format("<canvasDynamicInfo>%s</canvasDynamicInfo>", Arrays.copyOf(new Object[]{x8.p(str4)}, 1));
            o.f(str5, "format(...)");
            stringBuffer.append(str5);
        }
        stringBuffer.append("</canvasShareInfo>");
        m2.j("CombineShareHelper", "generateAdCanvasShareXml, replacedXml is " + ((Object) stringBuffer), null);
        String string = stringBuffer.toString();
        o.f(string, "toString(...)");
        SnsMethodCalculate.markEndTimeMs("generateAdCanvasShareXml", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
        return string;
    }

    public final String d(b bVar) {
        SnsMethodCalculate.markStartTimeMs("generateAdCanvasXml", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
        if (bVar == null) {
            m2.e("CombineShareHelper", "generateAdCanvasXml, combineShareParams is null", null);
            SnsMethodCalculate.markEndTimeMs("generateAdCanvasXml", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer("<adCanvasInfo>");
        SnsMethodCalculate.markStartTimeMs("isInteractiveCanvas", "com.tencent.mm.plugin.sns.ad.share.CombineShareParams");
        SnsMethodCalculate.markEndTimeMs("isInteractiveCanvas", "com.tencent.mm.plugin.sns.ad.share.CombineShareParams");
        int i16 = bVar.f417231j;
        if (i16 == 1) {
            SnsMethodCalculate.markStartTimeMs("isInteractiveCanvas", "com.tencent.mm.plugin.sns.ad.share.CombineShareParams");
            SnsMethodCalculate.markEndTimeMs("isInteractiveCanvas", "com.tencent.mm.plugin.sns.ad.share.CombineShareParams");
            String str = String.format("<isInteractiveCanvas>%s</isInteractiveCanvas>", Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
            o.f(str, "format(...)");
            stringBuffer.append(str);
        }
        if (bVar.a() != null) {
            StringBuffer stringBuffer2 = new StringBuffer("<giveHBCardInfo><twistCardId>");
            stringBuffer2.append(bVar.a().f339401a);
            stringBuffer2.append("</twistCardId><giveCardId>");
            stringBuffer2.append(bVar.a().f339402b);
            stringBuffer2.append("</giveCardId><senderUserName>");
            stringBuffer2.append(bVar.a().f339403c);
            stringBuffer2.append("</senderUserName><senderNickName>");
            stringBuffer2.append(bVar.a().f339404d);
            stringBuffer2.append("</senderNickName><subCardType>");
            stringBuffer2.append(bVar.a().f339405e);
            stringBuffer2.append("</subCardType><shareTime>");
            stringBuffer2.append(bVar.a().f339406f);
            stringBuffer2.append("</shareTime></giveHBCardInfo>");
            stringBuffer.append(stringBuffer2.toString());
        }
        stringBuffer.append("</adCanvasInfo>");
        m2.j("CombineShareHelper", "generateAdCanvasXml, replacedXml is " + ((Object) stringBuffer), null);
        String string = stringBuffer.toString();
        o.f(string, "toString(...)");
        SnsMethodCalculate.markEndTimeMs("generateAdCanvasXml", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
        return string;
    }

    public final boolean e() {
        SnsMethodCalculate.markStartTimeMs("isSupportCombineShare", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
        try {
            boolean z16 = true;
            int iSa = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_ad_combine_share_landing_page, 1);
            m2.j("CombineShareHelper", "isSupportCombineShare is " + iSa, null);
            if (iSa != 1) {
                z16 = false;
            }
            SnsMethodCalculate.markEndTimeMs("isSupportCombineShare", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
            return z16;
        } catch (Throwable th6) {
            m2.e("CombineShareHelper", "isSupportCombineShare, exp is " + th6, null);
            SnsMethodCalculate.markEndTimeMs("isSupportCombineShare", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
            return false;
        }
    }
}
