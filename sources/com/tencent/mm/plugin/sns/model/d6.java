package com.tencent.mm.plugin.sns.model;

import android.content.Intent;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Vibrator;
import android.util.Size;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.events.SnsTimelineRefreshEvent;
import com.tencent.mm.plugin.sns.storage.ADInfo;
import com.tencent.mm.plugin.sns.storage.AdSnsInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wq4.af0;
import wq4.kc5;
import wq4.lv5;
import wq4.mv5;
import wq4.nh5;
import wq4.tv5;
import wq4.uu5;
import wq4.vu5;

/* loaded from: classes4.dex */
public class d6 implements com.tencent.mm.modelbase.u0, cw3.j0 {

    /* renamed from: r */
    public static int f154363r = -1;

    /* renamed from: d */
    public final Map f154364d = new HashMap();

    /* renamed from: e */
    public final Map f154365e = new HashMap();

    /* renamed from: f */
    public final Map f154366f = new HashMap();

    /* renamed from: g */
    public final Map f154367g = new HashMap();

    /* renamed from: h */
    public int f154368h = 0;

    /* renamed from: i */
    public long f154369i = 0;

    /* renamed from: m */
    public long f154370m = 0;

    /* renamed from: n */
    public final Map f154371n = new HashMap();

    /* renamed from: o */
    public final LinkedList f154372o = new LinkedList();

    /* renamed from: p */
    public final Map f154373p = new HashMap();

    /* renamed from: q */
    public final c7 f154374q;

