package com.tencent.mm.plugin.sns.storage;

import android.graphics.Rect;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.pa;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tavkit.component.TAVPlayer;
import java.util.Map;

/* loaded from: classes4.dex */
public class n {

    /* renamed from: a */
    public int f156327a;

    @mx3.k1
    public uq3.k adDragInfo;

    /* renamed from: b */
    public String f156328b;

    /* renamed from: c */
    public String f156329c;

    /* renamed from: d */
    public int f156330d = 30;

    /* renamed from: e */
    public int f156331e;

    @mx3.k1(resType = 2)
    public String endCoverUrl;

    @mx3.k1
    public pa endCoverViewInfo;

    /* renamed from: f */
    public int f156332f;

    @mx3.k1(resType = 2)
    public String frontCoverUrl;

    /* renamed from: g */
    public uq3.k0 f156333g;

    @mx3.k1(resType = 5)
    public AdClickActionInfo gestureClickActionInfo;

    /* renamed from: h */
    public float f156334h;

    /* renamed from: i */
    public int f156335i;

    /* renamed from: j */
    public int f156336j;

    /* renamed from: k */
    public x f156337k;

    /* renamed from: l */
    public u f156338l;

    public void a(Map map, String str) {
        Rect rect;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$AdFullCardInfo");
        this.f156327a = x8.D1((String) map.get(str + ".displayType"), 0);
        String str2 = (String) map.get(str + ".title");
        if (str2 == null) {
            str2 = "";
        }
        this.f156328b = str2;
        String str3 = (String) map.get(str + ".description");
        if (str3 == null) {
            str3 = "";
        }
        this.f156329c = str3;
        this.f156330d = x8.O((String) map.get(str + ".markMaxAlpha"), 30);
        this.f156331e = x8.D1((String) map.get(str + ".titlePosition"), 0);
        String str4 = (String) map.get(str + ".maskImg");
        if (str4 == null) {
            str4 = "";
        }
        this.frontCoverUrl = str4;
        this.f156335i = x8.D1((String) map.get(str + ".maskImgDisappearTime"), 0);
        String str5 = (String) map.get(str + ".coverImg");
        if (str5 == null) {
            str5 = "";
        }
        this.endCoverUrl = str5;
        this.f156336j = x8.D1((String) map.get(str + ".coverImgAppearTime"), 0);
        String str6 = (String) map.get(str + ".adGestureInfo.points");
        this.f156334h = x8.B1((String) map.get(str + ".blankViewHeightPercent"));
        this.f156332f = x8.D1((String) map.get(str + ".adGestureInfo.breakFrameFlag"), 0);
        if (!x8.K0(str6)) {
            String str7 = str + ".adGestureInfo";
            SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdGestureInfo");
            uq3.k0 k0Var = new uq3.k0();
            if (str7 != null) {
                k0Var.f374965a = x8.D1((String) map.get(str7.concat(".startTime")), 0);
                k0Var.f374966b = x8.D1((String) map.get(str7.concat(".endTime")), 0);
                k0Var.f374967c = x8.B1((String) map.get(str7.concat(".distance")));
                String str8 = (String) map.get(str7.concat(".color"));
                if (str8 == null) {
                    str8 = "";
                }
                k0Var.f374968d = pw3.m0.e(str8, -1);
                String str9 = (String) map.get(str7.concat(".points"));
                if (str9 == null) {
                    str9 = "";
                }
                k0Var.f374969e = str9;
                k0Var.f374971g = x8.D1((String) map.get(str7.concat(".isSimpleGesture")), 0) == 1;
                k0Var.f374970f = x8.B1((String) map.get(str7.concat(".validDistance")));
                k0Var.f374972h = x8.B1((String) map.get(str7.concat(".radius")));
                k0Var.f374973i = x8.D1((String) map.get(str7.concat(".pointsBasicWidth")), 1280);
                k0Var.f374974j = x8.D1((String) map.get(str7.concat(".pointsBasicHeight")), TAVPlayer.VIDEO_PLAYER_HEIGHT);
            }
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdGestureInfo");
            this.f156333g = k0Var;
        }
        String str10 = str + ".endCoverInfo";
        if (map.containsKey(str10)) {
            pa paVar = new pa();
            this.endCoverViewInfo = paVar;
            String str11 = (String) map.get(str10 + ".title");
            if (str11 == null) {
                str11 = "";
            }
            paVar.f160186a = str11;
            pa paVar2 = this.endCoverViewInfo;
            String str12 = (String) map.get(str10 + ".description");
            if (str12 == null) {
                str12 = "";
            }
            paVar2.f160187b = str12;
            pa paVar3 = this.endCoverViewInfo;
            String str13 = (String) map.get(str10 + ".actionTitle");
            if (str13 == null) {
                str13 = "";
            }
            paVar3.f160188c = str13;
            pa paVar4 = this.endCoverViewInfo;
            String str14 = (String) map.get(str10 + ".ambientImageUrl");
            if (str14 == null) {
                str14 = "";
            }
            paVar4.coverImgUrl = str14;
            pa paVar5 = this.endCoverViewInfo;
            String str15 = (String) map.get(str10 + ".titleImageUrl");
            if (str15 == null) {
                str15 = "";
            }
            paVar5.titleImgUrl = str15;
            this.endCoverViewInfo.f160189d = x8.D1((String) map.get(str10 + ".endCoverEndTime"), 0);
        }
        this.f156337k = x.a(map, str + ".adLongPressGestureInfo");
        String str16 = str + ".dragImageGestureInfo";
        u uVar = null;
        if (map.containsKey(str16)) {
            SnsMethodCalculate.markStartTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
            uq3.k kVar = new uq3.k();
            String str17 = (String) map.get(str16 + ".imageUrl");
            if (str17 == null) {
                str17 = "";
            }
            kVar.dragImagUrl = str17;
            if (TextUtils.isEmpty(str17)) {
                SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
            } else {
                kVar.f374957a = x8.D1((String) map.get(str16 + ".dragStartTime"), 0);
                int iD1 = x8.D1((String) map.get(str16 + ".dragEndTime"), 0);
                kVar.f374958b = iD1;
                int i16 = kVar.f374957a;
                if (i16 < 0 || iD1 < 0 || i16 > iD1) {
                    SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
                } else {
                    String str18 = (String) map.get(str16 + ".srcDisplayRect");
                    if (str18 == null) {
                        str18 = "";
                    }
                    kVar.f374959c = uq3.k.d(str18);
                    String str19 = (String) map.get(str16 + ".destDisplayRect");
                    if (str19 == null) {
                        str19 = "";
                    }
                    kVar.f374960d = uq3.k.d(str19);
                    String str20 = (String) map.get(str16 + ".srcHitRect");
                    if (str20 == null) {
                        str20 = "";
                    }
                    kVar.f374961e = uq3.k.d(str20);
                    String str21 = (String) map.get(str16 + ".destHitRect");
                    if (str21 == null) {
                        str21 = "";
                    }
                    Rect rectD = uq3.k.d(str21);
                    kVar.f374962f = rectD;
                    if (kVar.f374959c == null || kVar.f374960d == null || (rect = kVar.f374961e) == null || rectD == null || Rect.intersects(rect, rectD)) {
                        SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
                    } else {
                        SnsMethodCalculate.markEndTimeMs("parseFromXml", "com.tencent.mm.plugin.sns.ad.adxml.AdDragInfo");
                        this.adDragInfo = kVar;
                    }
                }
            }
            kVar = null;
            this.adDragInfo = kVar;
        }
        String str22 = str + ".clickableAnimLabel";
        if (map.containsKey(str22)) {
            SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$ClickableAnimLabelInfo");
            String str23 = (String) map.get(str22 + ".descText");
            String str24 = str23 != null ? str23 : "";
            int iD12 = x8.D1((String) map.get(str22 + ".animShowTime"), 0);
            int iD13 = x8.D1((String) map.get(str22 + ".animHideTime"), 0);
            if (iD12 <= 0 || iD13 <= 0 || TextUtils.isEmpty(str24) || iD12 >= iD13) {
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$ClickableAnimLabelInfo");
            } else {
                uVar = new u();
                uVar.f156402a = str24;
                uVar.f156403b = iD12;
                uVar.f156404c = iD13;
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$ClickableAnimLabelInfo");
            }
            this.f156338l = uVar;
        }
        String str25 = str + ".adGestureClickActionInfo";
        if (map.containsKey(str25)) {
            this.gestureClickActionInfo = AdClickActionInfo.f(map, str25);
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$AdFullCardInfo");
    }
}
