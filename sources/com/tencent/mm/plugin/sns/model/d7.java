package com.tencent.mm.plugin.sns.model;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.q84;
import wq4.r50;

/* loaded from: classes4.dex */
public abstract class d7 {

    /* renamed from: a */
    public static final com.tencent.mm.sdk.platformtools.u2 f154375a = new com.tencent.mm.sdk.platformtools.u2(10);

    /* renamed from: b */
    public static final boolean f154376b = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_sns_videoinfo_check, true);

    public static boolean a() {
        SnsMethodCalculate.markStartTimeMs("checkCanSnsOnlineVideo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        mu0.r.Ka();
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_SNS_VDIEO_PLAYTYPE_INT_SYNC, -1);
        boolean z16 = true;
        if (iR == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreVideoControl", "checkCanSnsOnlineVideo by local enable", null);
        } else {
            if (iR == 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreVideoControl", "checkCanSnsOnlineVideo by local disable", null);
            } else {
                int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_ONLINE_VIDEO_INT, -1)).intValue();
                mu0.r.da();
                z = iIntValue != 0;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreVideoControl", "check can sns online play video [%b] mmvideoplayer[%b] opcode[%d] abTestFlag[%d]", Boolean.valueOf(z), Boolean.TRUE, Integer.valueOf(iIntValue), 1);
            }
            z16 = z;
        }
        SnsMethodCalculate.markEndTimeMs("checkCanSnsOnlineVideo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return z16;
    }

    public static String b(String str) {
        String strSubstring;
        int iIndexOf;
        SnsMethodCalculate.markStartTimeMs("fileNameToSnsLocalId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "fileNameToSnsLocalId >> fileName: %s", str);
        String str2 = "";
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("fileNameToSnsLocalId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return "";
        }
        int iIndexOf2 = str.indexOf("SNS_");
        if (iIndexOf2 <= -1) {
            SnsMethodCalculate.markEndTimeMs("fileNameToSnsLocalId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return "";
        }
        try {
            strSubstring = str.substring(iIndexOf2 + 4);
            try {
                if (strSubstring.contains("ad_table_")) {
                    int iIndexOf3 = strSubstring.indexOf("ad_table_");
                    if (iIndexOf3 <= -1) {
                        SnsMethodCalculate.markEndTimeMs("fileNameToSnsLocalId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                        return "";
                    }
                    iIndexOf = strSubstring.indexOf("_", iIndexOf3 + 9 + 1);
                } else {
                    int iIndexOf4 = strSubstring.indexOf("sns_table_");
                    if (iIndexOf4 <= -1) {
                        SnsMethodCalculate.markEndTimeMs("fileNameToSnsLocalId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                        return "";
                    }
                    iIndexOf = strSubstring.indexOf("_", iIndexOf4 + 10 + 1);
                }
                if (iIndexOf > 0) {
                    strSubstring = strSubstring.substring(0, iIndexOf);
                }
            } catch (Exception unused) {
                str2 = strSubstring;
                strSubstring = str2;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "fileNameToSnsLocalId >> fileName: %s, result: %s", str, strSubstring);
                SnsMethodCalculate.markEndTimeMs("fileNameToSnsLocalId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                return strSubstring;
            }
        } catch (Exception unused2) {
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "fileNameToSnsLocalId >> fileName: %s, result: %s", str, strSubstring);
        SnsMethodCalculate.markEndTimeMs("fileNameToSnsLocalId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return strSubstring;
    }

    public static String c(int i16, q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("genCdnMediaId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        String strK = hu0.w2.k(i16, q84Var);
        SnsMethodCalculate.markEndTimeMs("genCdnMediaId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return strK;
    }

    public static String d(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("genFileName", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("genFileName", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return "";
        }
        if (i16 == -1) {
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.SnsVideoLogic", "genFileName >> mediaIndex is Error", new Object[0]);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("genFileName >> mediaIndex is Illegal");
            SnsMethodCalculate.markEndTimeMs("genFileName", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            throw illegalArgumentException;
        }
        String str2 = "SNS_" + str + "_" + i16;
        SnsMethodCalculate.markEndTimeMs("genFileName", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return str2;
    }

    public static String e(String str, String str2, int i16) {
        SnsMethodCalculate.markStartTimeMs("genFileName", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("genFileName", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return "";
        }
        if (TextUtils.isEmpty(str2)) {
            String strD = d(str, i16);
            SnsMethodCalculate.markEndTimeMs("genFileName", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return strD;
        }
        String str3 = "SNS_" + str + "_" + str2 + "_" + i16;
        SnsMethodCalculate.markEndTimeMs("genFileName", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return str3;
    }

    public static String f(String str, String str2, String str3, int i16) {
        SnsMethodCalculate.markStartTimeMs("genFileName", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        ArrayList arrayListN = aw0.b3.n(str2);
        if (arrayListN == null || arrayListN.size() == 0) {
            String strE = e(str, str3, i16);
            SnsMethodCalculate.markEndTimeMs("genFileName", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return strE;
        }
        Iterator it = arrayListN.iterator();
        while (it.hasNext()) {
            aw0.t2 t2Var = (aw0.t2) it.next();
            if (TextUtils.isEmpty(t2Var.B) || t2Var.B.contains(str3)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "getCurrentDownloadVideoInfoFlag for play mediaid:%s flag:%s path:%s", str2, t2Var.B, t2Var.C);
                String strD = t2Var.d();
                SnsMethodCalculate.markEndTimeMs("genFileName", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                return strD;
            }
        }
        String strE2 = e(str, str3, i16);
        SnsMethodCalculate.markEndTimeMs("genFileName", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return strE2;
    }

    public static String g(String str, q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("genFileName", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        if (TextUtils.isEmpty(q84Var.U)) {
            String strD = d(str, q84Var.Y);
            SnsMethodCalculate.markEndTimeMs("genFileName", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return strD;
        }
        String strF = f(str, q84Var.f408099d, q84Var.U, q84Var.Y);
        SnsMethodCalculate.markEndTimeMs("genFileName", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return strF;
    }

    public static aw0.t2 h(String str, String str2, String str3, int i16) {
        SnsMethodCalculate.markStartTimeMs("getDownloadVideoInfo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("getDownloadVideoInfo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return null;
        }
        if (TextUtils.isEmpty(str3)) {
            aw0.t2 t2VarK = k(str, str2, i16);
            SnsMethodCalculate.markEndTimeMs("getDownloadVideoInfo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return t2VarK;
        }
        ArrayList arrayListN = aw0.b3.n(str2);
        if (arrayListN == null) {
            SnsMethodCalculate.markEndTimeMs("getDownloadVideoInfo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return null;
        }
        Iterator it = arrayListN.iterator();
        while (it.hasNext()) {
            aw0.t2 t2Var = (aw0.t2) it.next();
            String str4 = t2Var.B;
            if (str4 != null && pw3.x0.D0(str4, str3)) {
                SnsMethodCalculate.markEndTimeMs("getDownloadVideoInfo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                return t2Var;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getDownloadVideoInfo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return null;
    }

    public static String i(String str, q84 q84Var) {
        aw0.t2 t2VarG;
        SnsMethodCalculate.markStartTimeMs("getDownloadVideoPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        String str2 = q84Var != null ? q84Var.f408099d : "";
        String str3 = q84Var != null ? q84Var.U : "";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "[%s]getDownloadVideoPath snsLocalId:%s videoFlag:%s", str2, str, str3);
        String strR = r(q84Var);
        if (com.tencent.mm.vfs.w6.k(strR)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "it needn't download video[%s] because of the video is self. %s", str, strR);
            SnsMethodCalculate.markEndTimeMs("getDownloadVideoPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return strR;
        }
        if (!TextUtils.isEmpty(str3) && (t2VarG = aw0.b3.g(g(str, q84Var))) != null) {
            if (TextUtils.isEmpty(t2VarG.O) || TextUtils.isEmpty(str2) || t2VarG.O.equals(str2) || !f154376b) {
                if (!t2VarG.i() || !com.tencent.mm.vfs.w6.k(t2VarG.C)) {
                    SnsMethodCalculate.markEndTimeMs("getDownloadVideoPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                    return null;
                }
                String str4 = t2VarG.C;
                SnsMethodCalculate.markEndTimeMs("getDownloadVideoPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                return str4;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsVideoLogic", "video info not match,delete", null);
            aw0.b3.d(t2VarG.d());
        }
        ArrayList arrayListN = aw0.b3.n(str2);
        if (arrayListN == null || arrayListN.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "getDownloadVideoPath info null", null);
            String strW = w(str, q84Var);
            SnsMethodCalculate.markEndTimeMs("getDownloadVideoPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return strW;
        }
        Iterator it = arrayListN.iterator();
        while (it.hasNext()) {
            aw0.t2 t2Var = (aw0.t2) it.next();
            boolean zK = com.tencent.mm.vfs.w6.k(t2Var.C);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "getDownloadVideoPath snsLocalId:%s request-flag:%s dbflag:%s fileExists:%b path:%s", str, q84Var.U, t2Var.B, Boolean.valueOf(zK), t2Var.C);
            if (pw3.x0.D0(t2Var.B, q84Var.U)) {
                if (!zK || !t2Var.i()) {
                    SnsMethodCalculate.markEndTimeMs("getDownloadVideoPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                    return null;
                }
                String str5 = t2Var.C;
                SnsMethodCalculate.markEndTimeMs("getDownloadVideoPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                return str5;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "getDownloadVideoPath not find select videoFlag", null);
        String strW2 = w(str, q84Var);
        SnsMethodCalculate.markEndTimeMs("getDownloadVideoPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return strW2;
    }

    public static aw0.t2 j(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("getInfoBySnsLocalId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("getInfoBySnsLocalId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return null;
        }
        String strD = d(str, i16);
        SnsMethodCalculate.markStartTimeMs("getInfoByFileName", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        aw0.t2 t2VarG = aw0.b3.g(strD);
        SnsMethodCalculate.markEndTimeMs("getInfoByFileName", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        SnsMethodCalculate.markEndTimeMs("getInfoBySnsLocalId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return t2VarG;
    }

    public static aw0.t2 k(String str, String str2, int i16) {
        SnsMethodCalculate.markStartTimeMs("getInfoBySnsLocalIdOrMediaId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("getInfoBySnsLocalIdOrMediaId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return null;
        }
        if (i16 == -1) {
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.SnsVideoLogic", "getInfoBySnsLocalIdOrMediaId mediaIndex is error", new Object[0]);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("getInfoBySnsLocalIdOrMediaId >> mediaIndex is Illegal");
            SnsMethodCalculate.markEndTimeMs("getInfoBySnsLocalIdOrMediaId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            throw illegalArgumentException;
        }
        if (TextUtils.isEmpty(str2)) {
            aw0.t2 t2VarJ = j(str, i16);
            SnsMethodCalculate.markEndTimeMs("getInfoBySnsLocalIdOrMediaId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return t2VarJ;
        }
        aw0.t2 t2VarI = aw0.b3.i(d(str, i16), str2);
        SnsMethodCalculate.markEndTimeMs("getInfoBySnsLocalIdOrMediaId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return t2VarI;
    }

    public static aw0.t2 l(String str, String str2, String str3, int i16) {
        SnsMethodCalculate.markStartTimeMs("getInfoBySnsLocalIdOrMediaId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        if (TextUtils.isEmpty(str3)) {
            aw0.t2 t2VarK = k(str, str2, i16);
            SnsMethodCalculate.markEndTimeMs("getInfoBySnsLocalIdOrMediaId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return t2VarK;
        }
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("getInfoBySnsLocalIdOrMediaId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return null;
        }
        aw0.t2 t2VarH = aw0.b3.h(f(str, str2, str3, i16), str2, str3);
        SnsMethodCalculate.markEndTimeMs("getInfoBySnsLocalIdOrMediaId", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return t2VarH;
    }

    public static String m(String str) {
        r50 r50Var;
        LinkedList linkedList;
        SnsMethodCalculate.markStartTimeMs("getRelocatedVideoPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "getRelocatedVideoPath >> localId: %s", str);
        SnsInfo snsInfoJ1 = l4.ic().J1(str);
        if (snsInfoJ1 == null) {
            SnsMethodCalculate.markEndTimeMs("getRelocatedVideoPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return null;
        }
        TimeLineObject timeLine = snsInfoJ1.getTimeLine();
        if (timeLine == null || (r50Var = timeLine.ContentObj) == null || (linkedList = r50Var.f408750h) == null || linkedList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsVideoLogic", "getRelocatedVideoPath but no valid media found", null);
            SnsMethodCalculate.markEndTimeMs("getRelocatedVideoPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return null;
        }
        String strO = o(str, (q84) timeLine.ContentObj.f408750h.get(0));
        SnsMethodCalculate.markEndTimeMs("getRelocatedVideoPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return strO;
    }

    public static String n(String str) {
        SnsMethodCalculate.markStartTimeMs("getSnsVideoDir", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("getSnsVideoDir", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return null;
        }
        String strD = f6.d(l4.ga(), str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "get sns video dir %s mediaId %s", strD, str);
        SnsMethodCalculate.markEndTimeMs("getSnsVideoDir", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return strD;
    }

    public static String o(String str, q84 q84Var) {
        ArrayList arrayListN;
        aw0.t2 t2VarT;
        SnsMethodCalculate.markStartTimeMs("getSnsVideoFullPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        if (q84Var == null) {
            SnsMethodCalculate.markEndTimeMs("getSnsVideoFullPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return null;
        }
        String strR = r(q84Var);
        if (com.tencent.mm.vfs.w6.k(strR)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "getSnsVideoFullPath >> it needn't download video[%s] because of the video is self. %s", str, strR);
            SnsMethodCalculate.markEndTimeMs("getSnsVideoFullPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return strR;
        }
        if (!TextUtils.isEmpty(q84Var.U)) {
            aw0.t2 t2VarT2 = t(q84Var, "V2");
            if (t2VarT2 == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "getSnsVideoFullPath have flag but result is null %s>>", q84Var.f408099d);
                SnsMethodCalculate.markEndTimeMs("getSnsVideoFullPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                return null;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "getSnsVideoFullPath have flag %s, %s >>", q84Var.f408099d, t2VarT2);
            String str2 = t2VarT2.C;
            SnsMethodCalculate.markEndTimeMs("getSnsVideoFullPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return str2;
        }
        String strI = i(str, q84Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "getSnsVideoFullPath no have flag %s, %s >>", q84Var.f408099d, strI);
        if (!TextUtils.isEmpty(strI) || (arrayListN = aw0.b3.n(q84Var.f408099d)) == null || arrayListN.isEmpty() || (t2VarT = t(q84Var, "V2")) == null) {
            SnsMethodCalculate.markEndTimeMs("getSnsVideoFullPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return strI;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "getSnsVideoFullPath have flag %s, %s >>", q84Var.f408099d, strI);
        String str3 = t2VarT.C;
        SnsMethodCalculate.markEndTimeMs("getSnsVideoFullPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return str3;
    }

    public static String p(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("getSnsVideoPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        if (q84Var == null) {
            SnsMethodCalculate.markEndTimeMs("getSnsVideoPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return null;
        }
        com.tencent.mm.sdk.platformtools.u2 u2Var = f154375a;
        String str = (String) u2Var.get(q84Var.f408099d + q84Var.U);
        if (!TextUtils.isEmpty(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "getSnsVideoPath by cache:%s,[%s][%s]", str, q84Var.f408099d, q84Var.U);
            SnsMethodCalculate.markEndTimeMs("getSnsVideoPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return str;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "[%s]getSnsVideoPath flag:%s", q84Var.f408099d, q84Var.U);
        String str2 = f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.T(q84Var);
        if (TextUtils.isEmpty(q84Var.U)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "get sns video path1 %s", str2);
            SnsMethodCalculate.markEndTimeMs("getSnsVideoPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return str2;
        }
        ArrayList arrayListN = aw0.b3.n(q84Var.f408099d);
        if (arrayListN != null) {
            Iterator it = arrayListN.iterator();
            while (it.hasNext()) {
                aw0.t2 t2Var = (aw0.t2) it.next();
                String str3 = t2Var.C;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "[%s]select dbflag:%s path:%s", q84Var.f408099d, t2Var.B, str3);
                if (TextUtils.isEmpty(t2Var.B)) {
                    u2Var.put(q84Var.f408099d + q84Var.U, str2);
                    SnsMethodCalculate.markEndTimeMs("getSnsVideoPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                    return str2;
                }
                if (pw3.x0.D0(t2Var.B, q84Var.U)) {
                    u2Var.put(q84Var.f408099d + q84Var.U, str3);
                    SnsMethodCalculate.markEndTimeMs("getSnsVideoPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                    return str3;
                }
            }
        }
        String str4 = str2 + "_" + q84Var.U;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "get sns video flag path3 %s", str4);
        u2Var.put(q84Var.f408099d + q84Var.U, str4);
        SnsMethodCalculate.markEndTimeMs("getSnsVideoPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return str4;
    }

    public static String q(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("getSnsVideoThumbImagePath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        if (q84Var == null) {
            SnsMethodCalculate.markEndTimeMs("getSnsVideoThumbImagePath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return "";
        }
        String strD = f6.d(l4.ga(), q84Var.f408099d);
        String str = strD + pw3.x0.W(q84Var);
        if (!com.tencent.mm.vfs.w6.k(str)) {
            str = strD + pw3.x0.c0(q84Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "get sns video thumb path %s", str);
        }
        SnsMethodCalculate.markEndTimeMs("getSnsVideoThumbImagePath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return str;
    }

    public static String r(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("getSnsVideoTmpPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        if (q84Var == null) {
            SnsMethodCalculate.markEndTimeMs("getSnsVideoTmpPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return null;
        }
        String str = f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.a0(q84Var);
        SnsMethodCalculate.markEndTimeMs("getSnsVideoTmpPath", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return str;
    }

    public static aw0.t2 s(q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("getSuggestPlayVideoInfo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "getSuggestPlayVideoInfo for play >> %s, %s", q84Var.f408099d, q84Var.U);
        ArrayList arrayListN = aw0.b3.n(q84Var.f408099d);
        if (arrayListN == null || arrayListN.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("getSuggestPlayVideoInfo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return null;
        }
        Iterator it = arrayListN.iterator();
        while (it.hasNext()) {
            aw0.t2 t2Var = (aw0.t2) it.next();
            if (TextUtils.isEmpty(t2Var.B) || t2Var.B.contains("V2") || t2Var.B.contains("V1") || t2Var.B.contains("V0")) {
                if (com.tencent.mm.vfs.w6.k(t2Var.C) && t2Var.i()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "getSuggestPlayVideoInfo for play mediaid:%s flag:%s path:%s", q84Var.f408099d, t2Var.B, t2Var.C);
                    SnsMethodCalculate.markEndTimeMs("getSuggestPlayVideoInfo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                    return t2Var;
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("getSuggestPlayVideoInfo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return null;
    }

    public static aw0.t2 t(q84 q84Var, String str) {
        SnsMethodCalculate.markStartTimeMs("getSuggestPlayVideoInfo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "getSuggestPlayVideoInfo >> %s, %s", q84Var.f408099d, q84Var.U);
        ArrayList arrayListN = aw0.b3.n(q84Var.f408099d);
        if (arrayListN == null || arrayListN.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsVideoLogic", "getSuggestPlayVideoInfo empty result>> %s, %s", q84Var.f408099d, q84Var.U);
            SnsMethodCalculate.markEndTimeMs("getSuggestPlayVideoInfo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return null;
        }
        Iterator it = arrayListN.iterator();
        while (it.hasNext()) {
            aw0.t2 t2Var = (aw0.t2) it.next();
            w64.q qVar = w64.q.f389453a;
            if (qVar.a(t2Var.B) >= qVar.a(str) && com.tencent.mm.vfs.w6.k(t2Var.C) && t2Var.i()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "getSuggestPlayVideoInfo mediaid:%s flag:%s path:%s", q84Var.f408099d, t2Var.B, t2Var.C);
                SnsMethodCalculate.markEndTimeMs("getSuggestPlayVideoInfo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                return t2Var;
            }
        }
        SnsMethodCalculate.markEndTimeMs("getSuggestPlayVideoInfo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return null;
    }

    public static boolean u(String str, String str2, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("initSnsRecord", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsVideoLogic", "init sns record, but snsLocalId is null", null);
            SnsMethodCalculate.markEndTimeMs("initSnsRecord", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return false;
        }
        String strD = d(str, i17);
        aw0.t2 t2Var = new aw0.t2();
        t2Var.f9961a = strD;
        t2Var.f9973j = x8.i1();
        t2Var.p(130);
        t2Var.G = i16;
        t2Var.O = str2;
        t2Var.P = true;
        boolean zV = aw0.m2.ya().v(t2Var, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "init sns Record filename %s, insert %b", strD, Boolean.valueOf(zV));
        SnsMethodCalculate.markEndTimeMs("initSnsRecord", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return zV;
    }

    public static boolean v(String str, String str2, int i16, q84 q84Var, String str3) {
        SnsMethodCalculate.markStartTimeMs("initSnsRecord", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsVideoLogic", "init sns record, but snsLocalId is null", null);
            SnsMethodCalculate.markEndTimeMs("initSnsRecord", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return false;
        }
        String strG = g(str, q84Var);
        aw0.t2 t2Var = new aw0.t2();
        t2Var.f9961a = strG;
        t2Var.f9973j = x8.i1();
        t2Var.p(130);
        String str4 = "x" + q84Var.U;
        t2Var.B = str4;
        t2Var.G = i16;
        t2Var.O = str2;
        t2Var.P = true;
        t2Var.C = str3;
        boolean zV = aw0.m2.ya().v(t2Var, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "init sns Record filename %s videoFlag:%s insert %b", strG, str4, Boolean.valueOf(zV));
        if (!zV) {
            SnsMethodCalculate.markStartTimeMs("getInfoByFileName", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            aw0.t2 t2VarG = aw0.b3.g(strG);
            SnsMethodCalculate.markEndTimeMs("getInfoByFileName", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.SnsVideoLogic", "initSnsRecord error!insert info:%s exist info:%s", t2Var.toString(), t2VarG != null ? t2VarG.toString() : "");
        }
        SnsMethodCalculate.markEndTimeMs("initSnsRecord", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return zV;
    }

    public static String w(String str, q84 q84Var) {
        aw0.t2 t2VarH;
        SnsMethodCalculate.markStartTimeMs("isDownloadFinish", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        String strR = r(q84Var);
        if (com.tencent.mm.vfs.w6.k(strR)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "it needn't download video[%s] because of the video is self. %s", str, strR);
            SnsMethodCalculate.markEndTimeMs("isDownloadFinish", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return strR;
        }
        if (q84Var != null && !TextUtils.isEmpty(q84Var.U) && (t2VarH = h(str, q84Var.f408099d, q84Var.U, q84Var.Y)) != null) {
            String str2 = t2VarH.C;
            if (!com.tencent.mm.vfs.w6.k(str2) || !t2VarH.i()) {
                SnsMethodCalculate.markEndTimeMs("isDownloadFinish", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                return null;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "isDownloadFinish return 1:%s", str2);
            SnsMethodCalculate.markEndTimeMs("isDownloadFinish", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return str2;
        }
        String strP = p(q84Var);
        boolean zK = com.tencent.mm.vfs.w6.k(strP);
        aw0.t2 t2VarK = k(str, q84Var != null ? q84Var.f408099d : null, q84Var != null ? q84Var.Y : -1);
        if (t2VarK == null) {
            if (!zK) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "video info is null and file is no exists, return null.[%s]", str);
                SnsMethodCalculate.markEndTimeMs("isDownloadFinish", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                return null;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "it old version already download video[%s]. path :%s", str, strP);
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_disable_sns_video_info_fix, false)) {
                SnsMethodCalculate.markEndTimeMs("isDownloadFinish", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                return strP;
            }
            u(str, q84Var != null ? q84Var.f408099d : null, 30, q84Var != null ? q84Var.Y : -1);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsVideoLogic", "recreate VideoInfo for %s", str);
            SnsMethodCalculate.markEndTimeMs("isDownloadFinish", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return null;
        }
        if (q84Var.N || str.toLowerCase().contains("ad")) {
            if (zK && t2VarK.i() && (TextUtils.isEmpty(t2VarK.B) || TextUtils.isEmpty(q84Var.U))) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "[ad]it had download sns video[%s]", t2VarK.toString());
                SnsMethodCalculate.markEndTimeMs("isDownloadFinish", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
                return strP;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "[ad]it don't download video[%s] finish. file[%b], return null.", t2VarK.toString(), Boolean.valueOf(zK));
            SnsMethodCalculate.markEndTimeMs("isDownloadFinish", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return null;
        }
        boolean zK2 = com.tencent.mm.vfs.w6.k(t2VarK.C);
        if (!zK2 || !t2VarK.i() || (!TextUtils.isEmpty(t2VarK.B) && !TextUtils.isEmpty(q84Var.U))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "it don't download video[%s] finish. file[%b], return null.", t2VarK.toString(), Boolean.valueOf(zK2));
            SnsMethodCalculate.markEndTimeMs("isDownloadFinish", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "it had download sns video[%s]", t2VarK.toString());
        String str3 = t2VarK.C;
        SnsMethodCalculate.markEndTimeMs("isDownloadFinish", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return str3;
    }

    public static boolean x(String str, String str2, int i16) {
        boolean z16;
        boolean zA;
        SnsMethodCalculate.markStartTimeMs("postSnsVideoWithIndex", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        aw0.t2 t2VarJ = j(str, i16);
        if (t2VarJ == null) {
            t2VarJ = new aw0.t2();
            t2VarJ.f9961a = d(str, i16);
            z16 = true;
        } else {
            z16 = false;
        }
        t2VarJ.f9973j = x8.i1();
        t2VarJ.A = str2;
        t2VarJ.p(199);
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "snsLocalId: %s, mediaIndex: %d info is insert", str, Integer.valueOf(i16));
            zA = aw0.m2.ya().v(t2VarJ, true);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "snsLocalId: %s, mediaIndex: %d info is update", str, Integer.valueOf(i16));
            t2VarJ.U = 33555200;
            zA = aw0.m2.ya().A(t2VarJ);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "post sns video snsLocalId %s, md5 %s ret %b mediaIndex: %d", str, str2, Boolean.valueOf(zA), Integer.valueOf(i16));
        SnsMethodCalculate.markEndTimeMs("postSnsVideoWithIndex", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return zA;
    }

    public static boolean y(aw0.t2 t2Var, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("updateSnsRecord", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        t2Var.p(130);
        t2Var.G = i16;
        t2Var.U = 268435712;
        t2Var.O = str;
        t2Var.P = true;
        boolean zA = aw0.m2.ya().A(t2Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsVideoLogic", "update sns Record filename %s, update %b", t2Var.d(), Boolean.valueOf(zA));
        SnsMethodCalculate.markEndTimeMs("updateSnsRecord", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        return zA;
    }
}
