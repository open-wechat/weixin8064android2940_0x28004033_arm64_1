package mx3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.math.BigInteger;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import wq4.q84;

/* loaded from: classes4.dex */
public abstract class z0 {

    /* renamed from: a */
    public static Set f307681a;

    public static Intent A(Map map) {
        qw3.a aVar;
        SnsMethodCalculate.markStartTimeMs("parseAppMarketIntent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        Context context = a3.f181960a;
        SnsMethodCalculate.markStartTimeMs("newInstance", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        try {
            aVar = new qw3.a(context, map);
            SnsMethodCalculate.markEndTimeMs("newInstance", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
        } catch (Throwable unused) {
            m2.e("MICROMSG.AdAppMarketHelper", "create aAdAppMarketHelper failed!", null);
            SnsMethodCalculate.markEndTimeMs("newInstance", "com.tencent.mm.plugin.sns.device.appstore.AdAppMarketHelper");
            aVar = null;
        }
        if (aVar == null) {
            SnsMethodCalculate.markEndTimeMs("parseAppMarketIntent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return null;
        }
        Intent intentI = aVar.i();
        SnsMethodCalculate.markEndTimeMs("parseAppMarketIntent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        return intentI;
    }

    public static void B(nx3.d0 d0Var, Map map, String str, int i16, int i17, int i18) {
        String str2;
        int i19;
        SnsMethodCalculate.markStartTimeMs("parseBaseInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        int iD1 = x8.D1((String) map.get(str + ".type"), 0);
        d0Var.f315125e = iD1;
        d0Var.f315134q = iD1;
        String str3 = (String) map.get(str + ".id");
        if (str3 == null) {
            str3 = "";
        }
        d0Var.f315124d = str3;
        d0Var.f315126f = o(x8.A1((String) map.get(str + ".paddingTop")), i16, i17, i18);
        d0Var.f315127g = o(x8.A1((String) map.get(str + ".paddingBottom")), i16, i17, i18);
        d0Var.f315128h = o(x8.A1((String) map.get(str + ".paddingLeft")), i16, i17, i18);
        d0Var.f315129i = o(x8.A1((String) map.get(str + ".paddingRight")), i16, i17, i18);
        d0Var.f315133p = x8.D1((String) map.get(str + ".subType"), 0);
        String str4 = (String) map.get(str + ".cellBackgroundColor");
        if (str4 == null) {
            str4 = "";
        }
        d0Var.f315135r = str4;
        String str5 = str + ".if";
        if (map.containsKey(str5)) {
            d0Var.f315140w = "1".equals(map.get(str5));
        } else {
            d0Var.f315140w = true;
        }
        String str6 = str + ".noReport";
        if (map.containsKey(str6)) {
            d0Var.f315141x = "1".equals(map.get(str6));
        } else {
            d0Var.f315141x = false;
        }
        String str7 = (String) map.get(str + ".layoutWidth");
        if (str7 == null) {
            str7 = "";
        }
        String str8 = (String) map.get(str + ".layoutHeight");
        if (str8 == null) {
            str8 = "";
        }
        if (TextUtils.isEmpty(str7)) {
            str2 = "";
            d0Var.f315130m = 2.1474836E9f;
        } else {
            str2 = "";
            double dA1 = x8.A1(str7);
            if (dA1 < 0.0d) {
                d0Var.f315130m = (float) dA1;
            } else {
                d0Var.f315130m = o(dA1, i16, i17, i18);
            }
        }
        if (TextUtils.isEmpty(str8)) {
            d0Var.f315131n = 2.1474836E9f;
        } else {
            double dA12 = x8.A1(str8);
            if (dA12 < 0.0d) {
                d0Var.f315131n = (float) dA12;
            } else {
                d0Var.f315131n = o(dA12, i16, i17, i18);
            }
        }
        String str9 = (String) map.get(str + ".verticalAlignment");
        String str10 = (String) map.get(str + ".horizontalAlignment");
        if (TextUtils.isEmpty(str9)) {
            d0Var.f315138u = -1;
            i19 = 0;
        } else {
            i19 = 0;
            d0Var.f315138u = x8.D1(str9, 0);
        }
        if (TextUtils.isEmpty(str10)) {
            d0Var.f315139v = -1;
        } else {
            d0Var.f315139v = x8.D1(str10, i19);
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(".isTwistAnimView");
        d0Var.f315142y = x8.D1((String) map.get(sb6.toString()), 0) == 1;
        StringBuilder sb7 = new StringBuilder();
        sb7.append(str);
        sb7.append(".isDefaultTwistCard");
        d0Var.f315143z = x8.D1((String) map.get(sb7.toString()), 0) == 1;
        String str11 = (String) map.get(str + ".twistCardId");
        if (str11 == null) {
            str11 = str2;
        }
        d0Var.A = str11;
        StringBuilder sb8 = new StringBuilder();
        sb8.append(str);
        sb8.append(".isShakeAnimView");
        d0Var.B = x8.D1((String) map.get(sb8.toString()), 0) == 1;
        String str12 = (String) map.get(str + ".jumpExtInfo");
        d0Var.C = str12 == null ? str2 : str12;
        String str13 = str + ".fileSize";
        if (map.containsKey(str13)) {
            d0Var.D = x8.D1((String) map.get(str13), 0);
        }
        if (d0Var.f315125e == 148) {
            d0Var.f315131n = is4.a.b(a3.f181960a, 1);
        }
        SnsMethodCalculate.markEndTimeMs("parseBaseInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
    }

    public static nx3.x0 C(Map map, String str, int i16, int i17, int i18) {
        String str2;
        SnsMethodCalculate.markStartTimeMs("parseRadarChart", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        nx3.x0 x0Var = new nx3.x0();
        try {
            String str3 = str + ".radarChart";
            x0Var.F = (String) map.get(str3 + ".borderImg");
            x0Var.M = (String) map.get(str3 + ".maskImg");
            x0Var.H = (String) map.get(str3 + ".coverColor");
            x0Var.I = Color.parseColor((String) map.get(str3 + ".labelFont.$color"));
            x0Var.f315240J = (int) o(x8.A1((String) map.get(str3 + ".labelFont.$size")), i16, i17, i18);
            x0Var.K = Color.parseColor((String) map.get(str3 + ".scoreFont.$color"));
            x0Var.L = (int) o(x8.A1((String) map.get(str3 + ".scoreFont.$size")), i16, i17, i18);
            x0Var.G = o(x8.A1((String) map.get(str3 + ".borderImgWidth")), i16, i17, i18);
            String str4 = str3 + ".itemList.item";
            int i19 = 0;
            while (true) {
                if (i19 != 0) {
                    str2 = str4 + i19;
                } else {
                    str2 = str4;
                }
                nx3.w0 w0Var = new nx3.w0();
                w0Var.f315236a = (String) map.get(str2 + ".label");
                w0Var.f315237b = (String) map.get(str2 + ".score");
                w0Var.f315238c = (float) x8.A1((String) map.get(str2 + ".value"));
                if (TextUtils.isEmpty(w0Var.f315236a) && TextUtils.isEmpty(w0Var.f315237b)) {
                    break;
                }
                ((ArrayList) x0Var.N).add(w0Var);
                i19++;
            }
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("AdLandingPagesParseHelper", c4.c(e16), null);
        }
        SnsMethodCalculate.markEndTimeMs("parseRadarChart", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        return x0Var;
    }

    public static String a(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("ControlLandingPagesLinkedSnsInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        String str = null;
        if (snsInfo == null) {
            m2.e("AdLandingPagesParseHelper", "the snsinfo is null", null);
            SnsMethodCalculate.markEndTimeMs("ControlLandingPagesLinkedSnsInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return null;
        }
        if (!snsInfo.isAd()) {
            m2.e("AdLandingPagesParseHelper", "the snsinfo is not a ad", null);
            SnsMethodCalculate.markEndTimeMs("ControlLandingPagesLinkedSnsInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return null;
        }
        AdSnsInfo adSnsInfo = snsInfo.getAdSnsInfo();
        if (adSnsInfo == null) {
            m2.e("AdLandingPagesParseHelper", "the adSnsInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("ControlLandingPagesLinkedSnsInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return null;
        }
        ADXml adXml = snsInfo.getAdXml();
        if (adXml == null) {
            m2.e("AdLandingPagesParseHelper", "the adxml is null", null);
            SnsMethodCalculate.markEndTimeMs("ControlLandingPagesLinkedSnsInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return null;
        }
        ADInfo adInfo = snsInfo.getAdInfo();
        if (adInfo == null) {
            m2.e("AdLandingPagesParseHelper", "the adInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("ControlLandingPagesLinkedSnsInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return null;
        }
        if (!adXml.isLandingPagesAd()) {
            m2.e("AdLandingPagesParseHelper", "the snsinfo is not a landingpage", null);
            SnsMethodCalculate.markEndTimeMs("ControlLandingPagesLinkedSnsInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return null;
        }
        HashMap<String, String> map = adInfo.mappedCanvasCardExt;
        if (map == null || map.size() == 0) {
            m2.e("AdLandingPagesParseHelper", "the mappedCanvasCardExt is empty", null);
            SnsMethodCalculate.markEndTimeMs("ControlLandingPagesLinkedSnsInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return null;
        }
        String strReplace = adSnsInfo.field_adxml;
        HashMap<String, String> map2 = adInfo.mappedCanvasCardExt;
        SnsMethodCalculate.markStartTimeMs("ControlLandingPagesLinkedSnsInfoImpl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        if (strReplace == null || strReplace.length() == 0) {
            m2.e("AdLandingPagesParseHelper", "the adLandingPagesXml is empty", null);
            SnsMethodCalculate.markEndTimeMs("ControlLandingPagesLinkedSnsInfoImpl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        } else if (map2 == null || map2.size() == 0) {
            m2.e("AdLandingPagesParseHelper", "the mappedCanvasCardExt is empty", null);
            SnsMethodCalculate.markEndTimeMs("ControlLandingPagesLinkedSnsInfoImpl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        } else {
            LinkedList linkedList = new x0(strReplace, gl.m.COL_ADXML).f307661a;
            for (String str2 : map2.keySet()) {
                if (!x8.K0(str2)) {
                    String str3 = map2.get(str2);
                    if (!x8.K0(str3)) {
                        Iterator it = linkedList.iterator();
                        String str4 = null;
                        while (it.hasNext()) {
                            Iterator it5 = ((g0) it.next()).f307531c.iterator();
                            while (true) {
                                if (!it5.hasNext()) {
                                    break;
                                }
                                nx3.d0 d0Var = (nx3.d0) it5.next();
                                if (d0Var instanceof nx3.h) {
                                    nx3.h hVar = (nx3.h) d0Var;
                                    if (!x8.K0(hVar.f315150s1) && hVar.f315150s1.equals(str2)) {
                                        str4 = hVar.f315151t1;
                                        break;
                                    }
                                }
                            }
                            if (str4 != null) {
                                break;
                            }
                        }
                        if (!x8.K0(str4)) {
                            m2.j("AdLandingPagesParseHelper", "old card ext is " + str4 + " and new card ext is " + str3, null);
                            strReplace = strReplace.replace(str4, str3);
                            try {
                                strReplace = strReplace.replace(x8.p(str4), x8.p(str3));
                            } catch (Exception unused) {
                                m2.e("AdLandingPagesParseHelper", "the xml is error", null);
                            }
                        }
                    }
                }
            }
            SnsMethodCalculate.markEndTimeMs("ControlLandingPagesLinkedSnsInfoImpl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            str = strReplace;
        }
        SnsMethodCalculate.markEndTimeMs("ControlLandingPagesLinkedSnsInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        return str;
    }

    public static /* synthetic */ nx3.d0 b(Map map, int i16, int i17, int i18, int i19, String str) {
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        nx3.d0 d0VarG = g(map, i16, i17, i18, i19, str);
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        return d0VarG;
    }

    public static String c(String str, String... strArr) {
        SnsMethodCalculate.markStartTimeMs("appendParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        if (str == null) {
            str = "";
        }
        String strJoin = TextUtils.join("&", strArr);
        String str2 = str.contains("?") ? "&" : "?";
        if (!str.contains("#")) {
            String str3 = str + str2 + strJoin;
            SnsMethodCalculate.markEndTimeMs("appendParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return str3;
        }
        try {
            int iIndexOf = str.indexOf("#");
            String str4 = str.substring(0, iIndexOf) + str2 + strJoin + str.substring(iIndexOf + 1);
            SnsMethodCalculate.markEndTimeMs("appendParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return str4;
        } catch (Exception e16) {
            m2.e("AdLandingPagesParseHelper", "append url params failed, %s", e16.toString());
            SnsMethodCalculate.markEndTimeMs("appendParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return str;
        }
    }

    public static String d(String str, String... strArr) {
        SnsMethodCalculate.markStartTimeMs("appendUri", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        if (strArr == null) {
            SnsMethodCalculate.markEndTimeMs("appendUri", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return str;
        }
        URI uri = new URI(str);
        StringBuilder sb6 = new StringBuilder();
        for (String str2 : strArr) {
            sb6.append(str2);
            sb6.append("&");
        }
        if (sb6.length() <= 1) {
            SnsMethodCalculate.markEndTimeMs("appendUri", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return str;
        }
        StringBuilder sbDeleteCharAt = sb6.deleteCharAt(sb6.length() - 1);
        String query = uri.getQuery();
        String string = new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), query == null ? sbDeleteCharAt.toString() : query + "&" + sbDeleteCharAt.toString(), uri.getFragment()).toString();
        SnsMethodCalculate.markEndTimeMs("appendUri", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        return string;
    }

    public static void e(List list) {
        SnsMethodCalculate.markStartTimeMs("findAllComponents", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        if (list == null || list.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("findAllComponents", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a2 a2Var = (a2) it.next();
            if (s(a2Var.m().f315134q)) {
                arrayList.addAll(((com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a) a2Var).L());
            }
        }
        if (!arrayList.isEmpty()) {
            e(arrayList);
            list.addAll(arrayList);
        }
        SnsMethodCalculate.markEndTimeMs("findAllComponents", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
    }

    public static nx3.v f(Map map, String str, int i16, int i17, int i18, int i19) {
        String str2;
        SnsMethodCalculate.markStartTimeMs("getAdLandingPageCompentGroup", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        nx3.v vVar = new nx3.v();
        try {
            vVar.G = (Color.parseColor((String) map.get(str + ".bgColorTheme")) & 16777215) | (((int) (x8.F((String) map.get(str + ".bgColorAlpha"), 0.0d) * 255.0d)) << 24);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("AdLandingPagesParseHelper", "%s", c4.c(e16));
            vVar.G = Color.argb(51, 0, 0, 0);
        }
        String str3 = (str + ".componentGroupList") + ".componentItem";
        int i26 = 0;
        while (true) {
            if (i26 == 0) {
                str2 = str3;
            } else {
                str2 = str3 + i26;
            }
            nx3.d0 d0VarG = g(map, i16, i17, i18, i19, str2);
            if (d0VarG == null) {
                SnsMethodCalculate.markEndTimeMs("getAdLandingPageCompentGroup", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                return vVar;
            }
            if (d0VarG.f315140w) {
                vVar.F.add(d0VarG);
            }
            i26++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v78, types: [nx3.d0, nx3.e0] */
    /* JADX WARN: Type inference failed for: r14v12, types: [nx3.c0, nx3.d0] */
    /* JADX WARN: Type inference failed for: r15v10, types: [nx3.d0] */
    /* JADX WARN: Type inference failed for: r15v11, types: [nx3.d0] */
    /* JADX WARN: Type inference failed for: r15v13, types: [js3.a, nx3.d0] */
    /* JADX WARN: Type inference failed for: r15v6, types: [nx3.b0] */
    /* JADX WARN: Type inference failed for: r15v9, types: [nx3.r0] */
    /* JADX WARN: Type inference failed for: r22v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v12, types: [js3.f, nx3.d0] */
    public static nx3.d0 g(Map map, int i16, int i17, int i18, int i19, String str) {
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        String str2;
        String str3;
        js3.m mVar;
        String str4;
        String str5;
        js3.d dVar;
        String str6;
        int iD1;
        String str7;
        String str8;
        String str9;
        String str10;
        js3.m mVarI;
        String str11;
        String str12;
        String str13;
        nx3.v vVar;
        int i26;
        LinkedList linkedList;
        js3.m mVar2;
        SnsMethodCalculate.markStartTimeMs("getAdLandingPageComponetInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        int i27 = 0;
        int iD12 = x8.D1((String) map.get(str + ".type"), 0);
        SnsMethodCalculate.markStartTimeMs("isBackGroundVoiceComponentType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        if (iD12 == 147) {
            SnsMethodCalculate.markEndTimeMs("isBackGroundVoiceComponentType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            z16 = true;
        } else {
            SnsMethodCalculate.markEndTimeMs("isBackGroundVoiceComponentType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            z16 = false;
        }
        if (z16) {
            SnsMethodCalculate.markStartTimeMs("getAdLandingPageBackgroundVoiceCompInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            ?? aVar = new js3.a();
            B(aVar, map, str, i16, i17, i18);
            String str14 = (String) map.get(str + ".voiceUrl");
            if (str14 == null) {
                str14 = "";
            }
            aVar.F = str14;
            aVar.G = x8.O((String) map.get(str + ".autoPlayType"), 0);
            SnsMethodCalculate.markEndTimeMs("getAdLandingPageBackgroundVoiceCompInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            mVarI = aVar;
        } else if (s(iD12)) {
            SnsMethodCalculate.markStartTimeMs("isCompentGroupListType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            if (iD12 == 101) {
                SnsMethodCalculate.markEndTimeMs("isCompentGroupListType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                z17 = true;
            } else {
                SnsMethodCalculate.markEndTimeMs("isCompentGroupListType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                z17 = false;
            }
            if (z17) {
                SnsMethodCalculate.markStartTimeMs("getAdLandingPageCompentGroupList", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                nx3.r0 r0Var = new nx3.r0();
                ?? r152 = r0Var;
                String str15 = ".componentItem";
                B(r0Var, map, str, i16, i17, i18);
                r152.G = x8.D1((String) map.get(str + ".pageCtrType"), 0);
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str);
                sb6.append(".isFullScreen");
                r152.H = x8.D1((String) map.get(sb6.toString()), 0) == 1;
                StringBuilder sb7 = new StringBuilder();
                sb7.append(str);
                sb7.append(".autoCarousel");
                r152.I = x8.D1((String) map.get(sb7.toString()), 0) == 1;
                String str16 = str + ".componentGroupList.componentGroup";
                int i28 = 0;
                while (true) {
                    if (i28 == 0) {
                        str11 = str16;
                    } else {
                        str11 = str16 + i28;
                    }
                    nx3.v vVar2 = new nx3.v();
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(str11);
                    String str17 = str15;
                    sb8.append(str17);
                    String string = sb8.toString();
                    int i29 = i27;
                    while (true) {
                        if (i29 == 0) {
                            str12 = string;
                        } else {
                            str12 = string + i29;
                        }
                        int i36 = i29;
                        String str18 = string;
                        str13 = str17;
                        vVar = vVar2;
                        i26 = i28;
                        nx3.d0 d0VarG = g(map, i16, i17, i18, i19, str12);
                        linkedList = vVar.F;
                        if (d0VarG == null) {
                            break;
                        }
                        if (d0VarG.f315140w) {
                            linkedList.add(d0VarG);
                        }
                        i29 = i36 + 1;
                        vVar2 = vVar;
                        string = str18;
                        str17 = str13;
                        i28 = i26;
                    }
                    if (linkedList.size() == 0) {
                        break;
                    }
                    r152.F.add(vVar);
                    i28 = i26 + 1;
                    str15 = str13;
                    i27 = 0;
                }
                SnsMethodCalculate.markEndTimeMs("getAdLandingPageCompentGroupList", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                mVarI = r152;
            } else {
                SnsMethodCalculate.markStartTimeMs("isComponentLinearLayoutType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                if (iD12 == 103) {
                    SnsMethodCalculate.markEndTimeMs("isComponentLinearLayoutType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                    z18 = true;
                } else {
                    SnsMethodCalculate.markEndTimeMs("isComponentLinearLayoutType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                    z18 = false;
                }
                if (!z18) {
                    SnsMethodCalculate.markStartTimeMs("isComponentFrameLayoutType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                    if (iD12 == 104) {
                        SnsMethodCalculate.markEndTimeMs("isComponentFrameLayoutType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                        z19 = true;
                    } else {
                        SnsMethodCalculate.markEndTimeMs("isComponentFrameLayoutType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                        z19 = false;
                    }
                    if (z19) {
                        SnsMethodCalculate.markStartTimeMs("getAdLandingPageFrameLayoutComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                        List listH = h(map, str, i16, i17, i18, i19);
                        ?? c0Var = new nx3.c0();
                        c0Var.H = o(x8.D1((String) map.get(str + ".cornerRadius"), 0), i16, i17, i18);
                        c0Var.F = listH;
                        c0Var.G = nx3.y0.b(map, str, i16, i17, i18);
                        B(c0Var, map, str, i16, i17, i18);
                        SnsMethodCalculate.markEndTimeMs("getAdLandingPageFrameLayoutComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                        str5 = "getAdLandingPageComponetInfo";
                        str3 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper";
                        mVar2 = c0Var;
                    } else if (r(iD12)) {
                        SnsMethodCalculate.markStartTimeMs("getAdLandingPageFloatLayoutComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                        List listH2 = h(map, str, i16, i17, i18, i19);
                        nx3.b0 b0Var = new nx3.b0();
                        b0Var.G = o(x8.D1((String) map.get(str + ".cornerRadius"), 0), i16, i17, i18);
                        b0Var.H = x8.D1((String) map.get(str + ".autoShow"), 0);
                        b0Var.I = x8.D1((String) map.get(str + ".noAnimation"), 0);
                        b0Var.f315115J = x8.D1((String) map.get(str + ".forbiddenToClose"), 0);
                        b0Var.K = x8.D1((String) map.get(str + ".noBackground"), 0);
                        b0Var.F = listH2;
                        ?? r153 = b0Var;
                        B(b0Var, map, str, i16, i17, i18);
                        String str19 = str + ".layoutItems.componentItem";
                        int i37 = 0;
                        while (true) {
                            if (i37 == 0) {
                                str9 = str19;
                            } else {
                                str9 = str19 + i37;
                            }
                            nx3.d0 d0VarG2 = g(map, i16, i17, i18, i19, str9);
                            if (d0VarG2 == null) {
                                break;
                            }
                            if (d0VarG2.f315140w) {
                                ((ArrayList) r153.F).add(d0VarG2);
                            }
                            i37++;
                        }
                        SnsMethodCalculate.markEndTimeMs("getAdLandingPageFloatLayoutComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                        mVarI = r153;
                    } else {
                        if (q(iD12)) {
                            SnsMethodCalculate.markStartTimeMs("getAdLandingPageEggCompInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                            str2 = "getAdLandingPageComponetInfo";
                            js3.e eVar = null;
                            List listH3 = h(map, str, i16, i17, i18, i19);
                            ?? fVar = new js3.f();
                            fVar.F = listH3;
                            fVar.twistCardAnimInfo = uq3.v.a(map, str);
                            fVar.dropCardAnimInfo = uq3.o.a(map, str);
                            SnsMethodCalculate.markStartTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingEggCardContainerInfo$RandomEncoreInfo");
                            try {
                                str6 = str + ".randomEncoreInfo";
                                iD1 = x8.D1((String) map.get(str6 + ".encoreType"), 0);
                                str7 = (String) map.get(str6 + ".title");
                                if (str7 == null) {
                                    str7 = "";
                                }
                                str8 = (String) map.get(str6 + ".imageUrl");
                                if (str8 == null) {
                                    str8 = "";
                                }
                            } catch (Throwable th6) {
                                m2.e("MicroMsg.AdLandingPageComponentInfo", "RandomEncoreInfo parseFromXml, exp=" + th6.toString(), null);
                            }
                            if (iD1 <= 0 || TextUtils.isEmpty(str7)) {
                                SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingEggCardContainerInfo$RandomEncoreInfo");
                                dVar = null;
                            } else {
                                dVar = new js3.d();
                                dVar.f283939a = iD1;
                                dVar.f283940b = str7;
                                dVar.f283941c = str8;
                                dVar.f283942d = x8.D1((String) map.get(str6 + ".triggerGForceMin"), 0);
                                dVar.f283943e = x8.D1((String) map.get(str6 + ".triggerGForceMax"), 0);
                                SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingEggCardContainerInfo$RandomEncoreInfo");
                            }
                            fVar.G = dVar;
                            SnsMethodCalculate.markStartTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingEggCardContainerInfo$RandomPickCardTipInfo");
                            try {
                                String str20 = str + ".randomEncorePickInfo";
                                if (map.containsKey(str20)) {
                                    js3.e eVar2 = new js3.e();
                                    String str21 = (String) map.get(str20 + ".titleIconUrl");
                                    boolean z26 = x8.f182599a;
                                    if (str21 == null) {
                                        str21 = "";
                                    }
                                    eVar2.titleIconUrl = str21;
                                    String str22 = (String) map.get(str20 + ".titlePrefix");
                                    if (str22 == null) {
                                        str22 = "";
                                    }
                                    eVar2.f283947a = str22;
                                    String str23 = (String) map.get(str20 + ".titleSuffix");
                                    if (str23 == null) {
                                        str23 = "";
                                    }
                                    eVar2.f283948b = str23;
                                    String str24 = (String) map.get(str20 + ".buttonIconUrl");
                                    if (str24 == null) {
                                        str24 = "";
                                    }
                                    eVar2.buttonIconUrl = str24;
                                    String str25 = (String) map.get(str20 + ".buttonTitle");
                                    if (str25 == null) {
                                        str25 = "";
                                    }
                                    eVar2.f283949c = str25;
                                    String str26 = (String) map.get(str20 + ".buttonTitleColor");
                                    if (str26 == null) {
                                        str26 = "";
                                    }
                                    eVar2.f283950d = pw3.m0.e(str26, -1);
                                    String str27 = (String) map.get(str20 + ".buttonBgColor");
                                    if (str27 == null) {
                                        str27 = "";
                                    }
                                    eVar2.f283951e = pw3.m0.e(str27, Color.parseColor("#7FF25642"));
                                    eVar2.f283952f = o(x8.A1((String) map.get(str20 + ".buttonCornerRadius")), i16, i17, i18);
                                    eVar2.f283953g = (int) o(620.0d, i16, i17, i18);
                                    o(44.0d, i16, i17, i18);
                                    String str28 = (String) map.get(str20 + ".doneTitle");
                                    if (str28 == null) {
                                        str28 = "";
                                    }
                                    eVar2.f283954h = str28;
                                    String str29 = (String) map.get(str20 + ".doneButtonTitle");
                                    if (str29 == null) {
                                        str29 = "";
                                    }
                                    eVar2.f283955i = str29;
                                    SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingEggCardContainerInfo$RandomPickCardTipInfo");
                                    eVar = eVar2;
                                } else {
                                    SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingEggCardContainerInfo$RandomPickCardTipInfo");
                                }
                            } catch (Throwable th7) {
                                m2.e("MicroMsg.AdLandingPageComponentInfo", "RandomEncoreInfo parseFromXml, exp=" + th7.toString(), null);
                                SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.landingpage.component.info.AdLandingEggCardContainerInfo$RandomPickCardTipInfo");
                            }
                            fVar.randomPickCardTipInfo = eVar;
                            String str30 = (String) map.get(str + ".newCollectionBackImg");
                            boolean z27 = x8.f182599a;
                            if (str30 == null) {
                                str30 = "";
                            }
                            fVar.newCollectionBackImg = str30;
                            String str31 = (String) map.get(str + ".newCollectionCoverImg");
                            if (str31 == null) {
                                str31 = "";
                            }
                            fVar.newCollectionCoverImg = str31;
                            String str32 = (String) map.get(str + ".recollectedCoverImg");
                            if (str32 == null) {
                                str32 = "";
                            }
                            fVar.recollectedCoverImg = str32;
                            fVar.H = o(x8.D1((String) map.get(str + ".collectionCoverWidth"), 0), i16, i17, i18);
                            fVar.I = o(x8.D1((String) map.get(str + ".collectionCoverHeight"), 0), i16, i17, i18);
                            String str33 = (String) map.get(str + ".recollectedContinuePickCardTip");
                            if (str33 == null) {
                                str33 = "";
                            }
                            fVar.f283956J = str33;
                            String str34 = (String) map.get(str + ".recollectedShareTip");
                            if (str34 == null) {
                                str34 = "";
                            }
                            fVar.K = str34;
                            B(fVar, map, str, i16, i17, i18);
                            SnsMethodCalculate.markEndTimeMs("getAdLandingPageEggCompInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                            str3 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper";
                            mVar = fVar;
                        } else {
                            str2 = "getAdLandingPageComponetInfo";
                            js3.m mVar3 = null;
                            SnsMethodCalculate.markStartTimeMs("isFloatLinearBtnsType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                            boolean z28 = iD12 == 145;
                            SnsMethodCalculate.markEndTimeMs("isFloatLinearBtnsType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                            if (z28) {
                                SnsMethodCalculate.markStartTimeMs("getAdLandingPageFloatLinearBtnsCompInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                                mVar3 = new js3.m();
                                str3 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper";
                                B(mVar3, map, str, i16, i17, i18);
                                mVar3.F = nx3.y0.b(map, str, i16, i17, i18);
                                String str35 = (String) map.get(str + ".textColor");
                                if (str35 == null) {
                                    str35 = "";
                                }
                                mVar3.G = str35;
                                mVar3.H = new ArrayList();
                                String str36 = str + ".layoutItems.componentItem";
                                int i38 = 0;
                                while (true) {
                                    if (i38 == 0) {
                                        str4 = str36;
                                    } else {
                                        str4 = str36 + i38;
                                    }
                                    if (!map.containsKey(str4)) {
                                        break;
                                    }
                                    SnsMethodCalculate.markStartTimeMs("getAdLandingPageFloatBtnsItemCompInfo", str3);
                                    js3.k kVar = new js3.k();
                                    String str37 = str4;
                                    B(kVar, map, str4, i16, i17, i18);
                                    kVar.F = g(map, i16, i17, i18, i19, str37 + ".componentItem");
                                    String str38 = (String) map.get(str37 + ".imageUrl");
                                    if (str38 == null) {
                                        str38 = "";
                                    }
                                    kVar.G = str38;
                                    String str39 = (String) map.get(str37 + ".wording");
                                    if (str39 == null) {
                                        str39 = "";
                                    }
                                    kVar.H = str39;
                                    SnsMethodCalculate.markEndTimeMs("getAdLandingPageFloatBtnsItemCompInfo", str3);
                                    ((ArrayList) mVar3.H).add(kVar);
                                    i38++;
                                }
                                SnsMethodCalculate.markEndTimeMs("getAdLandingPageFloatLinearBtnsCompInfo", str3);
                            } else {
                                str3 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper";
                                m2.e("AdLandingPagesParseHelper", "the type" + iD12 + " is not client known type", null);
                            }
                            mVar = mVar3;
                        }
                        str5 = str2;
                        mVar2 = mVar;
                    }
                    SnsMethodCalculate.markEndTimeMs(str5, str3);
                    return mVar2;
                }
                SnsMethodCalculate.markStartTimeMs("getAdLandingPageLinearLayoutComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                ?? e0Var = new nx3.e0();
                e0Var.G = x8.D1((String) map.get(str + ".subType"), 0);
                e0Var.H = nx3.y0.b(map, str, i16, i17, i18);
                B(e0Var, map, str, i16, i17, i18);
                String str40 = str + ".layoutItems.componentItem";
                int i39 = 0;
                while (true) {
                    if (i39 == 0) {
                        str10 = str40;
                    } else {
                        str10 = str40 + i39;
                    }
                    nx3.d0 d0VarG3 = g(map, i16, i17, i18, i19, str10);
                    if (d0VarG3 == null) {
                        break;
                    }
                    if (d0VarG3.f315140w) {
                        e0Var.F.add(d0VarG3);
                    }
                    i39++;
                }
                SnsMethodCalculate.markEndTimeMs("getAdLandingPageLinearLayoutComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                mVarI = e0Var;
            }
        } else {
            try {
                mVarI = i(map, str, i16, i17, i18, i19);
            } catch (Exception unused) {
                mVarI = i(map, str, i16, i17, i18, 0);
            }
        }
        str5 = "getAdLandingPageComponetInfo";
        str3 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper";
        mVar2 = mVarI;
        SnsMethodCalculate.markEndTimeMs(str5, str3);
        return mVar2;
    }

    public static List h(Map map, String str, int i16, int i17, int i18, int i19) {
        String str2;
        SnsMethodCalculate.markStartTimeMs("getAdLandingPageLayoutItems", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        ArrayList arrayList = new ArrayList();
        String str3 = str + ".layoutItems.componentItem";
        int i26 = 0;
        while (true) {
            if (i26 == 0) {
                str2 = str3;
            } else {
                str2 = str3 + i26;
            }
            nx3.d0 d0VarG = g(map, i16, i17, i18, i19, str2);
            if (d0VarG == null) {
                SnsMethodCalculate.markEndTimeMs("getAdLandingPageLayoutItems", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
                return arrayList;
            }
            if (d0VarG.f315140w) {
                arrayList.add(d0VarG);
            } else {
                m2.j("AdLandingPagesParseHelper", "comp " + d0VarG.toString() + " ifCondition is false", null);
            }
            i26++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:572:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x072b  */
    /* JADX WARN: Removed duplicated region for block: B:585:0x07d6  */
    /* JADX WARN: Removed duplicated region for block: B:591:0x0823 A[Catch: Exception -> 0x0850, TryCatch #0 {Exception -> 0x0850, blocks: (B:589:0x07ef, B:591:0x0823, B:593:0x082b), top: B:884:0x07ef }] */
    /* JADX WARN: Removed duplicated region for block: B:599:0x089a A[Catch: Exception -> 0x08c7, TryCatch #10 {Exception -> 0x08c7, blocks: (B:597:0x0866, B:599:0x089a, B:601:0x08a2), top: B:904:0x0866 }] */
    /* JADX WARN: Removed duplicated region for block: B:607:0x0903  */
    /* JADX WARN: Removed duplicated region for block: B:846:0x200c  */
    /* JADX WARN: Removed duplicated region for block: B:847:0x200e  */
    /* JADX WARN: Removed duplicated region for block: B:850:0x202f  */
    /* JADX WARN: Removed duplicated region for block: B:851:0x2031  */
    /* JADX WARN: Removed duplicated region for block: B:854:0x204b  */
    /* JADX WARN: Removed duplicated region for block: B:855:0x206e  */
    /* JADX WARN: Removed duplicated region for block: B:858:0x2086  */
    /* JADX WARN: Removed duplicated region for block: B:861:0x20b4  */
    /* JADX WARN: Removed duplicated region for block: B:876:0x2230  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static nx3.d0 i(java.util.Map r42, java.lang.String r43, int r44, int r45, int r46, int r47) {
        /*
            Method dump skipped, instructions count: 8842
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mx3.z0.i(java.util.Map, java.lang.String, int, int, int, int):nx3.d0");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean j() {
        /*
            java.lang.String r0 = "AdLandingPagesParseHelper"
            java.lang.String r1 = "getEnableCanvasValidCache, flag="
            java.lang.String r2 = "getEnableCanvasValidCache"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            r4 = 1
            r5 = 0
            r6 = 0
            java.lang.Class<iw1.e0> r7 = iw1.e0.class
            bv4.m r7 = bv4.n0.c(r7)     // Catch: java.lang.Throwable -> L30
            iw1.e0 r7 = (iw1.e0) r7     // Catch: java.lang.Throwable -> L30
            iw1.d0 r8 = iw1.d0.clicfg_sns_ad_enable_ad_canvas_valid_cache_android     // Catch: java.lang.Throwable -> L30
            oy1.e r7 = (oy1.e) r7     // Catch: java.lang.Throwable -> L30
            int r7 = r7.sa(r8, r4)     // Catch: java.lang.Throwable -> L30
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e
            r8.<init>(r1)     // Catch: java.lang.Throwable -> L2e
            r8.append(r7)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r1 = r8.toString()     // Catch: java.lang.Throwable -> L2e
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r5)     // Catch: java.lang.Throwable -> L2e
            goto L47
        L2e:
            r1 = move-exception
            goto L32
        L30:
            r1 = move-exception
            r7 = r6
        L32:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "getEnableCanvasValidCache, exp="
            r8.<init>(r9)
            java.lang.String r1 = r1.getMessage()
            r8.append(r1)
            java.lang.String r1 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r5)
        L47:
            if (r7 <= 0) goto L4a
            goto L4b
        L4a:
            r4 = r6
        L4b:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: mx3.z0.j():boolean");
    }

    public static nx3.q0 k(Map map, String str, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("getFloatBarCompInfoFromMediaVideo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        nx3.q0 q0Var = new nx3.q0();
        B(q0Var, map, str, i16, i17, i18);
        String str2 = (String) map.get(str + ".desc");
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        q0Var.F = str2;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(".isFullClickable");
        q0Var.H = x8.D1((String) map.get(sb6.toString()), 0) == 1;
        try {
            String str4 = str + ".descColorAlpha";
            String str5 = (String) map.get(str + ".descColor");
            if (str5 != null) {
                str3 = str5;
            }
            q0Var.G = str3;
            if (map.containsKey(str4) && q0Var.G.length() > 0) {
                q0Var.G = String.format("#%02x%s", Integer.valueOf((int) (x8.A1((String) map.get(str4)) * 255.0d)), q0Var.G.substring(1));
            }
        } catch (Exception e16) {
            m2.e("AdLandingPagesParseHelper", "AdLandingPageComponetFloatBarInfo parse descColor exp=" + e16.toString(), null);
        }
        nx3.d0 d0VarI = i(map, str + ".componentItem", i16, i17, i18, i19);
        q0Var.I = d0VarI;
        if (d0VarI instanceof nx3.c) {
            ((nx3.c) d0VarI).P1 = true;
        }
        SnsMethodCalculate.markEndTimeMs("getFloatBarCompInfoFromMediaVideo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        return q0Var;
    }

    public static js3.l l(Map map, String str, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("getFloatJumpCompInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        js3.l lVar = new js3.l();
        String str2 = (String) map.get(str + ".title");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        lVar.F = str2;
        lVar.G = x8.D1((String) map.get(str + ".autoJump"), 0);
        lVar.H = x8.D1((String) map.get(str + ".swipeJumpOffset"), 0);
        nx3.d0 d0VarI = i(map, str + ".componentItem", i16, i17, i18, i19);
        if (d0VarI instanceof nx3.u) {
            lVar.I = (nx3.u) d0VarI;
        }
        SnsMethodCalculate.markEndTimeMs("getFloatJumpCompInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        return lVar;
    }

    public static nx3.f m(Map map, String str, int i16, int i17, int i18, int i19) {
        SnsMethodCalculate.markStartTimeMs("getFloatWebViewCompInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        nx3.f fVar = new nx3.f();
        String str2 = (String) map.get(str + ".webViewUrl");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        fVar.F = str2;
        x8.C1((String) map.get(str + ".webViewHeight"));
        x8.C1((String) map.get(str + ".webViewWidth"));
        x8.C1((String) map.get(str + ".hideWebViewProgress"));
        SnsMethodCalculate.markEndTimeMs("getFloatWebViewCompInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        return fVar;
    }

    public static float n(double d16, int i16) {
        SnsMethodCalculate.markStartTimeMs("getPointsSizeFromXmlData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        float fO = o(d16, 1, i16, 1);
        SnsMethodCalculate.markEndTimeMs("getPointsSizeFromXmlData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        return fO;
    }

    public static float o(double d16, int i16, int i17, int i18) {
        SnsMethodCalculate.markStartTimeMs("getPointsSizeFromXmlData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        if (i16 == 0) {
            float f16 = (float) d16;
            SnsMethodCalculate.markEndTimeMs("getPointsSizeFromXmlData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return f16;
        }
        if (i17 == 0) {
            float f17 = (float) d16;
            SnsMethodCalculate.markEndTimeMs("getPointsSizeFromXmlData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return f17;
        }
        int[] iArrC = ka.c(a3.f181960a);
        SnsMethodCalculate.markStartTimeMs("safeParseIntPxFromFloat", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        int iMin = (int) (((((float) d16) * i18) * Math.min(iArrC[0], iArrC[1])) / i17);
        if (r6 - iMin > 0.001d) {
            iMin++;
        }
        SnsMethodCalculate.markEndTimeMs("safeParseIntPxFromFloat", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.LandingPageUtil");
        float f18 = iMin;
        SnsMethodCalculate.markEndTimeMs("getPointsSizeFromXmlData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        return f18;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:0x007b A[Catch: all -> 0x00d7, XmlPullParserException -> 0x00d9, IOException -> 0x00db, TryCatch #3 {all -> 0x00d7, blocks: (B:115:0x002d, B:120:0x0047, B:135:0x007b, B:137:0x0087, B:147:0x00a3, B:124:0x0058, B:127:0x0063, B:130:0x006d, B:149:0x00bb, B:171:0x00e6, B:178:0x00fd), top: B:197:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.HashSet, java.util.Set] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.InputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void p() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mx3.z0.p():void");
    }

    public static boolean q(int i16) {
        SnsMethodCalculate.markStartTimeMs("isComponentEggCardContainerType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        boolean z16 = i16 == 139;
        SnsMethodCalculate.markEndTimeMs("isComponentEggCardContainerType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        return z16;
    }

    public static boolean r(int i16) {
        SnsMethodCalculate.markStartTimeMs("isComponentFloatLayoutType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        if (i16 == 105) {
            SnsMethodCalculate.markEndTimeMs("isComponentFloatLayoutType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("isComponentFloatLayoutType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        return false;
    }

    public static boolean s(int i16) {
        SnsMethodCalculate.markStartTimeMs("isContainerCompentInfoType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        if (i16 == 101 || i16 == 103 || i16 == 104 || i16 == 105 || i16 == 139 || i16 == 145) {
            SnsMethodCalculate.markEndTimeMs("isContainerCompentInfoType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("isContainerCompentInfoType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        return false;
    }

    public static boolean t(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("isGameShareCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        String str3 = (String) da.c(str, "adCanvasInfo", null).get(".adCanvasInfo.bizId");
        boolean z16 = x8.f182599a;
        if (str3 == null) {
            str3 = "";
        }
        boolean z17 = x8.D1(str3, 0) == 1;
        SnsMethodCalculate.markEndTimeMs("isGameShareCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        return z17;
    }

    public static boolean u(String str) {
        SnsMethodCalculate.markStartTimeMs("isValidCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        boolean zV = v(str, "adCanvasInfo");
        SnsMethodCalculate.markEndTimeMs("isValidCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        return zV;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0358  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean v(java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 962
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mx3.z0.v(java.lang.String, java.lang.String):boolean");
    }

    public static boolean w(ADXml aDXml, String str) {
        SnsMethodCalculate.markStartTimeMs("isValidLeftCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        if (aDXml == null) {
            SnsMethodCalculate.markEndTimeMs("isValidLeftCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return false;
        }
        String str2 = aDXml.xml;
        if (x8.N0(str2, str)) {
            SnsMethodCalculate.markEndTimeMs("isValidLeftCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return false;
        }
        if (!str2.contains("<adCanvasInfoLeft>")) {
            SnsMethodCalculate.markEndTimeMs("isValidLeftCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return false;
        }
        boolean zU = u(str);
        SnsMethodCalculate.markEndTimeMs("isValidLeftCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        return zU;
    }

    public static boolean x(ADXml aDXml, String str) {
        SnsMethodCalculate.markStartTimeMs("isValidRightCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        if (aDXml == null) {
            SnsMethodCalculate.markEndTimeMs("isValidRightCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return false;
        }
        String str2 = aDXml.xml;
        if (x8.N0(str2, str)) {
            SnsMethodCalculate.markEndTimeMs("isValidRightCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return false;
        }
        if (!str2.contains("<adCanvasInfoRight>")) {
            SnsMethodCalculate.markEndTimeMs("isValidRightCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return false;
        }
        boolean zU = u(str);
        SnsMethodCalculate.markEndTimeMs("isValidRightCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        return zU;
    }

    public static boolean y(String str, String str2, Context context, boolean z16, int i16) {
        SnsMethodCalculate.markStartTimeMs("jumpToShareWebUrl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        Map mapC = da.c(str, gl.m.COL_ADXML, null);
        String strB = (String) mapC.get(".adxml.adCanvasInfo.shareWebUrl");
        String str3 = (String) mapC.get(".adxml.originUxInfo");
        if (TextUtils.isEmpty(strB)) {
            SnsMethodCalculate.markEndTimeMs("jumpToShareWebUrl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            return false;
        }
        if (z16) {
            try {
                strB = d(strB, "exp=_" + i16);
            } catch (URISyntaxException unused) {
            }
            m2.j("AdLandingPagesParseHelper", "canvas jump url " + strB, null);
        }
        if (!x8.K0(str3)) {
            strB = pw3.x0.b(strB, str3);
        }
        m2.j("AdLandingPagesParseHelper", "adshare canvas jump url with uxinfo " + strB, null);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", strB);
        intent.putExtra("showShare", true);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        SnsMethodCalculate.markEndTimeMs("jumpToShareWebUrl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        return true;
    }

    public static boolean z(TimeLineObject timeLineObject, Activity activity, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("openCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        String str = timeLineObject.canvasInfo;
        long jLongValue = new BigInteger(timeLineObject.Id).longValue();
        LinkedList linkedList = timeLineObject.ContentObj.f408750h;
        SnsMethodCalculate.markStartTimeMs("openCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        boolean z17 = false;
        if (TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("openCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        } else if (TextUtils.isEmpty(str) || !u(str)) {
            m2.j("AdLandingPagesParseHelper", "invalid canvas xml %s", str);
            SnsMethodCalculate.markEndTimeMs("openCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        } else {
            t(str, gl.m.COL_ADXML);
            SnsInfo snsInfoE1 = l4.ic().e1(jLongValue);
            Intent intent = new Intent();
            if (snsInfoE1 != null) {
                intent.putExtra("sns_landing_pages_share_sns_id", snsInfoE1.getSnsId());
                intent.putExtra("sns_landing_pages_rawSnsId", snsInfoE1.getTimeLine().Id);
                intent.putExtra("sns_landing_pages_ux_info", snsInfoE1.getUxinfo());
                intent.putExtra("sns_landing_pages_aid", snsInfoE1.getAid());
                intent.putExtra("sns_landing_pages_traceid", snsInfoE1.getTraceid());
                intent.putExtra("sns_landing_pages_rec_src", snsInfoE1.getAdRecSrc());
            }
            if (linkedList != null && linkedList.size() > 0) {
                intent.putExtra("sns_landing_pages_share_thumb_url", ((q84) linkedList.get(0)).f408104i);
            }
            intent.putExtra("sns_landing_pages_expid", "");
            intent.putExtra("sns_landig_pages_from_source", i16);
            fs3.g.b(activity, intent, str);
            intent.putExtra("sns_landing_pages_xml", str);
            intent.putExtra("sns_landing_pages_xml_prefix", gl.m.COL_ADXML);
            intent.putExtra("sns_landing_pages_need_enter_and_exit_animation", z16);
            intent.putExtra("sns_landing_page_start_time", System.currentTimeMillis());
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPagesParseHelper", "openCanvas", "(Ljava/lang/String;JLjava/util/List;Landroid/app/Activity;IZ)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activity, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPagesParseHelper", "openCanvas", "(Ljava/lang/String;JLjava/util/List;Landroid/app/Activity;IZ)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            SnsMethodCalculate.markEndTimeMs("openCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
            z17 = true;
        }
        SnsMethodCalculate.markEndTimeMs("openCanvas", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPagesParseHelper");
        return z17;
    }
}
