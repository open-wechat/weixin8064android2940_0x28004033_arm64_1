package tv0;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.modelscan.ScanCodeInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import pp2.h4;
import wq4.d06;
import wq4.d8;
import wq4.e8;
import wq4.ev6;
import wq4.i24;
import wq4.j84;
import wq4.jx5;
import wq4.ky5;
import wq4.m61;
import wq4.mw5;
import wq4.q84;
import wq4.r50;
import wq4.s12;
import wq4.s84;
import wq4.t84;
import wq4.wm2;

/* loaded from: classes4.dex */
public abstract class y {
    /* JADX WARN: Removed duplicated region for block: B:156:0x0e37  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0f11  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0f4b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static wq4.q84 a(java.util.Map r88, int r89, java.lang.String r90, boolean r91) {
        /*
            Method dump skipped, instructions count: 3932
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tv0.y.a(java.util.Map, int, java.lang.String, boolean):wq4.q84");
    }

    public static wm2 b(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("fillShareFinderActivity", "com.tencent.mm.modelsns.TimeLineHelper");
        wm2 wm2Var = new wm2();
        int iIndexOf = str.indexOf("<finder>");
        int iIndexOf2 = str.indexOf("</finder>");
        if (iIndexOf < 0 || iIndexOf2 < 0) {
            SnsMethodCalculate.markEndTimeMs("fillShareFinderActivity", "com.tencent.mm.modelsns.TimeLineHelper");
            return null;
        }
        String strSubstring = str.substring(iIndexOf, iIndexOf2 + 9);
        int iIndexOf3 = strSubstring.indexOf("<finderTopic>");
        int iIndexOf4 = strSubstring.indexOf("</finderTopic>");
        if (iIndexOf3 < 0 || iIndexOf4 < 0) {
            SnsMethodCalculate.markEndTimeMs("fillShareFinderActivity", "com.tencent.mm.modelsns.TimeLineHelper");
            return null;
        }
        Map mapC = da.c(strSubstring.substring(iIndexOf3, iIndexOf4 + 14), "finderTopic", null);
        if (mapC != null) {
            if (!String.valueOf(i16).equals((String) mapC.get(".finderTopic.topicType"))) {
                SnsMethodCalculate.markEndTimeMs("fillShareFinderActivity", "com.tencent.mm.modelsns.TimeLineHelper");
                return null;
            }
            wm2Var = h4.p("", mapC);
        }
        SnsMethodCalculate.markEndTimeMs("fillShareFinderActivity", "com.tencent.mm.modelsns.TimeLineHelper");
        return wm2Var;
    }

    public static d06 c(String str) {
        s12 s12Var;
        SnsMethodCalculate.markStartTimeMs("fillSpringFestivalNode", "com.tencent.mm.modelsns.TimeLineHelper");
        int iIndexOf = str.indexOf("<SpringFestival>");
        int iIndexOf2 = str.indexOf("</SpringFestival>");
        if (iIndexOf < 0 || iIndexOf2 < 0) {
            SnsMethodCalculate.markEndTimeMs("fillSpringFestivalNode", "com.tencent.mm.modelsns.TimeLineHelper");
            return null;
        }
        d06 d06Var = new d06();
        int iIndexOf3 = str.indexOf("<SpringFinderLive>", iIndexOf);
        int iIndexOf4 = str.indexOf("</SpringFinderLive>", iIndexOf);
        if (iIndexOf3 >= 0 && iIndexOf4 >= 0) {
            String strTrim = str.substring(iIndexOf3, iIndexOf4 + 19).trim();
            if (!TextUtils.isEmpty(strTrim)) {
                SnsMethodCalculate.markStartTimeMs("fillSpringShareFinderLive", "com.tencent.mm.modelsns.TimeLineHelper");
                s12 s12Var2 = new s12();
                int iIndexOf5 = strTrim.indexOf("<SpringFinderLive>");
                int iIndexOf6 = strTrim.indexOf("</SpringFinderLive>");
                if (iIndexOf5 < 0 || iIndexOf6 < 0) {
                    SnsMethodCalculate.markEndTimeMs("fillSpringShareFinderLive", "com.tencent.mm.modelsns.TimeLineHelper");
                    s12Var = null;
                } else {
                    Map mapC = da.c(strTrim.substring(iIndexOf5, iIndexOf6 + 19), "SpringFinderLive", null);
                    if (mapC != null) {
                        SnsMethodCalculate.markStartTimeMs("parseFestivalFinderLive", "com.tencent.mm.modelsns.SnsFinderShareLive");
                        s12 s12Var3 = new s12();
                        try {
                            if (!mapC.isEmpty()) {
                                String str2 = (String) mapC.get(".SpringFinderLive.finderLiveID");
                                boolean z16 = x8.f182599a;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                s12Var3.set(0, str2);
                                String str3 = (String) mapC.get(".SpringFinderLive.finderUsername");
                                if (str3 == null) {
                                    str3 = "";
                                }
                                s12Var3.set(1, str3);
                                String str4 = (String) mapC.get(".SpringFinderLive.finderObjectID");
                                if (str4 == null) {
                                    str4 = "";
                                }
                                s12Var3.set(2, str4);
                                String str5 = (String) mapC.get(".SpringFinderLive.nickname");
                                if (str5 == null) {
                                    str5 = "";
                                }
                                s12Var3.set(3, str5);
                                String str6 = (String) mapC.get(".SpringFinderLive.desc");
                                if (str6 == null) {
                                    str6 = "";
                                }
                                s12Var3.set(4, str6);
                                String str7 = (String) mapC.get(".SpringFinderLive.media.coverUrl");
                                if (str7 == null) {
                                    str7 = "";
                                }
                                s12Var3.set(5, str7.replace("&amp;", "&"));
                                s12Var3.set(7, Float.valueOf(x8.B1((String) mapC.get(".SpringFinderLive.media.height"))));
                                s12Var3.set(6, Float.valueOf(x8.B1((String) mapC.get(".SpringFinderLive.media.width"))));
                                String str8 = (String) mapC.get(".SpringFinderLive.headUrl");
                                if (str8 == null) {
                                    str8 = "";
                                }
                                s12Var3.set(11, str8);
                                String str9 = (String) mapC.get(".SpringFinderLive.finderNonceID");
                                if (str9 == null) {
                                    str9 = "";
                                }
                                s12Var3.set(12, str9);
                                s12Var3.set(13, Integer.valueOf(x8.D1((String) mapC.get(".SpringFinderLive.liveStatus"), 0)));
                                s12Var3.set(15, Integer.valueOf(x8.D1((String) mapC.get(".SpringFinderLive.sourceType"), 0)));
                                String str10 = (String) mapC.get(".SpringFinderLive.liveSourceTypeStr");
                                if (s12Var3.getInteger(15) == 0 && !x8.K0(str10)) {
                                    s12Var3.set(15, Integer.valueOf(x8.D1(str10, 0)));
                                }
                                s12Var3.set(18, Integer.valueOf(x8.D1((String) mapC.get(".SpringFinderLive.authIconType"), 0)));
                                String str11 = (String) mapC.get(".SpringFinderLive.authIconUrl");
                                if (str11 == null) {
                                    str11 = "";
                                }
                                s12Var3.set(17, str11);
                                s12Var3.set(19, Integer.valueOf(x8.D1((String) mapC.get(".SpringFinderLive.bindType"), 0)));
                                String str12 = (String) mapC.get(".SpringFinderLive.bizUsername");
                                if (str12 == null) {
                                    str12 = "";
                                }
                                s12Var3.set(20, str12);
                                String str13 = (String) mapC.get(".SpringFinderLive.bizNickname");
                                if (str13 == null) {
                                    str13 = "";
                                }
                                s12Var3.set(21, str13);
                                s12Var3.set(22, Integer.valueOf(x8.D1((String) mapC.get(".SpringFinderLive.chargeFlag"), 0)));
                                String str14 = (String) mapC.get(".SpringFinderLive.liveNickname");
                                if (str14 == null) {
                                    str14 = "";
                                }
                                s12Var3.set(25, str14);
                                String str15 = (String) mapC.get(".SpringFinderLive.liveUsername");
                                if (str15 == null) {
                                    str15 = "";
                                }
                                s12Var3.set(26, str15);
                                String str16 = (String) mapC.get(".SpringFinderLive.byPassInfoString");
                                if (str16 == null) {
                                    str16 = "";
                                }
                                s12Var3.set(27, str16);
                                String str17 = (String) mapC.get(".SpringFinderLive.relayIndex");
                                if (str17 == null) {
                                    str17 = "";
                                }
                                s12Var3.set(28, str17);
                                String str18 = (String) mapC.get(".SpringFinderLive.eventNickname");
                                if (str18 == null) {
                                    str18 = "";
                                }
                                s12Var3.set(29, str18);
                                String str19 = (String) mapC.get(".SpringFinderLive.eventHeadUrl");
                                if (str19 == null) {
                                    str19 = "";
                                }
                                s12Var3.set(30, str19);
                                String str20 = (String) mapC.get(".SpringFinderLive.eventId");
                                if (str20 == null) {
                                    str20 = "";
                                }
                                s12Var3.set(31, str20);
                                String str21 = (String) mapC.get(".SpringFinderLive.participantIdentity");
                                if (str21 == null) {
                                    str21 = "";
                                }
                                s12Var3.set(32, str21);
                                String str22 = (String) mapC.get(".SpringFinderLive.eventStatus");
                                if (str22 == null) {
                                    str22 = "";
                                }
                                s12Var3.set(33, str22);
                                String str23 = (String) mapC.get(".SpringFinderLive.streamStatus");
                                if (str23 == null) {
                                    str23 = "";
                                }
                                s12Var3.set(34, str23);
                                s12Var3.set(35, Integer.valueOf(x8.D1((String) mapC.get(".SpringFinderLive.coverEffectType"), 0)));
                                String str24 = (String) mapC.get(".SpringFinderLive.coverEffectText");
                                if (str24 == null) {
                                    str24 = "";
                                }
                                s12Var3.set(36, str24);
                                String str25 = (String) mapC.get(".SpringFinderLive.chatroomId");
                                if (str25 == null) {
                                    str25 = "";
                                }
                                s12Var3.set(37, str25);
                                s12Var3.set(38, Integer.valueOf(x8.D1((String) mapC.get(".SpringFinderLive.liveFlag"), 0)));
                                s12Var3.set(39, Integer.valueOf(x8.D1((String) mapC.get(".SpringFinderLive.replayStatus"), 0)));
                                String str26 = (String) mapC.get(".SpringFinderLive.tailTagURL");
                                if (str26 == null) {
                                    str26 = "";
                                }
                                s12Var3.set(40, str26);
                                s12Var3.set(44, Integer.valueOf(x8.D1((String) mapC.get(".SpringFinderLive.shareScene"), 0)));
                                if (s12Var3.getInteger(13) != 1 && s12Var3.getInteger(13) != 2) {
                                    m2.j("MicroMsg.FinderShareParser", "[parseFinderLive] shareObject.liveStatus = " + s12Var3.getInteger(13), null);
                                    s12Var3.set(13, 1);
                                }
                                s12Var3.set(14, Integer.valueOf(x8.D1((String) mapC.get(".SpringFinderLive.extFlag"), 0)));
                                String str27 = (String) mapC.get(".SpringFinderLive.ecSource");
                                if (str27 == null) {
                                    str27 = "";
                                }
                                s12Var3.set(16, str27);
                            }
                        } catch (Exception e16) {
                            m2.e("MicroMsg.FinderShareParser", "parse error! %s", e16.getMessage());
                        }
                        SnsMethodCalculate.markStartTimeMs("setShareLive", "com.tencent.mm.modelsns.SnsFinderShareLive");
                        SnsMethodCalculate.markEndTimeMs("setShareLive", "com.tencent.mm.modelsns.SnsFinderShareLive");
                        SnsMethodCalculate.markEndTimeMs("parseFestivalFinderLive", "com.tencent.mm.modelsns.SnsFinderShareLive");
                        s12Var = s12Var3;
                    } else {
                        s12Var = s12Var2;
                    }
                    SnsMethodCalculate.markStartTimeMs("getShareLive", "com.tencent.mm.modelsns.SnsFinderShareLive");
                    SnsMethodCalculate.markEndTimeMs("getShareLive", "com.tencent.mm.modelsns.SnsFinderShareLive");
                    SnsMethodCalculate.markEndTimeMs("fillSpringShareFinderLive", "com.tencent.mm.modelsns.TimeLineHelper");
                }
                d06Var.f396947d = s12Var;
            }
        }
        int iIndexOf7 = str.indexOf("<Source>", iIndexOf);
        int iIndexOf8 = str.indexOf("</Source>", iIndexOf);
        if (iIndexOf7 >= 0 && iIndexOf8 >= 0) {
            String strTrim2 = str.substring(iIndexOf7 + 8, iIndexOf8).trim();
            if (!TextUtils.isEmpty(strTrim2)) {
                d06Var.f396948e = x8.D1(strTrim2, 0);
            }
        }
        int iIndexOf9 = str.indexOf("<Year>", iIndexOf);
        int iIndexOf10 = str.indexOf("</Year>", iIndexOf);
        if (iIndexOf9 >= 0 && iIndexOf10 >= 0) {
            String strTrim3 = str.substring(iIndexOf9 + 6, iIndexOf10).trim();
            if (!TextUtils.isEmpty(strTrim3)) {
                d06Var.f396949f = x8.D1(strTrim3, 0);
            }
        }
        SnsMethodCalculate.markEndTimeMs("fillSpringFestivalNode", "com.tencent.mm.modelsns.TimeLineHelper");
        return d06Var;
    }

    public static ky5 d(Map map) {
        SnsMethodCalculate.markStartTimeMs("fillVideoTemplate", "com.tencent.mm.modelsns.TimeLineHelper");
        String strS = s((String) map.get(".TimelineObject.VideoTemplate.Type"));
        String strS2 = s((String) map.get(".TimelineObject.VideoTemplate.TemplateId"));
        String strS3 = s((String) map.get(".TimelineObject.VideoTemplate.AIModelType"));
        if (TextUtils.isEmpty(strS) || TextUtils.isEmpty(strS2)) {
            SnsMethodCalculate.markEndTimeMs("fillVideoTemplate", "com.tencent.mm.modelsns.TimeLineHelper");
            return null;
        }
        ky5 ky5Var = new ky5();
        ky5Var.f403604d = strS;
        ky5Var.f403605e = strS2;
        ky5Var.f403610m = strS3;
        ky5Var.f403606f = s((String) map.get(".TimelineObject.VideoTemplate.MusicId"));
        ky5Var.f403608h = r((String) map.get(".TimelineObject.VideoTemplate.VersionInfo.IosSdkVersionMin"));
        ky5Var.f403607g = r((String) map.get(".TimelineObject.VideoTemplate.VersionInfo.AndroidSdkVersionMin"));
        SnsMethodCalculate.markEndTimeMs("fillVideoTemplate", "com.tencent.mm.modelsns.TimeLineHelper");
        return ky5Var;
    }

    public static q84 e() {
        SnsMethodCalculate.markStartTimeMs("getMediaObj", "com.tencent.mm.modelsns.TimeLineHelper");
        q84 q84Var = new q84();
        q84Var.f408101f = "";
        q84Var.f408107n = 0;
        SnsMethodCalculate.markEndTimeMs("getMediaObj", "com.tencent.mm.modelsns.TimeLineHelper");
        return q84Var;
    }

    public static q84 f(String str, int i16, String str2, String str3, int i17, int i18, int i19, String str4, s84 s84Var, ScanCodeInfo scanCodeInfo, mw5 mw5Var, t84 t84Var, m61 m61Var) {
        SnsMethodCalculate.markStartTimeMs("getMediaObj", "com.tencent.mm.modelsns.TimeLineHelper");
        q84 q84Var = new q84();
        q84Var.f408099d = s(str);
        q84Var.f408100e = i16;
        q84Var.f408101f = s(str4);
        q84Var.f408107n = i19;
        SnsMethodCalculate.markStartTimeMs("convertScanCodeInfo", "com.tencent.mm.plugin.sns.util.SnsScanCodeUtils");
        jx5 jx5Var = null;
        if (scanCodeInfo == null) {
            SnsMethodCalculate.markEndTimeMs("convertScanCodeInfo", "com.tencent.mm.plugin.sns.util.SnsScanCodeUtils");
        } else {
            scanCodeInfo.toString();
            String str5 = scanCodeInfo.f67132d;
            if (str5.length() == 0) {
                SnsMethodCalculate.markEndTimeMs("convertScanCodeInfo", "com.tencent.mm.plugin.sns.util.SnsScanCodeUtils");
            } else {
                jx5Var = new jx5();
                jx5Var.f402740d = str5;
                jx5Var.f402741e = scanCodeInfo.f67133e;
                SnsMethodCalculate.markEndTimeMs("convertScanCodeInfo", "com.tencent.mm.plugin.sns.util.SnsScanCodeUtils");
            }
        }
        q84Var.W = jx5Var;
        q84Var.f408127x0 = mw5Var;
        q84Var.f408103h = i17;
        q84Var.f408106m = i18;
        q84Var.f408133z1 = m61Var;
        if (t84Var == null || t84Var.F == null) {
            q84Var.f408102g = s(str2);
            q84Var.f408104i = s(str3);
            q84Var.f408109p = s84Var;
            q84Var.F = rj.k.g(str2 == null ? "".getBytes() : str2.getBytes());
        } else {
            j84 j84Var = t84Var.f410556g;
            q84Var.f408102g = j84Var.f402165d;
            q84Var.f408109p = j84Var.f402168g;
            q84Var.f408104i = ((j84) t84Var.f410558i.getFirst()).f402165d;
            j84 j84Var2 = t84Var.F;
            q84Var.f408130y0 = j84Var2.f402165d;
            q84Var.f408117s1 = j84Var2.f402168g;
            q84Var.f408115r1 = j84Var2.f402167f;
            j84 j84Var3 = t84Var.G;
            if (j84Var3 != null) {
                q84Var.f408119t1 = j84Var3.f402165d;
                q84Var.f408131y1 = j84Var3.f402168g;
                q84Var.f408128x1 = j84Var3.f402167f;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getMediaObj", "com.tencent.mm.modelsns.TimeLineHelper");
        return q84Var;
    }

    public static q84 g(String str, int i16, String str2, String str3, int i17, int i18, String str4) {
        SnsMethodCalculate.markStartTimeMs("getMediaObj", "com.tencent.mm.modelsns.TimeLineHelper");
        q84 q84Var = new q84();
        q84Var.f408099d = str;
        q84Var.f408100e = i16;
        q84Var.f408102g = str2;
        q84Var.f408104i = str3;
        q84Var.f408103h = i17;
        q84Var.f408106m = i18;
        q84Var.f408101f = str4;
        s84 s84Var = new s84();
        s84Var.f409682e = 0.0f;
        s84Var.f409681d = 0.0f;
        s84Var.f409683f = 0.0f;
        q84Var.f408109p = s84Var;
        q84Var.F = rj.k.g(str2 == null ? "".getBytes() : str2.getBytes());
        SnsMethodCalculate.markEndTimeMs("getMediaObj", "com.tencent.mm.modelsns.TimeLineHelper");
        return q84Var;
    }

    public static TimeLineObject h() {
        SnsMethodCalculate.markStartTimeMs("getNewTimeLine", "com.tencent.mm.modelsns.TimeLineHelper");
        TimeLineObject timeLineObject = new TimeLineObject();
        r50 r50Var = new r50();
        timeLineObject.AppInfo = new d8();
        timeLineObject.ContentObj = r50Var;
        timeLineObject.Privated = 0;
        timeLineObject.CreateTime = 0;
        timeLineObject.Id = "";
        i24 i24Var = new i24();
        i24Var.f401271e = 0.0f;
        i24Var.f401270d = 0.0f;
        timeLineObject.Location = i24Var;
        timeLineObject.canvasInfo = "";
        timeLineObject.weappInfo = new ev6();
        timeLineObject.videoTemplate = null;
        SnsMethodCalculate.markEndTimeMs("getNewTimeLine", "com.tencent.mm.modelsns.TimeLineHelper");
        return timeLineObject;
    }

    public static Pair i(Context context) {
        SnsMethodCalculate.markStartTimeMs("getTimelineLiveSize", "com.tencent.mm.modelsns.TimeLineHelper");
        float fD = com.tencent.mm.sdk.platformtools.j.d(context, 225.0f);
        Pair pairCreate = Pair.create(Integer.valueOf((int) ((3.0f * fD) / 4.0f)), Integer.valueOf((int) fD));
        SnsMethodCalculate.markEndTimeMs("getTimelineLiveSize", "com.tencent.mm.modelsns.TimeLineHelper");
        return pairCreate;
    }

    public static Pair j(int i16, int i17, Context context, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getTimelineSightSize", "com.tencent.mm.modelsns.TimeLineHelper");
        if (i16 <= 0) {
            i16 = km.f31538e;
        }
        if (i17 <= 0) {
            i17 = 240;
        }
        if (context == null) {
            m2.e("MicroMsg.TimeLineHelper", "the context is null", null);
            Pair pairCreate = Pair.create(Integer.valueOf(i16), Integer.valueOf(i17));
            SnsMethodCalculate.markEndTimeMs("getTimelineSightSize", "com.tencent.mm.modelsns.TimeLineHelper");
            return pairCreate;
        }
        int iMin = ((context.getResources().getDisplayMetrics() != null ? (int) Math.min(r3.widthPixels * 0.63f, r3.heightPixels * 0.63f) : i16) >> 5) << 5;
        if (i16 < i17) {
            iMin = Math.min(com.tencent.mm.sdk.platformtools.j.d(context, 160.0f), iMin);
        }
        int i18 = (int) (((iMin * 1.0d) * i17) / i16);
        if (!z16) {
            int iB = is4.a.b(context, 225);
            int iB2 = is4.a.b(context, x61.r.CTRL_INDEX);
            if (i18 > iMin || i18 == iMin) {
                iMin = iB2;
                i18 = iB;
            } else {
                i18 = iB2;
                iMin = iB;
            }
        }
        m2.j("MicroMsg.TimeLineHelper", "getTimelineVideoSize: width %d, height %d, expectWidth %d,expectHeight %d, isAd: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(iMin), Integer.valueOf(i18), Boolean.valueOf(z16));
        Pair pairCreate2 = Pair.create(Integer.valueOf(iMin), Integer.valueOf(i18));
        SnsMethodCalculate.markEndTimeMs("getTimelineSightSize", "com.tencent.mm.modelsns.TimeLineHelper");
        return pairCreate2;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair k(com.tencent.mm.protocal.protobuf.TimeLineObject r6, android.content.Context r7, boolean r8) {
        /*
            java.lang.String r0 = "getTimelineSightSize"
            java.lang.String r1 = "com.tencent.mm.modelsns.TimeLineHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r2 = 0
            if (r6 == 0) goto L38
            wq4.r50 r3 = r6.ContentObj
            if (r3 == 0) goto L38
            java.util.LinkedList r3 = r3.f408750h
            if (r3 == 0) goto L38
            int r3 = r3.size()
            if (r3 <= 0) goto L38
            wq4.r50 r6 = r6.ContentObj
            java.util.LinkedList r6 = r6.f408750h
            java.lang.Object r6 = r6.get(r2)
            wq4.q84 r6 = (wq4.q84) r6
            if (r6 == 0) goto L38
            wq4.s84 r6 = r6.f408109p
            if (r6 == 0) goto L38
            float r3 = r6.f409681d
            r4 = 0
            int r5 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r5 <= 0) goto L38
            float r6 = r6.f409682e
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 <= 0) goto L38
            int r2 = (int) r3
            int r6 = (int) r6
            goto L39
        L38:
            r6 = r2
        L39:
            android.util.Pair r6 = j(r2, r6, r7, r8)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: tv0.y.k(com.tencent.mm.protocal.protobuf.TimeLineObject, android.content.Context, boolean):android.util.Pair");
    }

    public static Pair l(int i16, int i17, Context context) {
        double d16;
        double d17;
        SnsMethodCalculate.markStartTimeMs("getTimelineSinglePhotoSize", "com.tencent.mm.modelsns.TimeLineHelper");
        int iD = com.tencent.mm.sdk.platformtools.j.d(context, 160.0f);
        int iD2 = com.tencent.mm.sdk.platformtools.j.d(context, 200.0f);
        int iD3 = com.tencent.mm.sdk.platformtools.j.d(context, 44.0f);
        double d18 = i16;
        double d19 = i17;
        if (d18 <= 0.0d || d19 <= 0.0d) {
            d16 = iD;
            d17 = d16;
        } else {
            d17 = iD2;
            double dMin = Math.min(d17 / d18, d17 / d19);
            d16 = d18 * dMin;
            double d26 = d19 * dMin;
            double d27 = iD3;
            if (d16 < d27) {
                double d28 = (d27 * 1.0d) / d16;
                d16 *= d28;
                d26 *= d28;
            }
            if (d26 < d27) {
                double d29 = (d27 * 1.0d) / d26;
                d16 *= d29;
                d26 *= d29;
            }
            if (d16 > d17) {
                d16 = d17;
            }
            if (d26 <= d17) {
                d17 = d26;
            }
        }
        if (d16 < 1.0d) {
            d16 = 1.0d;
        }
        Pair pairCreate = Pair.create(Integer.valueOf((int) d16), Integer.valueOf((int) (d17 >= 1.0d ? d17 : 1.0d)));
        SnsMethodCalculate.markEndTimeMs("getTimelineSinglePhotoSize", "com.tencent.mm.modelsns.TimeLineHelper");
        return pairCreate;
    }

    public static Pair m(Context context) {
        SnsMethodCalculate.markStartTimeMs("getTimelineVerticalSightAdSize", "com.tencent.mm.modelsns.TimeLineHelper");
        Pair pairCreate = Pair.create(Integer.valueOf(is4.a.b(context, 127)), Integer.valueOf(is4.a.b(context, 225)));
        SnsMethodCalculate.markEndTimeMs("getTimelineVerticalSightAdSize", "com.tencent.mm.modelsns.TimeLineHelper");
        return pairCreate;
    }

    public static e8 n(String str) {
        SnsMethodCalculate.markStartTimeMs("parseAppJumpWording", "com.tencent.mm.modelsns.TimeLineHelper");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("parseAppJumpWording", "com.tencent.mm.modelsns.TimeLineHelper");
            return null;
        }
        Map mapC = da.c("<root>" + t(str) + "</root>", "root", null);
        if (mapC == null) {
            SnsMethodCalculate.markEndTimeMs("parseAppJumpWording", "com.tencent.mm.modelsns.TimeLineHelper");
            return null;
        }
        e8 e8Var = new e8();
        e8Var.f398005d = s((String) mapC.get(".root.en"));
        e8Var.f398006e = s((String) mapC.get(".root.zh-CN"));
        e8Var.f398007f = s((String) mapC.get(".root.zh-TW"));
        SnsMethodCalculate.markEndTimeMs("parseAppJumpWording", "com.tencent.mm.modelsns.TimeLineHelper");
        return e8Var;
    }

    public static float o(String str) {
        SnsMethodCalculate.markStartTimeMs("parserFloat", "com.tencent.mm.modelsns.TimeLineHelper");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("parserFloat", "com.tencent.mm.modelsns.TimeLineHelper");
            return 0.0f;
        }
        float fK = x8.K(str, 0.0f);
        SnsMethodCalculate.markEndTimeMs("parserFloat", "com.tencent.mm.modelsns.TimeLineHelper");
        return fK;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x08ad  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x08b2  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0cce  */
    /* JADX WARN: Type inference failed for: r10v171 */
    /* JADX WARN: Type inference failed for: r10v174 */
    /* JADX WARN: Type inference failed for: r10v177 */
    /* JADX WARN: Type inference failed for: r10v180 */
    /* JADX WARN: Type inference failed for: r10v185 */
    /* JADX WARN: Type inference failed for: r10v190 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23, types: [wq4.a96] */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31, types: [wq4.vm2] */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37, types: [wq4.xd0] */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r10v41, types: [wq4.sv5] */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [wq4.um2] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [wq4.rh4] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [wq4.m52] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15, types: [wq4.gd] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20, types: [wq4.s12] */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26, types: [wq4.om2] */
    /* JADX WARN: Type inference failed for: r9v3, types: [wq4.l94] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [wq4.wm2] */
    /* JADX WARN: Type inference failed for: r9v76 */
    /* JADX WARN: Type inference failed for: r9v79 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v82 */
    /* JADX WARN: Type inference failed for: r9v85 */
    /* JADX WARN: Type inference failed for: r9v88 */
    /* JADX WARN: Type inference failed for: r9v9, types: [wq4.nm2] */
    /* JADX WARN: Type inference failed for: r9v91 */
    /* JADX WARN: Type inference failed for: r9v94 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mm.protocal.protobuf.TimeLineObject p(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 3304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tv0.y.p(java.lang.String):com.tencent.mm.protocal.protobuf.TimeLineObject");
    }

    public static int q(String str) {
        SnsMethodCalculate.markStartTimeMs("parserInt", "com.tencent.mm.modelsns.TimeLineHelper");
        int iO = x8.O(str, 0);
        SnsMethodCalculate.markEndTimeMs("parserInt", "com.tencent.mm.modelsns.TimeLineHelper");
        return iO;
    }

    public static long r(String str) {
        SnsMethodCalculate.markStartTimeMs("parserLong", "com.tencent.mm.modelsns.TimeLineHelper");
        long jU = x8.U(str, 0L);
        SnsMethodCalculate.markEndTimeMs("parserLong", "com.tencent.mm.modelsns.TimeLineHelper");
        return jU;
    }

    public static String s(String str) {
        SnsMethodCalculate.markStartTimeMs("parserString", "com.tencent.mm.modelsns.TimeLineHelper");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("parserString", "com.tencent.mm.modelsns.TimeLineHelper");
            return "";
        }
        SnsMethodCalculate.markEndTimeMs("parserString", "com.tencent.mm.modelsns.TimeLineHelper");
        return str;
    }

    public static String t(String str) {
        SnsMethodCalculate.markStartTimeMs("unescapeXML", "com.tencent.mm.modelsns.TimeLineHelper");
        StringBuilder sb6 = new StringBuilder(str.length());
        int length = str.length();
        int i16 = 0;
        while (i16 < length) {
            char cCharAt = str.charAt(i16);
            if (cCharAt != '&') {
                sb6.append(cCharAt);
                i16++;
            } else if (str.startsWith("&amp;", i16)) {
                sb6.append('&');
                i16 += 5;
            } else {
                if (str.startsWith("&apos;", i16)) {
                    sb6.append('\'');
                } else if (str.startsWith("&quot;", i16)) {
                    sb6.append('\"');
                } else {
                    if (str.startsWith("&lt;", i16)) {
                        sb6.append('<');
                    } else if (str.startsWith("&gt;", i16)) {
                        sb6.append('>');
                    }
                    i16 += 4;
                }
                i16 += 6;
            }
        }
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("unescapeXML", "com.tencent.mm.modelsns.TimeLineHelper");
        return string;
    }

    public static String u(String str) {
        SnsMethodCalculate.markStartTimeMs("unescapeXMLSafe", "com.tencent.mm.modelsns.TimeLineHelper");
        StringBuilder sb6 = new StringBuilder(str.length());
        int length = str.length();
        int i16 = 0;
        while (i16 < length) {
            char cCharAt = str.charAt(i16);
            if (cCharAt != '&') {
                sb6.append(cCharAt);
            } else if (str.startsWith("&amp;", i16)) {
                sb6.append('&');
                i16 += 5;
            } else {
                if (str.startsWith("&apos;", i16)) {
                    sb6.append('\'');
                } else if (str.startsWith("&quot;", i16)) {
                    sb6.append('\"');
                } else {
                    if (str.startsWith("&lt;", i16)) {
                        sb6.append('<');
                    } else if (str.startsWith("&gt;", i16)) {
                        sb6.append('>');
                    } else {
                        sb6.append(cCharAt);
                    }
                    i16 += 4;
                }
                i16 += 6;
            }
            i16++;
        }
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("unescapeXMLSafe", "com.tencent.mm.modelsns.TimeLineHelper");
        return string;
    }
}
