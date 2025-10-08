package com.tencent.mm.plugin.sns.ad.adxml;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Map;
import mr3.f;
import mr3.g;
import mr3.h;
import mr3.i;
import pw3.p;
import pw3.x0;
import qt3.b;
import uq3.a;
import uq3.d;
import uq3.e1;
import uq3.i0;
import uq3.j1;
import uq3.o0;
import uq3.r0;
import wk5.h0;
import wk5.n0;

/* loaded from: classes4.dex */
public class AdClickActionInfo {
    public String A;
    public int A0;
    public String B;
    public int B0;
    public String C;
    public String D;
    public boolean E;
    public h F;
    public g G;
    public f H;
    public i I;

    /* renamed from: J */
    public AdClickActionInfo f152818J;
    public String K;
    public String L;
    public String M;
    public String N;
    public String O;
    public String P;
    public String Q;
    public String R;
    public String S;
    public String T;
    public String U;
    public String V;
    public String W;
    public String X;
    public String Y;
    public String Z;

    /* renamed from: a */
    public int f152819a;

    /* renamed from: a0 */
    public String f152820a0;

    /* renamed from: b */
    public int f152821b;

    /* renamed from: b0 */
    public String f152822b0;

    /* renamed from: c */
    public String f152823c;

    /* renamed from: c0 */
    public String f152824c0;

    /* renamed from: d */
    public int f152825d;

    /* renamed from: d0 */
    public String f152826d0;

    /* renamed from: e */
    public int f152827e;

    /* renamed from: e0 */
    public String f152828e0;

    /* renamed from: f0 */
    public String f152830f0;
    public String finderLiveId;
    public String finderUsername;

    /* renamed from: h */
    public String f152833h;

    /* renamed from: h0 */
    public String f152834h0;

    /* renamed from: i */
    public String f152835i;

    /* renamed from: i0 */
    public String f152836i0;

    /* renamed from: j */
    public int f152837j;

    /* renamed from: j0 */
    public String f152838j0;

    /* renamed from: k */
    public int f152839k;

    /* renamed from: k0 */
    public String f152840k0;

    /* renamed from: l */
    public String f152841l;

    /* renamed from: l0 */
    public String f152842l0;

    /* renamed from: m */
    public int f152843m;

    /* renamed from: m0 */
    public a f152844m0;

    /* renamed from: n */
    public int f152845n;

    /* renamed from: n0 */
    public String f152846n0;

    /* renamed from: o */
    public String f152847o;

    /* renamed from: o0 */
    public String f152848o0;

    /* renamed from: p */
    public String f152849p;

    /* renamed from: p0 */
    public int f152850p0;

    /* renamed from: q */
    public String f152851q;

    /* renamed from: q0 */
    public long f152852q0;

    /* renamed from: r */
    public String f152853r;

    /* renamed from: r0 */
    public String f152854r0;

    /* renamed from: s */
    public String f152855s;

    /* renamed from: s0 */
    public int f152856s0;

    /* renamed from: t */
    public String f152857t;

    /* renamed from: t0 */
    public d f152858t0;

    /* renamed from: u */
    public String f152859u;

    /* renamed from: u0 */
    public j1 f152860u0;

    /* renamed from: v */
    public String f152861v;

    /* renamed from: v0 */
    public e1 f152862v0;

    /* renamed from: w */
    public String f152863w;

    /* renamed from: w0 */
    public r0 f152864w0;

    /* renamed from: x */
    public String f152865x;

    /* renamed from: x0 */
    public i0 f152866x0;

    /* renamed from: y */
    public long f152867y;

    /* renamed from: y0 */
    public o0 f152868y0;

    /* renamed from: z */
    public String f152869z;

    /* renamed from: z0 */
    public AdJumpKefuConfirmInfo f152870z0;

    /* renamed from: f */
    public boolean f152829f = false;

    /* renamed from: g */
    public boolean f152831g = false;

    /* renamed from: g0 */
    public boolean f152832g0 = false;

