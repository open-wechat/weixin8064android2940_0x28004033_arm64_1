package qs3;

import android.text.TextUtils;
import android.util.Base64;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.s06;
import wq4.t06;

/* loaded from: classes4.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public static final t f339587a = new t();

    public final String a(l pageParam, u shareParam) {
        SnsMethodCalculate.markStartTimeMs("createShareXml", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareHelper");
        kotlin.jvm.internal.o.g(pageParam, "pageParam");
        kotlin.jvm.internal.o.g(shareParam, "shareParam");
        SnsMethodCalculate.markStartTimeMs("getShareTitle", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareParam");
        String str = shareParam.f339589b;
        SnsMethodCalculate.markEndTimeMs("getShareTitle", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareParam");
        SnsMethodCalculate.markStartTimeMs("getShareDesc", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareParam");
        String str2 = shareParam.f339590c;
        SnsMethodCalculate.markEndTimeMs("getShareDesc", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareParam");
        SnsMethodCalculate.markStartTimeMs("getShareWebUrl", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareParam");
        String str3 = shareParam.f339591d;
        SnsMethodCalculate.markEndTimeMs("getShareWebUrl", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareParam");
        SnsMethodCalculate.markStartTimeMs("getShareThumbUrl", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareParam");
        String str4 = shareParam.f339588a;
        SnsMethodCalculate.markEndTimeMs("getShareThumbUrl", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareParam");
        SnsMethodCalculate.markStartTimeMs("createCanvasXml", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareHelper");
        String str5 = "<adCanvasInfo><shareTitle>" + str + "</shareTitle><shareDesc>" + str2 + "</shareDesc><shareWebUrl>" + TextUtils.htmlEncode(str3) + "</shareWebUrl><shareThumbUrl>" + TextUtils.htmlEncode(str4) + "</shareThumbUrl><PageList><Page><componentItemList><componentItem><type>2147483647</type></componentItem></componentItemList></Page></PageList></adCanvasInfo>";
        SnsMethodCalculate.markEndTimeMs("createCanvasXml", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareHelper");
        StringBuilder sb6 = new StringBuilder("<canvasShareInfo><uxInfo>");
        sb6.append(fs3.h.a(pageParam));
        sb6.append("</uxInfo><canvasId>");
        String strI = pageParam.i();
        if (strI == null) {
            strI = "";
        }
        sb6.append(strI);
        sb6.append("</canvasId><canvasDynamicInfo>");
        sb6.append(TextUtils.htmlEncode(pageParam.D()));
        sb6.append("</canvasDynamicInfo></canvasShareInfo>");
        String string = sb6.toString();
        StringBuilder sb7 = new StringBuilder("<originAdType>");
        sb7.append(pageParam.C());
        sb7.append("</originAdType><originAid>");
        sb7.append(pageParam.c());
        sb7.append("</originAid><originTraceId>");
        sb7.append(pageParam.m());
        sb7.append("</originTraceId> <originSnsId>");
        sb7.append(pageParam.j());
        sb7.append("</originSnsId>\n<originUxInfo>");
        sb7.append(fs3.h.a(pageParam));
        sb7.append("</originUxInfo><originAdCanvasExt>");
        SnsMethodCalculate.markStartTimeMs("getAdCanvasExtXml", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        String str6 = pageParam.G;
        SnsMethodCalculate.markEndTimeMs("getAdCanvasExtXml", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageParameter");
        sb7.append(str6);
        sb7.append("</originAdCanvasExt>");
        String str7 = "<adxml>" + string + sb7.toString() + str5 + "</adxml>";
        SnsMethodCalculate.markEndTimeMs("createShareXml", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareHelper");
        return str7;
    }

    public final String b(l pageParam) {
        String str = "";
        SnsMethodCalculate.markStartTimeMs("statExtStr", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareHelper");
        kotlin.jvm.internal.o.g(pageParam, "pageParam");
        try {
            t06 t06Var = new t06();
            t06Var.f410368f = fs3.h.a(pageParam);
            String strJ = pageParam.j();
            if (strJ == null) {
                strJ = "";
            }
            t06Var.f410367e = strJ;
            t06Var.f410366d = pageParam.C();
            s06 s06Var = new s06();
            s06Var.f409490d = t06Var;
            String strEncodeToString = Base64.encodeToString(s06Var.toByteArray(), 2);
            kotlin.jvm.internal.o.d(strEncodeToString);
            str = strEncodeToString;
        } catch (Exception unused) {
        }
        SnsMethodCalculate.markEndTimeMs("statExtStr", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasShareHelper");
        return str;
    }
}