    public d6() {
        new HashMap();
        this.f154374q = new c7();
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0055, code lost:
    
        r3.LikeUserList.remove(r5);
        r3.LikeCount--;
        r1.field_attrBuf = r3.toByteArray();
        com.tencent.mm.plugin.sns.storage.g1.c(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.d6.a(java.lang.String):void");
    }

    public static void d(uu5 uu5Var, ny3.a aVar) {
        SnsMethodCalculate.markStartTimeMs("dealCommentContentData", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        int iA = aVar != null ? aVar.a() : 0;
        uu5Var.f411985z = iA;
        if (iA == 1 && aVar.b() != null) {
            IEmojiInfo iEmojiInfoB = aVar.b();
            SnsMethodCalculate.markStartTimeMs("getEmojiSize", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
            Size size = aVar.f315494b;
            SnsMethodCalculate.markEndTimeMs("getEmojiSize", "com.tencent.mm.plugin.sns.ui.comment.emoticon.data.SnsCmtPostContentData");
            tv5 tv5Var = new tv5();
            tv5Var.f411099d = iEmojiInfoB.getMd5();
            tv5Var.f411101f = size.getWidth();
            tv5Var.f411102g = size.getHeight();
            tv5Var.f411103h = iEmojiInfoB.getSize();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsService", "dealCommentData >> emojiMd5: %s, width: %d, height: %d size: %d", tv5Var.f411099d, Integer.valueOf(tv5Var.f411101f), Integer.valueOf(tv5Var.f411102g), Integer.valueOf(tv5Var.f411103h));
            nh5 nh5Var = new nh5();
            ((com.tencent.mm.feature.emoji.f4) ((com.tencent.mm.feature.emoji.api.t6) bv4.n0.c(com.tencent.mm.feature.emoji.api.t6.class))).getClass();
            af0 af0Var = new af0();
            af0Var.f394713d = ru1.m.c(iEmojiInfoB.getMd5(), af0Var.f394713d);
            af0Var.f394714e = ru1.m.c(iEmojiInfoB.k0(), af0Var.f394714e);
            af0Var.f394715f = ru1.m.c(iEmojiInfoB.M(), af0Var.f394715f);
            af0Var.f394716g = ru1.m.c(iEmojiInfoB.j1(), af0Var.f394716g);
            af0Var.f394717h = ru1.m.c(iEmojiInfoB.O1(), af0Var.f394717h);
            af0Var.f394718i = ru1.m.c(iEmojiInfoB.getAesKey(), af0Var.f394718i);
            af0Var.f394719m = ru1.m.c(iEmojiInfoB.getGroupId(), af0Var.f394719m);
            af0Var.f394720n = ru1.m.c(iEmojiInfoB.d0(), af0Var.f394720n);
            af0Var.f394721o = ru1.m.c(iEmojiInfoB.n1(), af0Var.f394721o);
            af0Var.f394722p = ru1.m.c(iEmojiInfoB.Q(), af0Var.f394722p);
            af0Var.f394723q = ru1.m.c(iEmojiInfoB.Q(), af0Var.f394723q);
            af0Var.f394724r = ru1.m.c(iEmojiInfoB.j0(), af0Var.f394724r);
            af0Var.f394725s = ru1.m.c(iEmojiInfoB.I1(), af0Var.f394725s);
            af0Var.f394727u = ru1.m.c(iEmojiInfoB.Q1(), af0Var.f394727u);
            af0Var.f394726t = ru1.m.c(iEmojiInfoB.r0(), af0Var.f394726t);
            af0Var.A = ru1.m.c(iEmojiInfoB.F1(), af0Var.A);
            byte[] byteArray = af0Var.toByteArray();
            com.tencent.mm.protobuf.g gVar = byteArray == null ? null : new com.tencent.mm.protobuf.g(byteArray, 0, byteArray.length);
            if (gVar != null) {
                nh5Var.d(gVar.f181696a);
                tv5Var.f411100e = nh5Var;
            }
            LinkedList linkedList = new LinkedList();
            uu5Var.f411982w = linkedList;
            linkedList.add(tv5Var);
            uu5Var.f411983x = 1;
        } else if (uu5Var.f411985z == 2) {
            lv5 lv5Var = new lv5();
            lv5Var.f404452d = aVar.c();
            LinkedList linkedList2 = new LinkedList();
            uu5Var.B = linkedList2;
            linkedList2.add(lv5Var);
            uu5Var.A = 1;
        }
        SnsMethodCalculate.markEndTimeMs("dealCommentContentData", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
    }

    public static int k() {
        SnsMethodCalculate.markStartTimeMs("getTimelineControlFlag", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        int i16 = f154363r;
        if (i16 != -1) {
            SnsMethodCalculate.markEndTimeMs("getTimelineControlFlag", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
            return i16;
        }
        Vibrator vibrator = pw3.x0.f331597a;
        SnsMethodCalculate.markStartTimeMs("getSnsFlag", "com.tencent.mm.plugin.sns.data.SnsUtil");
        int i17 = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).getInt("sns_control_flag", 0);
        SnsMethodCalculate.markEndTimeMs("getSnsFlag", "com.tencent.mm.plugin.sns.data.SnsUtil");
        f154363r = i17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsService", "getTimelineControlFlag %d", Integer.valueOf(i17));
        int i18 = f154363r;
        SnsMethodCalculate.markEndTimeMs("getTimelineControlFlag", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        return i18;
    }

    public static void l(com.tencent.mm.plugin.sns.storage.q1 q1Var, String str) throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("sendBlessMsg", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        uu5 uu5Var = new uu5();
        boolean z16 = x8.f182599a;
        uu5Var.f411972m = (int) (System.currentTimeMillis() / 1000);
        uu5Var.f411968f = nt0.w1.m();
        uu5Var.f411966d = nt0.w1.s();
        uu5Var.f411971i = 0;
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        uu5Var.f411969g = nt0.x1.c(str);
        uu5Var.f411967e = str;
        uu5Var.f411970h = 22;
        uu5Var.f411974o = (int) q1Var.field_commentSvrID;
        uu5 uu5Var2 = new uu5();
        uu5Var2.f411966d = "";
        if (!x8.K0("")) {
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            String str2 = uu5Var2.f411966d;
            ((o53.a) u0Var).getClass();
            uu5Var2.f411968f = nt0.x1.c(str2);
        }
        vu5 vu5Var = new vu5();
        vu5Var.f412866d = q1Var.field_snsID;
        vu5Var.f412868f = uu5Var;
        vu5Var.f412869g = uu5Var2;
        String strG = rj.k.g(("" + SystemClock.elapsedRealtime()).getBytes());
        if (l4.Hb().a(strG, vu5Var, 0)) {
            rg0.j1.i();
            rg0.j1.n().f345592b.g(new n2(vu5Var, strG, 0));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsService", "can not add bless Comment", null);
        }
        SnsMethodCalculate.markEndTimeMs("sendBlessMsg", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
    }

    public static mv5 m(SnsInfo snsInfo, int i16, String str, long j16, String str2, boolean z16, int i17) throws NoSuchAlgorithmException {
        String str3;
        SnsMethodCalculate.markStartTimeMs("sendComment", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        uu5 uu5Var = new uu5();
        uu5Var.f411973n = str;
        boolean z17 = x8.f182599a;
        uu5Var.f411972m = (int) (System.currentTimeMillis() / 1000);
        uu5Var.f411968f = nt0.w1.m();
        uu5Var.f411966d = nt0.w1.s();
        uu5Var.f411971i = i17;
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        String userName = snsInfo.getUserName();
        ((o53.a) u0Var).getClass();
        uu5Var.f411969g = nt0.x1.c(userName);
        uu5Var.f411967e = snsInfo.getUserName();
        uu5Var.f411970h = i16;
        if (snsInfo.isSourceExist(32)) {
            uu5Var.f411977r = j16;
        } else {
            uu5Var.f411974o = (int) j16;
        }
        uu5 uu5Var2 = new uu5();
        uu5Var2.f411966d = str2;
        if (!x8.K0(str2)) {
            p53.u0 u0Var2 = (p53.u0) bv4.n0.c(p53.u0.class);
            String str4 = uu5Var2.f411966d;
            ((o53.a) u0Var2).getClass();
            uu5Var2.f411968f = nt0.x1.c(str4);
        }
        vu5 vu5Var = new vu5();
        vu5Var.f412866d = snsInfo.field_snsId;
        vu5Var.f412868f = uu5Var;
        vu5Var.f412869g = uu5Var2;
        if (snsInfo.isAd()) {
            ADInfo adInfo = snsInfo.getAdInfo();
            String str5 = adInfo == null ? "" : adInfo.viewId;
            str3 = adInfo == null ? "" : adInfo.uxInfo;
            int i18 = uu5Var.f411970h;
            if (i18 == 7) {
                ((rq3.p) ((cw3.b0) bv4.n0.c(cw3.b0.class))).fa(11855, snsInfo.getAdRecSrc(), 1, str5, Integer.valueOf(snsInfo.getAdRecSrc()));
            } else if (i18 == 8) {
                ((rq3.p) ((cw3.b0) bv4.n0.c(cw3.b0.class))).fa(11855, snsInfo.getAdRecSrc(), 2, str5, Integer.valueOf(snsInfo.getAdRecSrc()));
            }
        } else {
            str3 = "";
        }
        String strG = rj.k.g(("" + SystemClock.elapsedRealtime()).getBytes());
        if (snsInfo.isSourceExist(32)) {
            strG = "_AD_TAG_" + strG;
        }
        if (!l4.Hb().b(strG, vu5Var, str3, i17)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsService", "can not add Comment", null);
        } else if (i4.o(strG)) {
            rg0.j1.i();
            rg0.j1.n().f345592b.g(new i2(vu5Var, strG, str3, 0));
        } else {
            rg0.j1.i();
            rg0.j1.n().f345592b.g(new n2(vu5Var, strG, i17));
        }
        if (!z16) {
            SnsMethodCalculate.markEndTimeMs("sendComment", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
            return null;
        }
        mv5 mv5Var = new mv5();
        mv5Var.f405209i = uu5Var.f411972m;
        mv5Var.f405207g = uu5Var.f411970h;
        mv5Var.f405206f = uu5Var.f411971i;
        mv5Var.f405204d = uu5Var.f411966d;
        mv5Var.f405205e = uu5Var.f411968f;
        mv5Var.f405208h = uu5Var.f411973n;
        mv5Var.f405217t = uu5Var.f411980u;
        if (snsInfo.isSourceExist(32)) {
            mv5Var.f405214q = j16;
        } else {
            mv5Var.f405211n = (int) j16;
        }
        mv5Var.f405212o = str2;
        SnsMethodCalculate.markEndTimeMs("sendComment", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        return mv5Var;
    }

    public static mv5 n(SnsInfo snsInfo, int i16, ny3.a aVar, int i17) throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("sendComment", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        SnsMethodCalculate.markStartTimeMs("sendComment", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        mv5 mv5VarO = o(snsInfo, i16, aVar, null, false, 0, i17);
        SnsMethodCalculate.markEndTimeMs("sendComment", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        SnsMethodCalculate.markEndTimeMs("sendComment", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        return mv5VarO;
    }

    public static mv5 o(SnsInfo snsInfo, int i16, ny3.a aVar, mv5 mv5Var, boolean z16, int i17, int i18) throws NoSuchAlgorithmException {
        long j16;
        String str;
        int i19;
        mv5 mv5Var2;
        mv5 mv5Var3;
        ADInfo adInfo;
        int i26;
        SnsMethodCalculate.markStartTimeMs("sendComment", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        uu5 uu5Var = new uu5();
        uu5Var.f411973n = aVar != null ? aVar.d() : "";
        boolean z17 = x8.f182599a;
        uu5Var.f411972m = (int) (System.currentTimeMillis() / 1000);
        uu5Var.f411968f = nt0.w1.m();
        uu5Var.f411966d = nt0.w1.s();
        uu5Var.f411971i = 0;
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        String userName = snsInfo.getUserName();
        ((o53.a) u0Var).getClass();
        uu5Var.f411969g = nt0.x1.c(userName);
        uu5Var.f411967e = snsInfo.getUserName();
        uu5Var.f411970h = i16;
        uu5Var.f411980u = i17;
        if (snsInfo.isSourceExist(32)) {
            uu5Var.f411977r = mv5Var == null ? 0L : mv5Var.f405215r;
        } else {
            uu5Var.f411974o = mv5Var == null ? 0 : mv5Var.f405210m;
        }
        d(uu5Var, aVar);
        uu5 uu5Var2 = new uu5();
        String str2 = mv5Var == null ? "" : mv5Var.f405204d;
        uu5Var2.f411966d = str2;
        if (!x8.K0(str2)) {
            p53.u0 u0Var2 = (p53.u0) bv4.n0.c(p53.u0.class);
            String str3 = uu5Var2.f411966d;
            ((o53.a) u0Var2).getClass();
            uu5Var2.f411968f = nt0.x1.c(str3);
        }
        vu5 vu5Var = new vu5();
        vu5Var.f412866d = snsInfo.field_snsId;
        vu5Var.f412868f = uu5Var;
        vu5Var.f412869g = uu5Var2;
        if (snsInfo.isAd()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsService", "sendComment, sourceScene=" + i18 + ", type=" + i16 + ", flag=" + i17, null);
            if (i18 == 2) {
                adInfo = snsInfo.getAtAdInfo();
                i26 = 1;
            } else {
                adInfo = snsInfo.getAdInfo();
                i26 = 0;
            }
            String str4 = adInfo == null ? "" : adInfo.viewId;
            str = adInfo == null ? "" : adInfo.uxInfo;
            int i27 = uu5Var.f411970h;
            if (i27 == 7) {
                ((rq3.p) ((cw3.b0) bv4.n0.c(cw3.b0.class))).fa(11855, snsInfo.getAdRecSrc(), 1, str4, Integer.valueOf(snsInfo.getAdRecSrc()));
            } else if (i27 == 8) {
                ((rq3.p) ((cw3.b0) bv4.n0.c(cw3.b0.class))).fa(11855, snsInfo.getAdRecSrc(), 2, str4, Integer.valueOf(snsInfo.getAdRecSrc()));
            }
            AdSnsInfo adSnsInfo = snsInfo.getAdSnsInfo();
            if (adSnsInfo == null) {
                j16 = 0;
                i19 = i26;
            } else {
                if (adSnsInfo.field_firstControlTime == 0) {
                    adSnsInfo.field_firstControlTime = uu5Var.f411972m;
                    l4.Ba().g1(adSnsInfo.field_snsId, adSnsInfo);
                }
                wq4.i3 remindInfoGroup = adSnsInfo.getRemindInfoGroup();
                if (i18 == 2) {
                    if (remindInfoGroup != null) {
                        uu5 uu5Var3 = vu5Var.f412868f;
                        kc5 kc5Var = remindInfoGroup.f401304e;
                        uu5Var3.f411981v = kc5Var;
                        if (kc5Var != null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsService", "atFriend remindInfo aid64 %d, aid %d", Long.valueOf(kc5Var.f403040i), Integer.valueOf(remindInfoGroup.f401304e.f403035d));
                            kc5 kc5Var2 = remindInfoGroup.f401304e;
                            if (kc5Var2.f403040i == 0 && kc5Var2.f403035d == 0) {
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(j61.h0.CTRL_INDEX, 9);
                            }
                        } else {
                            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(j61.h0.CTRL_INDEX, 7);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsService", "remindInfo is null!", null);
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsService", "remindInfo group is null!", null);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(j61.h0.CTRL_INDEX, 5);
                    }
                } else if (com.tencent.mm.plugin.sns.ui.widget.q2.g(i17, 8)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsService", "sendAtFriend", null);
                    if (remindInfoGroup != null) {
                        kc5 kc5Var3 = remindInfoGroup.f401303d;
                        if (kc5Var3 != null) {
                            vu5Var.f412868f.f411981v = kc5Var3;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsService", "timeline remindInfo aid64 %d, aid %d", Long.valueOf(kc5Var3.f403040i), Integer.valueOf(remindInfoGroup.f401303d.f403035d));
                            kc5 kc5Var4 = remindInfoGroup.f401303d;
                            if (kc5Var4.f403040i == 0 && kc5Var4.f403035d == 0) {
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(j61.h0.CTRL_INDEX, 8);
                            }
                        } else {
                            kc5 kc5Var5 = remindInfoGroup.f401304e;
                            if (kc5Var5 != null) {
                                vu5Var.f412868f.f411981v = kc5Var5;
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsService", "atFriend remindInfo aid64 %d, aid %d", Long.valueOf(kc5Var5.f403040i), Integer.valueOf(remindInfoGroup.f401304e.f403035d));
                                kc5 kc5Var6 = remindInfoGroup.f401304e;
                                j16 = 0;
                                if (kc5Var6.f403040i == 0 && kc5Var6.f403035d == 0) {
                                    com.tencent.mm.plugin.report.service.g0.INSTANCE.y(j61.h0.CTRL_INDEX, 8);
                                }
                            } else {
                                j16 = 0;
                                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(j61.h0.CTRL_INDEX, 6);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsService", "remindInfo is null!", null);
                            }
                        }
                    } else {
                        j16 = 0;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsService", "remindInfo group is null!", null);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(j61.h0.CTRL_INDEX, 5);
                    }
                    i19 = i26;
                }
                j16 = 0;
                i19 = i26;
            }
        } else {
            j16 = 0;
            str = "";
            i19 = 0;
        }
        String strG = rj.k.g(("" + SystemClock.elapsedRealtime()).getBytes());
        if (snsInfo.isSourceExist(32)) {
            strG = "_AD_TAG_" + strG;
        }
        if (l4.Hb().a(strG, vu5Var, i18)) {
            if (i4.o(strG)) {
                rg0.j1.i();
                rg0.j1.n().f345592b.g(new i2(vu5Var, strG, str, i19));
            } else {
                rg0.j1.i();
                rg0.j1.n().f345592b.g(new n2(vu5Var, strG, i18));
            }
            mv5Var2 = null;
        } else {
            mv5Var2 = null;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsService", "can not add Comment", null);
        }
        if (!z16) {
            SnsMethodCalculate.markEndTimeMs("sendComment", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
            return mv5Var2;
        }
        mv5 mv5Var4 = new mv5();
        mv5Var4.f405209i = uu5Var.f411972m;
        mv5Var4.f405207g = uu5Var.f411970h;
        mv5Var4.f405206f = uu5Var.f411971i;
        mv5Var4.f405204d = uu5Var.f411966d;
        mv5Var4.f405205e = uu5Var.f411968f;
        mv5Var4.f405208h = uu5Var.f411973n;
        mv5Var4.f405217t = uu5Var.f411980u;
        mv5Var4.f405222y = uu5Var.f411985z;
        mv5Var4.f405218u = uu5Var.f411982w;
        mv5Var4.f405219v = uu5Var.f411983x;
        mv5Var4.A = uu5Var.B;
        mv5Var4.f405223z = uu5Var.A;
        if (snsInfo.isSourceExist(32)) {
            mv5Var3 = mv5Var;
            mv5Var4.f405214q = mv5Var3 == null ? j16 : mv5Var3.f405215r;
        } else {
            mv5Var3 = mv5Var;
            mv5Var4.f405211n = mv5Var3 == null ? 0 : mv5Var3.f405210m;
        }
        mv5Var4.f405212o = mv5Var3 != null ? mv5Var3.f405204d : "";
        SnsMethodCalculate.markEndTimeMs("sendComment", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        return mv5Var4;
    }

    public static void p(String str, int i16, ny3.a aVar, SnsInfo snsInfo, int i17) throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("sendCommentToStranger", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        if (i16 != 3 && i16 != 5) {
            SnsMethodCalculate.markEndTimeMs("sendCommentToStranger", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
            return;
        }
        uu5 uu5Var = new uu5();
        uu5Var.f411973n = aVar == null ? "" : aVar.d();
        uu5Var.f411972m = (int) (System.currentTimeMillis() / 1000);
        uu5Var.f411968f = nt0.w1.m();
        uu5Var.f411966d = nt0.w1.s();
        uu5Var.f411971i = i17;
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        uu5Var.f411969g = nt0.x1.c(str);
        uu5Var.f411967e = str;
        uu5Var.f411970h = i16;
        d(uu5Var, aVar);
        vu5 vu5Var = new vu5();
        vu5Var.f412866d = snsInfo.field_snsId;
        vu5Var.f412868f = uu5Var;
        vu5Var.f412869g = new uu5();
        StringBuilder sb6 = new StringBuilder("");
        boolean z16 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime());
        String strG = rj.k.g(sb6.toString().getBytes());
        long j16 = snsInfo.field_snsId;
        SnsMethodCalculate.markStartTimeMs("insertCommentStg", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        try {
            com.tencent.mm.plugin.sns.storage.q1 q1Var = new com.tencent.mm.plugin.sns.storage.q1();
            q1Var.field_talker = str;
            q1Var.field_snsID = j16;
            q1Var.field_createTime = (int) (System.currentTimeMillis() / 1000);
            q1Var.field_curActionBuf = uu5Var.toByteArray();
            q1Var.field_type = i16;
            q1Var.field_isSend = true;
            q1Var.field_isRead = (short) 1;
            q1Var.field_msgRelevanceType = com.tencent.mm.plugin.sns.ui.widget.q2.f(uu5Var, null);
            l4.Qb().insert(q1Var);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsService", e16, "", new Object[0]);
        }
        SnsMethodCalculate.markEndTimeMs("insertCommentStg", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        l4.Hb().a(strG, vu5Var, i17);
        SnsMethodCalculate.markEndTimeMs("sendCommentToStranger", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
    }

    public static mv5 q(SnsInfo snsInfo, int i16, ny3.a aVar, mv5 mv5Var, int i17, int i18) throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("sendCommentWithFlag", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        mv5 mv5VarR = r(snsInfo, i16, aVar, mv5Var, false, i17, i18);
        SnsMethodCalculate.markEndTimeMs("sendCommentWithFlag", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        return mv5VarR;
    }

    public static mv5 r(SnsInfo snsInfo, int i16, ny3.a aVar, mv5 mv5Var, boolean z16, int i17, int i18) throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("sendCommentWithFlag", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        mv5 mv5VarO = o(snsInfo, i16, aVar, mv5Var, z16, i17, i18);
        SnsMethodCalculate.markEndTimeMs("sendCommentWithFlag", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        return mv5VarO;
    }

    public void b(String str) {
        SnsMethodCalculate.markStartTimeMs("cleanGalleryItem", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        ((HashMap) this.f154373p).remove(str);
        SnsMethodCalculate.markEndTimeMs("cleanGalleryItem", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
    }

    public boolean c(cw3.i0 i0Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("closeServer", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        ((HashMap) this.f154371n).remove(i0Var);
        if ((i16 == 2 || i16 == 10 || i16 == 11) && this.f154372o.size() > 0) {
            this.f154372o.removeLast();
        }
        if (((HashMap) this.f154371n).isEmpty()) {
            rg0.j1.i();
            rg0.j1.n().f345592b.s(211, this);
            rg0.j1.i();
            rg0.j1.n().f345592b.s(212, this);
            rg0.j1.i();
            rg0.j1.n().f345592b.s(5203, this);
            Map map = f6.f154405a;
            synchronized (f6.class) {
                SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.model.SnsPathHelper");
                ((HashMap) f6.f154405a).clear();
                SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.model.SnsPathHelper");
            }
            SnsInfo.release();
            new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).postDelayed(new x5(this), 5000L);
            int i17 = s5.f154916d;
            SnsMethodCalculate.markStartTimeMs("cleanCacheObj", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            Map map2 = s5.f154918f;
            if (map2 != null) {
                ((ConcurrentHashMap) map2).clear();
            }
            SnsMethodCalculate.markEndTimeMs("cleanCacheObj", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsService", "close finish", null);
        }
        SnsMethodCalculate.markEndTimeMs("closeServer", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        return true;
    }

    public void e(int i16, String str, boolean z16, boolean z17, int i17) {
        SnsMethodCalculate.markStartTimeMs("doFpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        if (yy0.o1.f440456f) {
            SnsMethodCalculate.markEndTimeMs("doFpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
            return;
        }
        boolean zD4 = com.tencent.mm.storage.d3.d4(str);
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.SnsService", "doFpList type: %s, objectId: %s", Integer.valueOf(i16), str);
        SnsTimelineRefreshEvent snsTimelineRefreshEvent = new SnsTimelineRefreshEvent();
        snsTimelineRefreshEvent.f52183g.f214604a = 1;
        snsTimelineRefreshEvent.e();
        if (i16 == 2) {
            if (zD4) {
                l4.xd().post(new z5(this, str, z17, i17, i16));
            } else {
                l4.xd().post(new y5(this, str, z17, i17, i16));
            }
        } else if (i16 == 1) {
            if (!h3.K("@__weixintimtline")) {
                SnsMethodCalculate.markEndTimeMs("doFpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                return;
            }
            l4.Nc().f154309q = 2;
            l4.Nc().f154317y = l4.ic().m3(0L, 1, true);
            rg0.j1.i();
            rg0.j1.u().d().w(68377, "");
            rg0.j1.i();
            rg0.j1.n().f345592b.g(new h3(0L, 0L, 0));
        } else if (i16 != 3) {
            if (i16 == 4) {
                if (!m2.K("@__classify_timeline")) {
                    SnsMethodCalculate.markEndTimeMs("doFpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                    return;
                } else {
                    rg0.j1.i();
                    rg0.j1.n().f345592b.g(new m2(0L, ""));
                }
            } else if (i16 == 10) {
                if (zD4) {
                    l4.xd().post(new b6(this, str, z17, i17, i16));
                } else {
                    l4.xd().post(new a6(this, str, z17, i17, i16));
                }
            } else if (i16 == 11) {
                l4.xd().post(new c6(this, str, z17, i17, i16));
            }
        }
        SnsMethodCalculate.markEndTimeMs("doFpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
    }

    public boolean f(int i16, String str, boolean z16, boolean z17, int i17) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        SnsMethodCalculate.markStartTimeMs("doNpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        if (yy0.o1.f440456f) {
            SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
            return false;
        }
        synchronized (this.f154364d) {
            try {
                com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.SnsService", "DO NP\u3000NP ~_~ %s type %s timeLastId: %s userLastIds: %s", str, Integer.valueOf(i16), Long.valueOf(this.f154369i), this.f154364d);
            } finally {
                SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
            }
        }
        boolean zD4 = com.tencent.mm.storage.d3.d4(str);
        if (i16 == 2) {
            if (zD4) {
                if (!q3.K(str)) {
                    SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                    return false;
                }
                synchronized (this.f154364d) {
                    try {
                        jLongValue4 = ((HashMap) this.f154364d).containsKey(str) ? ((Long) ((HashMap) this.f154364d).get(str)).longValue() : 0L;
                    } finally {
                    }
                }
                if (jLongValue4 == 0) {
                    q3.P(str);
                    SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                    return false;
                }
                rg0.j1.i();
                rg0.j1.n().f345592b.g(new q3(str, jLongValue4, z17, i17, -1, 0, z17 ? 4 : 8, i16));
            } else {
                if (!n3.K(str)) {
                    SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                    return false;
                }
                synchronized (this.f154364d) {
                    try {
                        jLongValue5 = ((HashMap) this.f154364d).containsKey(str) ? ((Long) ((HashMap) this.f154364d).get(str)).longValue() : 0L;
                    } finally {
                    }
                }
                if (jLongValue5 == 0) {
                    n3.O(str);
                    SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                    return false;
                }
                rg0.j1.i();
                rg0.j1.n().f345592b.g(new n3(str, jLongValue5, z17, i17, -1, 0, z17 ? 4 : 8, i16));
            }
        } else if (i16 == 1) {
            if (!h3.K("@__weixintimtline")) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Improve.DataFlow", "addTimeLineReq error", null);
                SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                return false;
            }
            if (this.f154369i == 0) {
                h3.P("@__weixintimtline");
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Improve.DataFlow", "load more but timeLastId = 0", null);
                SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                return false;
            }
            l4.Nc().f154309q = 2;
            rg0.j1.i();
            rg0.j1.n().f345592b.g(new h3(this.f154369i, 0L, 0));
        } else if (i16 != 3) {
            if (i16 == 4) {
                if (!m2.K("@__classify_timeline")) {
                    SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                    return false;
                }
                if (this.f154369i == 0) {
                    m2.L("@__classify_timeline");
                    SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                    return false;
                }
                rg0.j1.i();
                rg0.j1.n().f345592b.g(new m2(0L, ""));
            } else if (i16 == 10) {
                if (zD4) {
                    if (!q3.K(str)) {
                        SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                        return false;
                    }
                    synchronized (this.f154366f) {
                        try {
                            jLongValue2 = ((HashMap) this.f154366f).containsKey(str) ? ((Long) ((HashMap) this.f154366f).get(str)).longValue() : 0L;
                        } finally {
                            SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                        }
                    }
                    if (jLongValue2 == 0) {
                        q3.P(str);
                        SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                        return false;
                    }
                    rg0.j1.i();
                    rg0.j1.n().f345592b.g(new q3(str, jLongValue2, z17, i17, -1, 1, 64, i16));
                } else {
                    if (!n3.K(str)) {
                        SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                        return false;
                    }
                    synchronized (this.f154366f) {
                        try {
                            jLongValue3 = ((HashMap) this.f154366f).containsKey(str) ? ((Long) ((HashMap) this.f154366f).get(str)).longValue() : 0L;
                        } finally {
                            SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                        }
                    }
                    if (jLongValue3 == 0) {
                        n3.O(str);
                        SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                        return false;
                    }
                    rg0.j1.i();
                    rg0.j1.n().f345592b.g(new n3(str, jLongValue3, z17, i17, -1, 1, 64, i16));
                }
            } else if (i16 == 11) {
                if (!n3.K(str)) {
                    SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                    return false;
                }
                synchronized (this.f154366f) {
                    try {
                        jLongValue = ((HashMap) this.f154366f).containsKey(str) ? ((Long) ((HashMap) this.f154366f).get(str)).longValue() : 0L;
                    } finally {
                        SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                    }
                }
                if (jLongValue == 0) {
                    n3.O(str);
                    SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                    return false;
                }
                rg0.j1.i();
                rg0.j1.n().f345592b.g(new n3(str, jLongValue, z17, i17, -1, 2, 64, i16));
            }
        }
        SnsMethodCalculate.markEndTimeMs("doNpList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        return true;
    }

    public void g(int i16, String str, int i17, boolean z16, long j16, int i18) {
        SnsMethodCalculate.markStartTimeMs("doOtherList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsService", "doOtherList fetchType:%s, type:%s", Integer.valueOf(i17), Integer.valueOf(i16));
        if (i16 == 2) {
            if (!n3.K(str)) {
                SnsMethodCalculate.markEndTimeMs("doOtherList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                return;
            }
            if (i17 == 0) {
                this.f154374q.a(str, z16, i18, j16, i16);
            } else if (i17 == 1) {
                this.f154374q.b(str, z16, i18, j16, i16);
            } else if (i17 == 2) {
                this.f154374q.getClass();
                SnsMethodCalculate.markStartTimeMs("doDownFetch", "com.tencent.mm.plugin.sns.model.SnsUpDownServerHelper");
                rg0.j1.i();
                rg0.j1.n().f345592b.g(new n3(str, s5.f154914b, z16, i18, 2, 0, z16 ? 4 : 8, 2));
                SnsMethodCalculate.markEndTimeMs("doDownFetch", "com.tencent.mm.plugin.sns.model.SnsUpDownServerHelper");
            }
        } else if (i16 == 1) {
            if (!h3.K("@__weixintimtline")) {
                SnsMethodCalculate.markEndTimeMs("doOtherList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                return;
            }
            l4.Nc().f154309q = i17;
            if (i17 == 0) {
                this.f154374q.a(str, z16, i18, j16, i16);
            } else if (i17 == 1) {
                l4.Nc().f154312t = true;
                this.f154374q.b(str, z16, i18, this.f154370m, i16);
            }
        }
        SnsMethodCalculate.markEndTimeMs("doOtherList", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
    }

    public Intent h(Intent intent, String str) {
        SnsMethodCalculate.markStartTimeMs("getIntent", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        intent.putExtra("sns_userName", str);
        LinkedList linkedList = this.f154372o;
        if (linkedList == null || !linkedList.contains(str)) {
            SnsMethodCalculate.markEndTimeMs("getIntent", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
            return intent;
        }
        intent.addFlags(536870912);
        intent.addFlags(67108864);
        SnsMethodCalculate.markEndTimeMs("getIntent", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        return intent;
    }

    public int i() {
        SnsMethodCalculate.markStartTimeMs("getRespCount", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        int iR = this.f154368h;
        if (iR <= 0) {
            iR = pw3.x0.R();
        }
        SnsMethodCalculate.markEndTimeMs("getRespCount", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        return iR;
    }

    public int j(String str) {
        SnsMethodCalculate.markStartTimeMs("getRespCount", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        synchronized (this.f154365e) {
            try {
                if (!((HashMap) this.f154365e).containsKey(str)) {
                    int iR = pw3.x0.R();
                    SnsMethodCalculate.markEndTimeMs("getRespCount", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                    return iR;
                }
                int iIntValue = ((Integer) ((HashMap) this.f154365e).get(str)).intValue();
                if (iIntValue <= 0) {
                    iIntValue = pw3.x0.R();
                }
                SnsMethodCalculate.markEndTimeMs("getRespCount", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                return iIntValue;
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("getRespCount", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                throw th6;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:216:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x013f  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r30, int r31, java.lang.String r32, com.tencent.mm.modelbase.n1 r33) {
        /*
            Method dump skipped, instructions count: 855
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.d6.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    public void s(String str, ArrayList arrayList) {
        SnsMethodCalculate.markStartTimeMs("setGalleryItem", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        ((HashMap) this.f154373p).put(str, arrayList);
        SnsMethodCalculate.markEndTimeMs("setGalleryItem", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
    }

    public void t(long j16) {
        SnsMethodCalculate.markStartTimeMs("setTimeFirstId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.SnsService", "setTimeFirstId %d", Long.valueOf(j16));
        if (j16 == 0) {
            SnsMethodCalculate.markEndTimeMs("setTimeFirstId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        } else {
            this.f154370m = j16;
            SnsMethodCalculate.markEndTimeMs("setTimeFirstId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        }
    }

    public void u(long j16, int i16) {
        SnsMethodCalculate.markStartTimeMs("setTimeLastId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.SnsService", "setTimeLastId %d", Long.valueOf(j16));
        if (i16 > 0) {
            this.f154368h = i16;
            Vibrator vibrator = pw3.x0.f331597a;
            SnsMethodCalculate.markStartTimeMs("putSnsResponeCount", "com.tencent.mm.plugin.sns.data.SnsUtil");
            com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).edit().putInt("sns_respone_count", i16).commit();
            SnsMethodCalculate.markEndTimeMs("putSnsResponeCount", "com.tencent.mm.plugin.sns.data.SnsUtil");
        }
        if (j16 == 0) {
            SnsMethodCalculate.markEndTimeMs("setTimeLastId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        } else {
            this.f154369i = j16;
            SnsMethodCalculate.markEndTimeMs("setTimeLastId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        }
    }

    public void v(String str, long j16, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("setUserLastId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        if (i17 == 10 || i17 == 11) {
            if (i16 > 0) {
                synchronized (this.f154367g) {
                    try {
                        ((HashMap) this.f154367g).put(str, Integer.valueOf(i16));
                    } finally {
                        SnsMethodCalculate.markEndTimeMs("setUserLastId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                    }
                }
            }
            if (j16 == 0) {
                SnsMethodCalculate.markEndTimeMs("setUserLastId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                return;
            }
            synchronized (this.f154366f) {
                try {
                    ((HashMap) this.f154366f).put(str, Long.valueOf(j16));
                } finally {
                    SnsMethodCalculate.markEndTimeMs("setUserLastId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                }
            }
        } else {
            if (i16 > 0) {
                synchronized (this.f154365e) {
                    try {
                        ((HashMap) this.f154365e).put(str, Integer.valueOf(i16));
                    } finally {
                    }
                }
            }
            if (j16 == 0) {
                SnsMethodCalculate.markEndTimeMs("setUserLastId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                return;
            }
            synchronized (this.f154364d) {
                try {
                    ((HashMap) this.f154364d).put(str, Long.valueOf(j16));
                } finally {
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("setUserLastId", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
    }

    public void w(int i16, String str, cw3.i0 i0Var) {
        SnsMethodCalculate.markStartTimeMs("startServer", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsService", "startServer " + i16 + " " + i0Var, null);
        boolean zD4 = com.tencent.mm.storage.d3.d4(str);
        i4 i4VarHb = l4.Hb();
        String strS = nt0.w1.s();
        i4VarHb.getClass();
        SnsMethodCalculate.markStartTimeMs("setSelfName", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        i4VarHb.f154532c = strS;
        SnsMethodCalculate.markEndTimeMs("setSelfName", "com.tencent.mm.plugin.sns.model.SnsAsyncQueueMgr");
        l4.Hb().g();
        l4.Vc().d();
        if (((HashMap) this.f154371n).isEmpty()) {
            if (zD4) {
                rg0.j1.i();
                rg0.j1.n().f345592b.a(5203, this);
            } else {
                rg0.j1.i();
                rg0.j1.n().f345592b.a(211, this);
                rg0.j1.i();
                rg0.j1.n().f345592b.a(212, this);
            }
        }
        if (!((HashMap) this.f154371n).containsKey(i0Var)) {
            if (i16 == 1) {
                ((HashMap) this.f154371n).put(i0Var, "@__weixintimtline");
            } else if (i16 == 2 || i16 == 3 || i16 == 10 || i16 == 11) {
                LinkedList linkedList = new LinkedList();
                for (cw3.i0 i0Var2 : ((HashMap) this.f154371n).keySet()) {
                    if (str.equals((String) ((HashMap) this.f154371n).get(i0Var2))) {
                        linkedList.add(i0Var2);
                    }
                }
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    ((HashMap) this.f154371n).remove((cw3.i0) it.next());
                }
                ((HashMap) this.f154371n).put(i0Var, str);
            } else if (i16 == 4) {
                ((HashMap) this.f154371n).put(i0Var, "@__classify_timeline");
            } else if (i16 == 5) {
                ((HashMap) this.f154371n).put(i0Var, "");
            } else {
                ((HashMap) this.f154371n).put(i0Var, "");
            }
        }
        if (i16 == 1) {
            this.f154369i = 0L;
            this.f154368h = i();
            h3.P("@__weixintimtline");
        } else if (i16 == 2) {
            synchronized (this.f154364d) {
                try {
                    ((HashMap) this.f154364d).put(str, 0L);
                } finally {
                    SnsMethodCalculate.markEndTimeMs("startServer", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                }
            }
            synchronized (this.f154365e) {
                try {
                    if (!((HashMap) this.f154365e).containsKey(str)) {
                        ((HashMap) this.f154365e).put(str, Integer.valueOf(i()));
                    }
                } finally {
                    SnsMethodCalculate.markEndTimeMs("startServer", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
                }
            }
            if (zD4) {
                q3.P(str);
            } else {
                n3.O(str);
            }
            this.f154372o.add(str);
        } else if (i16 == 10 || i16 == 11) {
            synchronized (this.f154366f) {
                try {
                    ((HashMap) this.f154366f).put(str, 0L);
                } finally {
                }
            }
            synchronized (this.f154367g) {
                try {
                    if (!((HashMap) this.f154367g).containsKey(str)) {
                        ((HashMap) this.f154367g).put(str, Integer.valueOf(i()));
                    }
                } finally {
                }
            }
            if (zD4) {
                q3.P(str);
            } else {
                n3.O(str);
            }
            this.f154372o.add(str);
        }
        SnsMethodCalculate.markEndTimeMs("startServer", "com.tencent.mm.plugin.sns.model.SnsLogic$SnsServer");
    }
}