    public static AdClickActionInfo f(Map map, String str) {
        h hVar;
        String str2;
        String str3;
        String str4;
        int iIntValue;
        String str5;
        int iIntValue2;
        String str6;
        int iIntValue3;
        String str7;
        String str8;
        String str9;
        String strValueOf;
        String str10;
        String str11;
        String str12;
        Integer numG;
        Integer numG2;
        Integer numG3;
        Integer numG4;
        i iVar;
        String str13;
        Integer numG5;
        Integer numG6;
        f fVar;
        e1 e1Var;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo");
        AdClickActionInfo adClickActionInfo = new AdClickActionInfo();
        adClickActionInfo.f152821b = x8.O((String) map.get(str + ".clickActionType"), 0);
        String str14 = (String) map.get(str + ".clickActionLink");
        if (str14 == null) {
            str14 = "";
        }
        adClickActionInfo.f152823c = str14;
        int iO = x8.O((String) map.get(str + ".jumpStyle"), 0);
        adClickActionInfo.f152825d = iO;
        if (iO == 1) {
            int i16 = adClickActionInfo.f152821b;
            if (i16 == 0 || i16 == 5) {
                adClickActionInfo.f152827e = x8.O((String) map.get(str + ".minHeightPercent"), 40);
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            sb6.append(".notAppendParamsToActionLink");
            adClickActionInfo.f152829f = x8.D1((String) map.get(sb6.toString()), 0) == 1;
            StringBuilder sb7 = new StringBuilder();
            sb7.append(str);
            sb7.append(".canShowCommonMoreBtn");
            adClickActionInfo.f152831g = x8.D1((String) map.get(sb7.toString()), 0) == 1;
        }
        String str15 = (String) map.get(str + ".weappUserName");
        if (str15 == null) {
            str15 = "";
        }
        adClickActionInfo.f152833h = str15;
        String str16 = (String) map.get(str + ".weappPath");
        if (str16 == null) {
            str16 = "";
        }
        adClickActionInfo.f152835i = str16;
        adClickActionInfo.f152837j = x8.O((String) map.get(str + ".weappVersion"), 0);
        adClickActionInfo.f152839k = x8.D1((String) map.get(str + ".miniProgramType"), 0);
        String str17 = (String) map.get(str + ".prerenderWeappPath");
        if (str17 == null) {
            str17 = "";
        }
        adClickActionInfo.f152841l = str17;
        adClickActionInfo.f152843m = x8.D1((String) map.get(str + ".needPrerender"), 0);
        adClickActionInfo.f152845n = x8.D1((String) map.get(str + ".isGamePlayable"), 0);
        if (map.containsKey(str + ".openWeAppGameHalfScreenInfo")) {
            String str18 = str + ".openWeAppGameHalfScreenInfo";
            SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
            SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo$Companion");
            if (str18 == null) {
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo$Companion");
            } else {
                String str19 = (String) map.get(str18.concat(".gameIcon"));
                String str20 = str19 == null ? "" : str19;
                String str21 = (String) map.get(str18.concat(".gameTitle"));
                String str22 = str21 == null ? "" : str21;
                String str23 = (String) map.get(str18.concat(".tipWording"));
                String str24 = str23 == null ? "" : str23;
                String str25 = (String) map.get(str18.concat(".giftCode"));
                String str26 = str25 == null ? "" : str25;
                String str27 = (String) map.get(str18.concat(".giftName"));
                String str28 = str27 == null ? "" : str27;
                String str29 = (String) map.get(str18.concat(".buttonTitle"));
                if (str29 == null) {
                    str29 = "";
                }
                e1 e1Var2 = new e1(str20, str22, str24, str26, str28, str29);
                SnsMethodCalculate.markStartTimeMs("getGameIcon", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
                SnsMethodCalculate.markEndTimeMs("getGameIcon", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
                if (!n0.K(e1Var2.f374887a)) {
                    SnsMethodCalculate.markStartTimeMs("getGameTitle", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
                    SnsMethodCalculate.markEndTimeMs("getGameTitle", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
                    if (!n0.K(e1Var2.f374888b)) {
                        SnsMethodCalculate.markStartTimeMs("getTipWording", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
                        SnsMethodCalculate.markEndTimeMs("getTipWording", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
                        if (!n0.K(e1Var2.f374889c)) {
                            SnsMethodCalculate.markStartTimeMs("getGiftName", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
                            SnsMethodCalculate.markEndTimeMs("getGiftName", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
                            if (!n0.K(e1Var2.f374891e)) {
                                SnsMethodCalculate.markStartTimeMs("getButtonTitle", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
                                SnsMethodCalculate.markEndTimeMs("getButtonTitle", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
                                if (!n0.K(e1Var2.f374892f)) {
                                    SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo$Companion");
                                    e1Var = e1Var2;
                                    SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
                                    adClickActionInfo.f152862v0 = e1Var;
                                }
                            }
                        }
                    }
                }
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo$Companion");
            }
            e1Var = null;
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.OpenWeAppGameHalfScreenInfo");
            adClickActionInfo.f152862v0 = e1Var;
        }
        String str30 = (String) map.get(str + ".tempId");
        if (str30 == null) {
            str30 = "";
        }
        adClickActionInfo.f152847o = str30;
        String str31 = (String) map.get(str + ".btnTitleAfterOrder");
        if (str31 == null) {
            str31 = "";
        }
        adClickActionInfo.f152849p = str31;
        String str32 = (String) map.get(str + ".subscribeTitle");
        if (str32 == null) {
            str32 = "";
        }
        adClickActionInfo.f152851q = str32;
        String str33 = (String) map.get(str + ".subscribeContent");
        if (str33 == null) {
            str33 = "";
        }
        adClickActionInfo.f152853r = str33;
        String str34 = (String) map.get(str + ".subscribeSubmitBtnTitle");
        if (str34 == null) {
            str34 = "";
        }
        adClickActionInfo.f152855s = str34;
        String str35 = (String) map.get(str + ".subscribeFailedTip");
        if (str35 == null) {
            str35 = "";
        }
        adClickActionInfo.f152857t = str35;
        String str36 = (String) map.get(str + ".subscribeSucTip");
        if (str36 == null) {
            str36 = "";
        }
        adClickActionInfo.f152859u = str36;
        String str37 = (String) map.get(str + ".appType");
        if (str37 == null) {
            str37 = "";
        }
        adClickActionInfo.f152861v = str37;
        String str38 = (String) map.get(str + ".subscribeHeadImg");
        if (str38 == null) {
            str38 = "";
        }
        adClickActionInfo.f152863w = str38;
        String str39 = (String) map.get(str + ".subscribeNickname");
        if (str39 == null) {
            str39 = "";
        }
        adClickActionInfo.f152865x = str39;
        adClickActionInfo.f152867y = x0.E0((String) map.get(str + ".subscribeExpiredTime"));
        String str40 = (String) map.get(str + ".subscribeExpiredTip");
        if (str40 == null) {
            str40 = "";
        }
        adClickActionInfo.f152869z = str40;
        String str41 = (String) map.get(str + ".openSdkAppId");
        if (str41 == null) {
            str41 = "";
        }
        adClickActionInfo.A = str41;
        if (!x8.K0((String) map.get(str + ".openSdkAppIdAndroid"))) {
            String str42 = (String) map.get(str + ".openSdkAppIdAndroid");
            if (str42 == null) {
                str42 = "";
            }
            adClickActionInfo.A = str42;
        }
        String str43 = (String) map.get(str + ".packageName");
        if (str43 == null) {
            str43 = "";
        }
        adClickActionInfo.B = str43;
        String str44 = (String) map.get(str + ".appPageUrlAndroid");
        if (str44 == null) {
            str44 = "";
        }
        adClickActionInfo.C = str44;
        String str45 = (String) map.get(str + ".wxAppid");
        if (str45 == null) {
            str45 = "";
        }
        adClickActionInfo.D = str45;
        StringBuilder sb8 = new StringBuilder();
        sb8.append(str);
        sb8.append(".useGameDownloadWidget");
        adClickActionInfo.E = x8.D1((String) map.get(sb8.toString()), 0) == 1;
        String str46 = str + ".openAppHalfScreenInfo";
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo$Companion");
        String str47 = ".appDesc";
        if (str46 == null) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo$Companion");
            str3 = ".appName";
            str4 = ".expandClickArea";
            str6 = ".btnTitle";
            str7 = ".appImageList.appImage";
            str5 = ".forbidTapBgToClose";
            str9 = ".appDesc";
            str2 = ".appIcon";
            str10 = "setAppDesc";
            str11 = "setAppImageList";
            str12 = "parse";
            hVar = null;
        } else {
            String str48 = (String) map.get(str46.concat(".appIcon"));
            str2 = ".appIcon";
            if (str48 == null) {
                str48 = "";
            }
            String str49 = (String) map.get(str46.concat(".appName"));
            str3 = ".appName";
            if (str49 == null) {
                str49 = "";
            }
            String str50 = (String) map.get(str46.concat(".btnTitle"));
            if (str50 == null) {
                str50 = "";
            }
            hVar = new h(str48, str49, str50);
            String str51 = (String) map.get(str46.concat(".tips1"));
            if (str51 == null) {
                str51 = "";
            }
            String str52 = (String) map.get(str46.concat(".tips2"));
            if (str52 == null) {
                str52 = "";
            }
            String str53 = (String) map.get(str46.concat(".expandClickArea"));
            if (str53 == null || (numG4 = h0.g(str53)) == null) {
                str4 = ".expandClickArea";
                iIntValue = 0;
            } else {
                iIntValue = numG4.intValue();
                str4 = ".expandClickArea";
            }
            String str54 = (String) map.get(str46.concat(".forbidTapBgToClose"));
            if (str54 == null || (numG3 = h0.g(str54)) == null) {
                str5 = ".forbidTapBgToClose";
                iIntValue2 = 0;
            } else {
                iIntValue2 = numG3.intValue();
                str5 = ".forbidTapBgToClose";
            }
            String str55 = (String) map.get(str46.concat(".buttonWiderStyle"));
            if (str55 == null || (numG2 = h0.g(str55)) == null) {
                str6 = ".btnTitle";
                iIntValue3 = 0;
            } else {
                iIntValue3 = numG2.intValue();
                str6 = ".btnTitle";
            }
            String str56 = (String) map.get(str46.concat(".style"));
            int iIntValue4 = (str56 == null || (numG = h0.g(str56)) == null) ? 0 : numG.intValue();
            String str57 = (String) map.get(str46.concat(".appDesc"));
            if (str57 == null) {
                str57 = "";
            }
            String strConcat = str46.concat(".appImageList.appImage");
            SnsMethodCalculate.markStartTimeMs("parseAppImageList", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo$Companion");
            str7 = ".appImageList.appImage";
            ArrayList arrayList = new ArrayList();
            int i17 = 0;
            while (true) {
                if (i17 != 0) {
                    str8 = str57;
                    str9 = str47;
                    strValueOf = String.valueOf(i17);
                } else {
                    str8 = str57;
                    str9 = str47;
                    strValueOf = "";
                }
                if (!map.containsKey(strConcat + strValueOf)) {
                    break;
                }
                String str58 = (String) map.get(strConcat + strValueOf);
                if (str58 == null) {
                    break;
                }
                arrayList.add(str58);
                int i18 = i17 + 1;
                if (i18 >= 3) {
                    break;
                }
                i17 = i18;
                str47 = str9;
                str57 = str8;
            }
            SnsMethodCalculate.markEndTimeMs("parseAppImageList", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo$Companion");
            SnsMethodCalculate.markStartTimeMs("setTips1", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            hVar.f306391d = str51;
            SnsMethodCalculate.markEndTimeMs("setTips1", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            SnsMethodCalculate.markStartTimeMs("setTips2", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            hVar.f306392e = str52;
            SnsMethodCalculate.markEndTimeMs("setTips2", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            SnsMethodCalculate.markStartTimeMs("setExpandClickArea", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            hVar.f306393f = iIntValue;
            SnsMethodCalculate.markEndTimeMs("setExpandClickArea", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            SnsMethodCalculate.markStartTimeMs("setForbidTapBgToClose", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            hVar.f306394g = iIntValue2;
            SnsMethodCalculate.markEndTimeMs("setForbidTapBgToClose", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            SnsMethodCalculate.markStartTimeMs("setButtonWiderStyle", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            hVar.f306395h = iIntValue3;
            SnsMethodCalculate.markEndTimeMs("setButtonWiderStyle", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            SnsMethodCalculate.markStartTimeMs("setStyle", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            hVar.f306396i = iIntValue4;
            SnsMethodCalculate.markEndTimeMs("setStyle", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            str10 = "setAppDesc";
            SnsMethodCalculate.markStartTimeMs(str10, "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            hVar.f306397j = str8;
            SnsMethodCalculate.markEndTimeMs(str10, "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            str11 = "setAppImageList";
            SnsMethodCalculate.markStartTimeMs(str11, "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            hVar.f306398k = arrayList;
            SnsMethodCalculate.markEndTimeMs(str11, "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
            str12 = "parse";
            SnsMethodCalculate.markEndTimeMs(str12, "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo$Companion");
        }
        SnsMethodCalculate.markEndTimeMs(str12, "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppHalfScreenInfo");
        adClickActionInfo.F = hVar;
        StringBuilder sb9 = new StringBuilder();
        String str59 = str3;
        sb9.append(str);
        sb9.append(".openAppMarketHalfScreenInfo");
        String string = sb9.toString();
        SnsMethodCalculate.markStartTimeMs(str12, "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
        SnsMethodCalculate.markStartTimeMs(str12, "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo$Companion");
        if (string == null) {
            SnsMethodCalculate.markEndTimeMs(str12, "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo$Companion");
            str13 = str6;
            iVar = null;
        } else {
            iVar = new i();
            String str60 = str2;
            String str61 = (String) map.get(string.concat(str60));
            if (str61 == null) {
                str61 = "";
            }
            str2 = str60;
            SnsMethodCalculate.markStartTimeMs("setAppIcon", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
            iVar.f306399a = str61;
            SnsMethodCalculate.markEndTimeMs("setAppIcon", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
            String str62 = (String) map.get(string.concat(str59));
            if (str62 == null) {
                str62 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setAppName", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
            iVar.f306400b = str62;
            SnsMethodCalculate.markEndTimeMs("setAppName", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
            str13 = str6;
            String str63 = (String) map.get(string.concat(str13));
            if (str63 == null) {
                str63 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setBtnTitle", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
            iVar.f306401c = str63;
            SnsMethodCalculate.markEndTimeMs("setBtnTitle", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
            String str64 = (String) map.get(string.concat(str4));
            int iIntValue5 = (str64 == null || (numG6 = h0.g(str64)) == null) ? 0 : numG6.intValue();
            SnsMethodCalculate.markStartTimeMs("setExpandClickArea", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
            iVar.f306402d = iIntValue5;
            SnsMethodCalculate.markEndTimeMs("setExpandClickArea", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
            String str65 = (String) map.get(string.concat(str5));
            int iIntValue6 = (str65 == null || (numG5 = h0.g(str65)) == null) ? 0 : numG5.intValue();
            SnsMethodCalculate.markStartTimeMs("setForbidTapBgToClose", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
            iVar.f306403e = iIntValue6;
            SnsMethodCalculate.markEndTimeMs("setForbidTapBgToClose", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
            String str66 = (String) map.get(string.concat(str9));
            if (str66 == null) {
                str66 = "";
            }
            SnsMethodCalculate.markStartTimeMs(str10, "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
            iVar.f306404f = str66;
            SnsMethodCalculate.markEndTimeMs(str10, "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
            String strConcat2 = string.concat(str7);
            SnsMethodCalculate.markStartTimeMs("parseAppImageList", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo$Companion");
            ArrayList arrayList2 = new ArrayList();
            int i19 = 0;
            while (true) {
                String strValueOf2 = i19 != 0 ? String.valueOf(i19) : "";
                if (i19 >= 3) {
                    break;
                }
                if (!map.containsKey(strConcat2 + strValueOf2)) {
                    break;
                }
                String str67 = (String) map.get(strConcat2 + strValueOf2);
                if (str67 == null) {
                    break;
                }
                arrayList2.add(str67);
                i19++;
            }
            SnsMethodCalculate.markEndTimeMs("parseAppImageList", "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo$Companion");
            SnsMethodCalculate.markStartTimeMs(str11, "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
            iVar.f306405g = arrayList2;
            SnsMethodCalculate.markEndTimeMs(str11, "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
            SnsMethodCalculate.markEndTimeMs(str12, "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo$Companion");
        }
        SnsMethodCalculate.markEndTimeMs(str12, "com.tencent.mm.plugin.sns.ad.halfscreen.xml.OpenAppMarketHalfScreenInfo");
        adClickActionInfo.I = iVar;
        String str68 = str + ".downloadHalfScreenInfo";
        SnsMethodCalculate.markStartTimeMs(str12, "com.tencent.mm.plugin.sns.ad.halfscreen.xml.DownloadHalfScreenInfo");
        SnsMethodCalculate.markStartTimeMs(str12, "com.tencent.mm.plugin.sns.ad.halfscreen.xml.DownloadHalfScreenInfo$Companion");
        if (str68 == null) {
            SnsMethodCalculate.markEndTimeMs(str12, "com.tencent.mm.plugin.sns.ad.halfscreen.xml.DownloadHalfScreenInfo$Companion");
            fVar = null;
        } else {
            String str69 = (String) map.get(str68.concat(str2));
            if (str69 == null) {
                str69 = "";
            }
            String str70 = (String) map.get(str68.concat(str13));
            if (str70 == null) {
                str70 = "";
            }
            fVar = new f(str69, str70);
            SnsMethodCalculate.markEndTimeMs(str12, "com.tencent.mm.plugin.sns.ad.halfscreen.xml.DownloadHalfScreenInfo$Companion");
        }
        SnsMethodCalculate.markEndTimeMs(str12, "com.tencent.mm.plugin.sns.ad.halfscreen.xml.DownloadHalfScreenInfo");
        adClickActionInfo.H = fVar;
        if (map.containsKey(str + ".defaultClickActionInfo")) {
            adClickActionInfo.f152818J = f(map, str + ".defaultClickActionInfo");
        }
        String str71 = (String) map.get(str + ".cardTpId");
        if (str71 == null) {
            str71 = "";
        }
        adClickActionInfo.K = str71;
        String str72 = (String) map.get(str + ".cardExt");
        if (str72 == null) {
            str72 = "";
        }
        adClickActionInfo.L = str72;
        String str73 = (String) map.get(str + ".brandUsername");
        if (str73 == null) {
            str73 = "";
        }
        adClickActionInfo.M = str73;
        String str74 = (String) map.get(str + ".brandHead");
        if (str74 == null) {
            str74 = "";
        }
        adClickActionInfo.N = str74;
        String str75 = (String) map.get(str + ".brandName");
        if (str75 == null) {
            str75 = "";
        }
        adClickActionInfo.O = str75;
        String str76 = (String) map.get(str + ".brandDesc");
        if (str76 == null) {
            str76 = "";
        }
        adClickActionInfo.P = str76;
        String str77 = (String) map.get(str + ".btnTitleAfterAddBrand");
        if (str77 == null) {
            str77 = "";
        }
        adClickActionInfo.Q = str77;
        String str78 = (String) map.get(str + ".couponAppId");
        if (str78 == null) {
            str78 = "";
        }
        adClickActionInfo.R = str78;
        String str79 = (String) map.get(str + ".couponStockId");
        if (str79 == null) {
            str79 = "";
        }
        adClickActionInfo.S = str79;
        String str80 = (String) map.get(str + ".couponSenderPhoto");
        if (str80 == null) {
            str80 = "";
        }
        adClickActionInfo.T = str80;
        String str81 = (String) map.get(str + ".couponSenderName");
        if (str81 == null) {
            str81 = "";
        }
        adClickActionInfo.U = str81;
        String str82 = (String) map.get(str + ".couponName");
        if (str82 == null) {
            str82 = "";
        }
        adClickActionInfo.V = str82;
        String str83 = (String) map.get(str + ".couponDesc");
        if (str83 == null) {
            str83 = "";
        }
        adClickActionInfo.W = str83;
        String str84 = (String) map.get(str + ".finderUsername");
        if (str84 == null) {
            str84 = "";
        }
        adClickActionInfo.finderUsername = str84;
        String str85 = (String) map.get(str + ".finderLiveNoticeId");
        if (str85 == null) {
            str85 = "";
        }
        adClickActionInfo.X = str85;
        String str86 = (String) map.get(str + ".finderAvatar");
        if (str86 == null) {
            str86 = "";
        }
        adClickActionInfo.Y = str86;
        String str87 = (String) map.get(str + ".finderNickname");
        if (str87 == null) {
            str87 = "";
        }
        adClickActionInfo.Z = str87;
        String str88 = (String) map.get(str + ".finderLiveTitle");
        if (str88 == null) {
            str88 = "";
        }
        adClickActionInfo.f152820a0 = str88;
        String str89 = (String) map.get(str + ".finderLiveId");
        if (str89 == null) {
            str89 = "";
        }
        adClickActionInfo.finderLiveId = str89;
        String str90 = (String) map.get(str + ".finderLiveFeedExportId");
        if (str90 == null) {
            str90 = "";
        }
        adClickActionInfo.f152824c0 = str90;
        String str91 = (String) map.get(str + ".finderLiveFeedNonceId");
        if (str91 == null) {
            str91 = "";
        }
        adClickActionInfo.f152826d0 = str91;
        StringBuilder sb10 = new StringBuilder();
        sb10.append(str);
        sb10.append(".finderLiveShowProduct");
        adClickActionInfo.f152832g0 = x8.D1((String) map.get(sb10.toString()), 0) == 1;
        String str92 = (String) map.get(str + ".finderEncryptedTopicId");
        if (str92 == null) {
            str92 = "";
        }
        adClickActionInfo.f152828e0 = str92;
        String str93 = (String) map.get(str + ".finderTopicName");
        if (str93 == null) {
            str93 = "";
        }
        adClickActionInfo.f152830f0 = str93;
        String str94 = (String) map.get(str + ".finderObjectNonceId");
        if (str94 == null) {
            str94 = "";
        }
        adClickActionInfo.f152834h0 = str94;
        String str95 = (String) map.get(str + ".finderExportId");
        if (str95 == null) {
            str95 = "";
        }
        adClickActionInfo.f152836i0 = str95;
        String str96 = (String) map.get(str + ".finderDesc");
        if (str96 == null) {
            str96 = "";
        }
        adClickActionInfo.f152822b0 = str96;
        String str97 = (String) map.get(str + ".finderFollowingBtnTitle");
        if (str97 == null) {
            str97 = "";
        }
        adClickActionInfo.f152838j0 = str97;
        String str98 = (String) map.get(str + ".appGiftPackCode");
        if (str98 == null) {
            str98 = "";
        }
        adClickActionInfo.f152840k0 = str98;
        String str99 = (String) map.get(str + ".appGiftPackCodeTips");
        if (str99 == null) {
            str99 = "";
        }
        adClickActionInfo.f152842l0 = str99;
        adClickActionInfo.f152844m0 = a.a(map, str + ".appointmentInfo");
        String str100 = (String) map.get(str + ".searchQuery");
        if (str100 == null) {
            str100 = "";
        }
        adClickActionInfo.f152846n0 = str100;
        String str101 = (String) map.get(str + ".jumpKefuUrl");
        if (str101 == null) {
            str101 = "";
        }
        adClickActionInfo.f152848o0 = str101;
        adClickActionInfo.f152850p0 = x8.D1((String) map.get(str + ".openVideoTab"), 0);
        adClickActionInfo.f152852q0 = x8.E1((String) map.get(str + ".canvasId"));
        String str102 = (String) map.get(str + ".canvasDynamicInfo");
        adClickActionInfo.f152854r0 = str102 == null ? "" : str102;
        adClickActionInfo.f152856s0 = x8.D1((String) map.get(str + ".canvasPreloadType"), 0);
        if (adClickActionInfo.f152821b == 21) {
            adClickActionInfo.f152858t0 = d.a(map, str);
        }
        if (adClickActionInfo.f152821b == 22) {
            adClickActionInfo.f152860u0 = j1.b(map, str);
        }
        if (adClickActionInfo.f152821b == 26) {
            adClickActionInfo.f152864w0 = r0.c(map, str + ".adMiniShopInfo");
        }
        if (adClickActionInfo.f152821b == 28) {
            adClickActionInfo.f152866x0 = i0.d(map, str + ".adGamePlayableInfo");
        }
        if (adClickActionInfo.f152821b == 27) {
            adClickActionInfo.f152868y0 = o0.a(map, str + ".adLiteAppInfo");
        }
        if (adClickActionInfo.f152821b == 18) {
            adClickActionInfo.f152870z0 = AdJumpKefuConfirmInfo.e(map, str + ".jumpKefuConfirmInfo");
        }
        adClickActionInfo.A0 = x8.D1((String) map.get(str + ".originClickActionType"), 0);
        adClickActionInfo.B0 = x8.D1((String) map.get(str + ".indirectJumpType"), 0);
        SnsMethodCalculate.markEndTimeMs(str12, "com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo");
        return adClickActionInfo;
    }

    public boolean a() {
        SnsMethodCalculate.markStartTimeMs("isExternalDownload", "com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo");
        boolean z16 = this.f152821b == 2 && !x8.N0(this.A, this.B);
        SnsMethodCalculate.markEndTimeMs("isExternalDownload", "com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo");
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b() {
        /*
            r4 = this;
            java.lang.String r0 = "isGamePlayableClickActionInfo"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            int r2 = r4.f152821b
            r3 = 4
            if (r2 != r3) goto L13
            int r2 = r4.f152845n
            r3 = 1
            if (r2 != r3) goto L13
            goto L14
        L13:
            r3 = 0
        L14:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo.b():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c() {
        /*
            r14 = this;
            java.lang.String r0 = "isMiniShop"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            int r2 = r14.f152821b
            r3 = 26
            r4 = 0
            if (r2 != r3) goto Lb6
            uq3.r0 r2 = r14.f152864w0
            if (r2 == 0) goto Lb6
            r2.getClass()
            java.lang.String r3 = "isAbleToOpenMiniShop"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.ad.adxml.AdMiniShopClickActionInfo"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r5)
            java.lang.String r6 = r2.f375016a
            int r7 = r6.length()
            r8 = 1
            if (r7 != 0) goto L28
            r7 = r8
            goto L29
        L28:
            r7 = r4
        L29:
            r9 = 1612(0x64c, float:2.259E-42)
            r10 = 0
            java.lang.String r11 = "SnsAd.MiniShopActionInfo"
            if (r7 == 0) goto L3d
            java.lang.String r7 = "the user name of mini shop is empty, it is invalid info!!!"
            com.tencent.mm.sdk.platformtools.m2.e(r11, r7, r10)
            com.tencent.mm.plugin.report.service.g0 r7 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r12 = 144(0x90, float:2.02E-43)
            r7.y(r9, r12)
        L3d:
            java.lang.String r7 = r2.f375017b
            int r12 = r7.length()
            if (r12 != 0) goto L47
            r12 = r8
            goto L48
        L47:
            r12 = r4
        L48:
            if (r12 == 0) goto L57
            java.lang.String r12 = "the path of mini shop is empty, it is invalid info!!!"
            com.tencent.mm.sdk.platformtools.m2.e(r11, r12, r10)
            com.tencent.mm.plugin.report.service.g0 r12 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r13 = 145(0x91, float:2.03E-43)
            r12.y(r9, r13)
        L57:
            java.lang.String r12 = r2.f375019d
            int r12 = r12.length()
            if (r12 != 0) goto L61
            r12 = r8
            goto L62
        L61:
            r12 = r4
        L62:
            if (r12 == 0) goto L71
            java.lang.String r12 = "the requestId of mini shop is empty, it should check value of request id"
            com.tencent.mm.sdk.platformtools.m2.s(r11, r12, r10)
            com.tencent.mm.plugin.report.service.g0 r12 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r13 = 146(0x92, float:2.05E-43)
            r12.y(r9, r13)
        L71:
            java.lang.String r2 = r2.f375021f
            int r12 = r2.length()
            if (r12 != 0) goto L7b
            r12 = r8
            goto L7c
        L7b:
            r12 = r4
        L7c:
            if (r12 == 0) goto L8b
            java.lang.String r12 = "the ecsJumpInfoBase64Str is empty"
            com.tencent.mm.sdk.platformtools.m2.s(r11, r12, r10)
            com.tencent.mm.plugin.report.service.g0 r10 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r11 = 191(0xbf, float:2.68E-43)
            r10.y(r9, r11)
        L8b:
            int r2 = r2.length()
            if (r2 <= 0) goto L93
            r2 = r8
            goto L94
        L93:
            r2 = r4
        L94:
            if (r2 != 0) goto Laf
            int r2 = r6.length()
            if (r2 <= 0) goto L9e
            r2 = r8
            goto L9f
        L9e:
            r2 = r4
        L9f:
            if (r2 == 0) goto Lad
            int r2 = r7.length()
            if (r2 <= 0) goto La9
            r2 = r8
            goto Laa
        La9:
            r2 = r4
        Laa:
            if (r2 == 0) goto Lad
            goto Laf
        Lad:
            r2 = r4
            goto Lb0
        Laf:
            r2 = r8
        Lb0:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r5)
            if (r2 == 0) goto Lb6
            r4 = r8
        Lb6:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo.c():boolean");
    }

    public boolean d() {
        SnsMethodCalculate.markStartTimeMs("isWeApp", "com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo");
        boolean z16 = this.f152821b == 4 && !x8.K0(this.f152833h);
        SnsMethodCalculate.markEndTimeMs("isWeApp", "com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo");
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean e() {
        /*
            r5 = this;
            java.lang.String r0 = "isWeComProfile"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            int r2 = r5.f152821b
            r3 = 22
            if (r2 != r3) goto L25
            uq3.j1 r2 = r5.f152860u0
            if (r2 == 0) goto L25
            r2.getClass()
            java.lang.String r3 = "getQrResultType"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.ad.adxml.QrClickActionInfo"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            r3 = 1
            int r2 = r2.f374956c
            if (r2 != r3) goto L25
            goto L26
        L25:
            r3 = 0
        L26:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo.e():boolean");
    }

    public void g(ADInfo aDInfo) {
        SnsMethodCalculate.markStartTimeMs("preload", "com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo");
        m2.j("AdClickActionInfo", "preload", null);
        SnsMethodCalculate.markStartTimeMs("preload", "com.tencent.mm.plugin.sns.ad.preload.AdClickInfoPreloadHelper");
        try {
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            b.a(this, aDInfo);
            StringBuilder sb6 = new StringBuilder("preload, cost=");
            sb6.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            sb6.append(", clickType=");
            sb6.append(this.f152821b);
            sb6.append(", scene=");
            sb6.append(this.f152819a);
            sb6.append(", aid=");
            sb6.append(aDInfo == null ? "" : aDInfo.aid);
            m2.j("AdClickInfoPreloadHelper", sb6.toString(), null);
        } catch (Throwable th6) {
            p.c("TimelineAdPreloader clickInfo preload", th6);
        }
        SnsMethodCalculate.markEndTimeMs("preload", "com.tencent.mm.plugin.sns.ad.preload.AdClickInfoPreloadHelper");
        SnsMethodCalculate.markEndTimeMs("preload", "com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo");
    }
}
