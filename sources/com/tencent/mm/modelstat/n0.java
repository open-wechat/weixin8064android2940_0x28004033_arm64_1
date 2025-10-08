package com.tencent.mm.modelstat;

import android.text.TextUtils;
import android.util.Base64;
import aw0.b3;
import aw0.t2;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import wq4.po0;
import wq4.s06;
import wq4.t06;

/* loaded from: classes4.dex */
public abstract class n0 {
    public static void a(String str, tv0.x xVar) {
        SnsMethodCalculate.markStartTimeMs("appendSourceAndSnsStat", "com.tencent.mm.modelstat.SnsStatExtUtil");
        if (xVar == null) {
            SnsMethodCalculate.markEndTimeMs("appendSourceAndSnsStat", "com.tencent.mm.modelstat.SnsStatExtUtil");
        } else {
            b(str, xVar);
            SnsMethodCalculate.markEndTimeMs("appendSourceAndSnsStat", "com.tencent.mm.modelstat.SnsStatExtUtil");
        }
    }

    public static void b(String str, tv0.x xVar) {
        SnsMethodCalculate.markStartTimeMs("appendSourceAndSnsStatWithExt", "com.tencent.mm.modelstat.SnsStatExtUtil");
        if (x8.K0(str) || xVar == null) {
            SnsMethodCalculate.markEndTimeMs("appendSourceAndSnsStatWithExt", "com.tencent.mm.modelstat.SnsStatExtUtil");
            return;
        }
        t06 t06VarH = h(str);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(t06VarH == null ? -1 : t06VarH.f410369g);
        sb6.append(",");
        xVar.a("Source", sb6.toString());
        xVar.a("SnsStatExt", g(t06VarH));
        SnsMethodCalculate.markEndTimeMs("appendSourceAndSnsStatWithExt", "com.tencent.mm.modelstat.SnsStatExtUtil");
    }

    public static String c(po0 po0Var) {
        SnsMethodCalculate.markStartTimeMs("composeTopicTitle", "com.tencent.mm.modelstat.SnsStatExtUtil");
        String string = (TextUtils.isEmpty(po0Var.getString(2)) || (po0Var.getLong(4) & 1) == 1) ? po0Var.getString(1) : a3.f181960a.getString(R.string.jel, po0Var.getString(2), po0Var.getString(1));
        SnsMethodCalculate.markEndTimeMs("composeTopicTitle", "com.tencent.mm.modelstat.SnsStatExtUtil");
        return string;
    }

