package com.tencent.mm.pluginsdk.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import org.json.JSONObject;

@cv4.b
/* loaded from: classes4.dex */
public final class j0 extends bv4.w implements vz1.d3 {
    public String aa(String str) {
        String str2;
        String str3;
        String str4 = "convertTransmitXmlToAdParamsJson, pageId is ";
        String str5 = "convertTransmitXmlToAdParamsJson";
        SnsMethodCalculate.markStartTimeMs("convertTransmitXmlToAdParamsJson", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("CombineShareHelper", "convertTransmitXmlToAdParamsJson, xml is null", null);
            SnsMethodCalculate.markEndTimeMs("convertTransmitXmlToAdParamsJson", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
            return "";
        }
        if (!wt3.a.f417221a.e()) {
            com.tencent.mm.sdk.platformtools.m2.j("CombineShareHelper", "convertTransmitXmlToAdParamsJson, not support combine share", null);
            SnsMethodCalculate.markEndTimeMs("convertTransmitXmlToAdParamsJson", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
            return "";
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Map mapC = da.c(str, gl.m.COL_ADXML, null);
            try {
                if (mapC != null && !mapC.isEmpty()) {
                    String str6 = (String) mapC.get(".adxml.canvasShareInfo.canvasId");
                    if (str6 == null) {
                        str6 = "";
                    }
                    if (x8.K0(str6)) {
                        str6 = (String) mapC.get(".adxml.adCanvasInfo.pageID");
                        if (str6 == null) {
                            str6 = "";
                        }
                        com.tencent.mm.sdk.platformtools.m2.s("CombineShareHelper", "canvasShareInfo canvasId is null but pageId is not null", null);
                    }
                    String str7 = (String) mapC.get(".adxml.canvasShareInfo.uxInfo");
                    if (str7 == null) {
                        str7 = "";
                    }
                    String str8 = (String) mapC.get(".adxml.canvasShareInfo.canvasDynamicInfo");
                    if (str8 == null) {
                        str8 = "";
                    }
                    String str9 = (String) mapC.get(".adxml.originSnsId");
                    if (str9 == null) {
                        str9 = "";
                    }
                    String str10 = (String) mapC.get(".adxml.originUxInfo");
                    if (str10 == null) {
                        str10 = "";
                    }
                    int iD1 = x8.D1((String) mapC.get(".adxml.originAdType"), 0);
                    String str11 = (String) mapC.get(".adxml.originAid");
                    if (str11 == null) {
                        str11 = "";
                    }
                    str2 = "";
                    try {
                        String strI = (String) mapC.get(".adxml.originTraceId");
                        if (strI == null) {
                            strI = str2;
                        }
                        try {
                            str3 = (String) mapC.get(".adxml.originAdCanvasExt");
                            if (str3 == null) {
                                str3 = str2;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            str5 = "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper";
                            str4 = "convertTransmitXmlToAdParamsJson";
                        }
                        try {
                            int iD12 = x8.D1((String) mapC.get(".adxml.adCanvasInfo.isInteractiveCanvas"), 0);
                            qr3.d dVarB = qr3.d.b(mapC, ".adxml.adCanvasInfo");
                            if (x8.K0(str7) && !x8.K0(str10)) {
                                com.tencent.mm.sdk.platformtools.m2.s("CombineShareHelper", "uxInfo is null but originUxInfo is not null", null);
                                str7 = str10;
                            }
                            if (!x8.K0(str10) && (x8.K0(str11) || kotlin.jvm.internal.o.b("null", str11))) {
                                String strY = pw3.l0.y(str10);
                                com.tencent.mm.sdk.platformtools.m2.s("CombineShareHelper", "originAid is null but originUxInfo is not null", null);
                                str11 = strY;
                            }
                            if (!x8.K0(str10) && (x8.K0(strI) || kotlin.jvm.internal.o.b("null", strI))) {
                                strI = pw3.l0.I(str10);
                                com.tencent.mm.sdk.platformtools.m2.s("CombineShareHelper", "originTraceId is null but originUxInfo is not null", null);
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("CombineShareHelper", "convertTransmitXmlToAdParamsJson, pageId is " + str6 + ", uxInfo is " + str7 + ", snsId is " + str9 + ", originUxInfo is " + str10 + ", originAdType is " + iD1 + ", originAid is " + str11 + ", originTraceId is " + strI + ", originAdCanvasExt is " + str3 + ", isInteractiveCanvas is " + iD12 + ", canvasDynamicInfo is " + str8 + ", costTime is " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("type", "ad_canvas_page");
                            jSONObject.put("pageId", str6);
                            jSONObject.put("uxInfo", str7);
                            jSONObject.put("canvasDynamicInfo", str8);
                            jSONObject.put("originSnsId", str9);
                            jSONObject.put("originUxInfo", str10);
                            jSONObject.put("originAdType", iD1);
                            jSONObject.put("originAid", str11);
                            jSONObject.put("originTraceId", strI);
                            jSONObject.put("originAdCanvasExt", str3);
                            jSONObject.put("isInteractiveCanvas", iD12);
                            if (dVarB != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("twistCardId", dVarB.f339401a);
                                jSONObject2.put("giveCardId", dVarB.f339402b);
                                jSONObject2.put("senderUserName", dVarB.f339403c);
                                jSONObject2.put("senderNickName", dVarB.f339404d);
                                jSONObject2.put("subCardType", dVarB.f339405e);
                                jSONObject2.put("shareTime", dVarB.f339406f);
                                jSONObject.put("giveHBCardInfo", jSONObject2);
                                com.tencent.mm.sdk.platformtools.m2.j("CombineShareHelper", "convertTransmitXmlToAdParamsJson, twistCardId is " + dVarB.f339401a + ", giveCardId is " + dVarB.f339402b + ", senderUserName is " + dVarB.f339403c + ", senderNickName is " + dVarB.f339404d + ", subCardType is " + dVarB.f339405e + ", shareTime is " + dVarB.f339406f, null);
                            }
                            String string = jSONObject.toString();
                            kotlin.jvm.internal.o.f(string, "toString(...)");
                            SnsMethodCalculate.markEndTimeMs("convertTransmitXmlToAdParamsJson", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
                            return string;
                        } catch (Throwable th7) {
                            th = th7;
                            str4 = "convertTransmitXmlToAdParamsJson";
                            str5 = "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper";
                            com.tencent.mm.sdk.platformtools.m2.e("CombineShareHelper", "convertTransmitXmlToAdParamsJson, exp is " + th, null);
                            SnsMethodCalculate.markEndTimeMs(str4, str5);
                            return str2;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        str4 = "convertTransmitXmlToAdParamsJson";
                        str5 = "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper";
                    }
                }
                str2 = "";
                com.tencent.mm.sdk.platformtools.m2.e("CombineShareHelper", "convertTransmitXmlToAdParamsJson, values is null or empty", null);
                SnsMethodCalculate.markEndTimeMs("convertTransmitXmlToAdParamsJson", "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper");
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (Throwable th10) {
            th = th10;
            str4 = "convertTransmitXmlToAdParamsJson";
            str5 = "com.tencent.mm.plugin.sns.ad.share.CombineShareHelper";
            str2 = "";
        }
        return str2;
    }
}