    public static int d(String str) {
        SnsMethodCalculate.markStartTimeMs("getAdCanvasType", "com.tencent.mm.modelstat.SnsStatExtUtil");
        int i16 = 0;
        try {
            if (!TextUtils.isEmpty(str)) {
                SnsMethodCalculate.markStartTimeMs("isShareGiveHBCanvas", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.ShareGiveHBCardInfo");
                boolean z16 = str != null && str.contains("<giveHBCardInfo>");
                SnsMethodCalculate.markEndTimeMs("isShareGiveHBCanvas", "com.tencent.mm.plugin.sns.ad.helper.hbcovercard.ShareGiveHBCardInfo");
                if (z16) {
                    i16 = 2;
                } else if (str.contains("isInteractiveCanvas")) {
                    i16 = 1;
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.SnsStatExtUtil", "getAdCanvasType exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("getAdCanvasType", "com.tencent.mm.modelstat.SnsStatExtUtil");
        return i16;
    }

    public static String e(String str) {
        StringBuilder sb6;
        m0 m0Var;
        SnsMethodCalculate.markStartTimeMs("getChatScene", "com.tencent.mm.modelstat.SnsStatExtUtil");
        if (str.endsWith("@chatroom")) {
            sb6 = new StringBuilder("");
            m0Var = m0.TalkChat;
        } else {
            sb6 = new StringBuilder("");
            m0Var = m0.Chat;
        }
        sb6.append(m0Var.f67408d);
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("getChatScene", "com.tencent.mm.modelstat.SnsStatExtUtil");
        return string;
    }

    public static String f(i8 i8Var) {
        String str;
        SnsMethodCalculate.markStartTimeMs("getExtStr", "com.tencent.mm.modelstat.SnsStatExtUtil");
        if (i8Var == null) {
            SnsMethodCalculate.markEndTimeMs("getExtStr", "com.tencent.mm.modelstat.SnsStatExtUtil");
            return "";
        }
        if (i8Var.n2()) {
            rn0.q qVarU = rn0.q.u(i8Var.j());
            if (qVarU == null || x8.K0(qVarU.V1)) {
                SnsMethodCalculate.markEndTimeMs("getExtStr", "com.tencent.mm.modelstat.SnsStatExtUtil");
                return "";
            }
            str = qVarU.V1;
        } else {
            str = null;
        }
        if (i8Var.X2()) {
            t2 t2VarG = b3.g(i8Var.I0());
            if (t2VarG == null || x8.K0(t2VarG.F)) {
                SnsMethodCalculate.markEndTimeMs("getExtStr", "com.tencent.mm.modelstat.SnsStatExtUtil");
                return "";
            }
            str = t2VarG.F;
        }
        SnsMethodCalculate.markEndTimeMs("getExtStr", "com.tencent.mm.modelstat.SnsStatExtUtil");
        return str;
    }

    public static String g(t06 t06Var) {
        String[] strArrSplit;
        SnsMethodCalculate.markStartTimeMs("getSnsStatExt", "com.tencent.mm.modelstat.SnsStatExtUtil");
        if (t06Var != null) {
            String str = t06Var.f410368f;
            try {
                String str2 = String.format("expId=%d&adgroup_id=%s&snsId=%s", Integer.valueOf(t06Var.f410371i), URLEncoder.encode((x8.K0(str) || (strArrSplit = str.split("\\|")) == null || strArrSplit.length <= 0) ? "" : strArrSplit[0], rv.f32703b), t06Var.f410367e);
                SnsMethodCalculate.markEndTimeMs("getSnsStatExt", "com.tencent.mm.modelstat.SnsStatExtUtil");
                return str2;
            } catch (UnsupportedEncodingException e16) {
                m2.e("MicroMsg.SnsStatExtUtil", "", e16);
            }
        }
        SnsMethodCalculate.markEndTimeMs("getSnsStatExt", "com.tencent.mm.modelstat.SnsStatExtUtil");
        return "";
    }

    public static t06 h(String str) {
        SnsMethodCalculate.markStartTimeMs("parseStatSnsAdInfo", "com.tencent.mm.modelstat.SnsStatExtUtil");
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("parseStatSnsAdInfo", "com.tencent.mm.modelstat.SnsStatExtUtil");
            return null;
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        s06 s06Var = new s06();
        try {
            s06Var.parseFrom(bArrDecode);
        } catch (Exception e16) {
            m2.e("MicroMsg.SnsStatExtUtil", "", e16);
        }
        t06 t06Var = s06Var.f409490d;
        SnsMethodCalculate.markEndTimeMs("parseStatSnsAdInfo", "com.tencent.mm.modelstat.SnsStatExtUtil");
        return t06Var;
    }

    public static s06 i(String str) {
        SnsMethodCalculate.markStartTimeMs("parseStatisticsExtInfoFromEncodeStr", "com.tencent.mm.modelstat.SnsStatExtUtil");
        if (x8.K0(str)) {
            m2.e("MicroMsg.SnsStatExtUtil", "parseStatisticsExtInfoFromEncodeStr, statextstr empty", null);
            SnsMethodCalculate.markEndTimeMs("parseStatisticsExtInfoFromEncodeStr", "com.tencent.mm.modelstat.SnsStatExtUtil");
            return null;
        }
        s06 s06Var = new s06();
        try {
            s06Var.parseFrom(Base64.decode(str, 0));
            if (s06Var.f409490d == null) {
                SnsMethodCalculate.markEndTimeMs("parseStatisticsExtInfoFromEncodeStr", "com.tencent.mm.modelstat.SnsStatExtUtil");
                return null;
            }
            SnsMethodCalculate.markEndTimeMs("parseStatisticsExtInfoFromEncodeStr", "com.tencent.mm.modelstat.SnsStatExtUtil");
            return s06Var;
        } catch (Exception e16) {
            m2.n("MicroMsg.SnsStatExtUtil", e16, "", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("parseStatisticsExtInfoFromEncodeStr", "com.tencent.mm.modelstat.SnsStatExtUtil");
            return null;
        }
    }

    public static void j(i8 i8Var) {
        s06 s06VarI;
        SnsMethodCalculate.markStartTimeMs("reportAdShareClickForChat", "com.tencent.mm.modelstat.SnsStatExtUtil");
        try {
            s06VarI = i(f(i8Var));
        } catch (Throwable th6) {
            m2.e("MicroMsg.SnsStatExtUtil", "reportAdShareClickForChat, exp=" + th6.toString(), null);
        }
        if (s06VarI != null && s06VarI.f409490d != null) {
            String strE = e(i8Var.V0());
            int iD = d(i8Var.j());
            fs3.f fVar = new fs3.f();
            t06 t06Var = s06VarI.f409490d;
            fVar.f233171a = t06Var.f410367e;
            fVar.f233172b = t06Var.f410368f;
            fVar.f233173c = 2;
            fVar.f233174d = x8.D1(strE, 0);
            fVar.f233175e = iD;
            bv3.t0.a(fVar);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1898, 1);
            SnsMethodCalculate.markEndTimeMs("reportAdShareClickForChat", "com.tencent.mm.modelstat.SnsStatExtUtil");
            return;
        }
        m2.e("MicroMsg.SnsStatExtUtil", "reportAdShareClickForChat, extInfo or extInfo.StatSnsAdInfo==null", null);
        SnsMethodCalculate.markEndTimeMs("reportAdShareClickForChat", "com.tencent.mm.modelstat.SnsStatExtUtil");
    }

    public static void k(m0 m0Var, String str, int i16, String str2, SnsInfo snsInfo) {
        s06 s06VarI;
        int iD;
        SnsMethodCalculate.markStartTimeMs("statisticsExtInfo", "com.tencent.mm.modelstat.SnsStatExtUtil");
        try {
            s06VarI = i(str);
        } catch (Throwable th6) {
            m2.e("MicroMsg.SnsStatExtUtil", "statisticsExtInfo for timeline, exp=" + th6.toString(), null);
        }
        if (s06VarI == null || s06VarI.f409490d == null) {
            m2.e("MicroMsg.SnsStatExtUtil", "statisticsExtInfo for timeline, extInfo or extInfo.StatSnsAdInfo==null", null);
            SnsMethodCalculate.markEndTimeMs("statisticsExtInfo", "com.tencent.mm.modelstat.SnsStatExtUtil");
            return;
        }
        if (snsInfo != null) {
            try {
                iD = d(snsInfo.getTimeLine().canvasInfo);
            } catch (Throwable unused) {
            }
            m2.j("MicroMsg.SnsStatExtUtil", "report adPageExposure(13235) for timeline: scene=" + m0Var.f67408d + ", adCanvasType=" + iD + ", srcSnsId=" + s06VarI.f409490d.f410367e + ", uxinfo=" + s06VarI.f409490d.f410368f + ", statExtStr=" + str, null);
            cw3.b0 b0Var = (cw3.b0) bv4.n0.c(cw3.b0.class);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(m0Var.f67408d);
            sb6.append("");
            t06 t06Var = s06VarI.f409490d;
            ((rq3.p) b0Var).fa(13235, i16, sb6.toString(), t06Var.f410367e, t06Var.f410368f, "", str2, Integer.valueOf(iD));
            fs3.f fVar = new fs3.f();
            t06 t06Var2 = s06VarI.f409490d;
            fVar.f233171a = t06Var2.f410367e;
            fVar.f233172b = t06Var2.f410368f;
            fVar.f233173c = 1;
            fVar.f233174d = 3;
            fVar.f233175e = iD;
            bv3.t0.a(fVar);
        } else {
            iD = 0;
            m2.j("MicroMsg.SnsStatExtUtil", "report adPageExposure(13235) for timeline: scene=" + m0Var.f67408d + ", adCanvasType=" + iD + ", srcSnsId=" + s06VarI.f409490d.f410367e + ", uxinfo=" + s06VarI.f409490d.f410368f + ", statExtStr=" + str, null);
            cw3.b0 b0Var2 = (cw3.b0) bv4.n0.c(cw3.b0.class);
            StringBuilder sb62 = new StringBuilder();
            sb62.append(m0Var.f67408d);
            sb62.append("");
            t06 t06Var3 = s06VarI.f409490d;
            ((rq3.p) b0Var2).fa(13235, i16, sb62.toString(), t06Var3.f410367e, t06Var3.f410368f, "", str2, Integer.valueOf(iD));
            fs3.f fVar2 = new fs3.f();
            t06 t06Var22 = s06VarI.f409490d;
            fVar2.f233171a = t06Var22.f410367e;
            fVar2.f233172b = t06Var22.f410368f;
            fVar2.f233173c = 1;
            fVar2.f233174d = 3;
            fVar2.f233175e = iD;
            bv3.t0.a(fVar2);
        }
        SnsMethodCalculate.markEndTimeMs("statisticsExtInfo", "com.tencent.mm.modelstat.SnsStatExtUtil");
    }
}
