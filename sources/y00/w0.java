package y00;

import android.content.Context;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.autogen.mmdata.rpt.FinderAudienceActionLogStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.net.URLEncoder;
import yc2.k4;
import yc2.l4;
import yc2.m4;
import yc2.n4;

/* loaded from: classes3.dex */
public interface w0 extends bv4.m {
    static void P4(w0 w0Var, long j16, long j17, String str, String str2, String str3, String str4, String str5, long j18, String str6, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportOnce21084");
        }
        long j19 = (i16 & 1) != 0 ? 0L : j16;
        long j26 = (i16 & 2) != 0 ? 0L : j17;
        String anchorFinderUsername = (i16 & 4) != 0 ? "" : str;
        String topic = (i16 & 8) != 0 ? "" : str2;
        String commentScene = (i16 & 16) != 0 ? "" : str3;
        String contextid = (i16 & 32) != 0 ? "" : str4;
        String sessionbuffer = (i16 & 64) != 0 ? "" : str5;
        long j27 = (i16 & 128) == 0 ? j18 : 0L;
        String adData = (i16 & 256) != 0 ? "" : str6;
        ((yc2.p0) w0Var).getClass();
        kotlin.jvm.internal.o.g(anchorFinderUsername, "anchorFinderUsername");
        kotlin.jvm.internal.o.g(topic, "topic");
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        kotlin.jvm.internal.o.g(contextid, "contextid");
        kotlin.jvm.internal.o.g(sessionbuffer, "sessionbuffer");
        kotlin.jvm.internal.o.g(adData, "adData");
        if (anchorFinderUsername.length() == 0) {
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            anchorFinderUsername = np2.c.e(context);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        FinderAudienceActionLogStruct finderAudienceActionLogStruct = new FinderAudienceActionLogStruct();
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        finderAudienceActionLogStruct.f53643d = finderAudienceActionLogStruct.b("LiveID", fx1.b.s(j19), true);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        finderAudienceActionLogStruct.f53644e = finderAudienceActionLogStruct.b("FeedID", fx1.b.s(j26), true);
        finderAudienceActionLogStruct.f53645f = finderAudienceActionLogStruct.b("UserName", anchorFinderUsername, true);
        finderAudienceActionLogStruct.f53646g = finderAudienceActionLogStruct.b("Topic", URLEncoder.encode(topic, rv.f32703b), true);
        finderAudienceActionLogStruct.f53647h = finderAudienceActionLogStruct.b("CommentScene", commentScene, true);
        if (contextid.length() == 0) {
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            contextid = fx1.b.c();
            if (contextid == null) {
                contextid = "";
            }
        }
        finderAudienceActionLogStruct.f53649j = finderAudienceActionLogStruct.b("ContextId", contextid, true);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strD = fx1.b.d();
        if (strD == null) {
            strD = "";
        }
        finderAudienceActionLogStruct.f53650k = finderAudienceActionLogStruct.b("ClickTabContextId", strD, true);
        finderAudienceActionLogStruct.f53652m = finderAudienceActionLogStruct.b("SessionBuffer", sessionbuffer, true);
        finderAudienceActionLogStruct.f53659t = jCurrentTimeMillis;
        finderAudienceActionLogStruct.f53660u = j27;
        finderAudienceActionLogStruct.f53664y = finderAudienceActionLogStruct.b("AdData", wk5.i0.r(adData, ",", ";", false), true);
        finderAudienceActionLogStruct.G = finderAudienceActionLogStruct.b("CouponId", "", true);
        finderAudienceActionLogStruct.k();
        m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "reportOnce21084Inner, liveId=" + finderAudienceActionLogStruct.f53643d + ", feedId=" + finderAudienceActionLogStruct.f53644e + ", username=" + finderAudienceActionLogStruct.f53645f + ", topic=" + finderAudienceActionLogStruct.f53646g + ", commentScene=" + finderAudienceActionLogStruct.f53647h + ", isPrivate=" + finderAudienceActionLogStruct.f53648i + ", contextId=" + finderAudienceActionLogStruct.f53649j + ", clickTabContextId=" + finderAudienceActionLogStruct.f53650k + ", sessionId=" + finderAudienceActionLogStruct.f53651l + ", sessionBuffer=" + finderAudienceActionLogStruct.f53652m + ", shopPermit=" + finderAudienceActionLogStruct.f53653n + ", enterSessionId=" + finderAudienceActionLogStruct.f53654o + ", liveTime=" + finderAudienceActionLogStruct.f53655p + ", floatDuration=" + finderAudienceActionLogStruct.f53657r + ", fullDuration=" + finderAudienceActionLogStruct.f53656q + ", enterStatus=" + finderAudienceActionLogStruct.f53658s + ", actionTS=" + finderAudienceActionLogStruct.f53659t + ", action=" + finderAudienceActionLogStruct.f53660u + ", enterIconType=" + finderAudienceActionLogStruct.f53662w + ", pageType=" + finderAudienceActionLogStruct.f53663x + ", adData=" + finderAudienceActionLogStruct.f53664y + ", scenenote=" + finderAudienceActionLogStruct.f53665z + ", identityType=" + finderAudienceActionLogStruct.A + ", request_id=" + finderAudienceActionLogStruct.B + ", actionStyle=" + finderAudienceActionLogStruct.F + ", actionResult=" + finderAudienceActionLogStruct.f53661v + ", couponId=" + finderAudienceActionLogStruct.G + ", chnlExtra=" + finderAudienceActionLogStruct.D, null);
    }

    static /* synthetic */ void Yd(w0 w0Var, l4 l4Var, k4 k4Var, boolean z16, int i16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportRedPacket");
        }
        if ((i17 & 4) != 0) {
            z16 = true;
        }
        if ((i17 & 8) != 0) {
            i16 = 0;
        }
        ((yc2.p0) w0Var).Te(l4Var, k4Var, z16, i16);
    }

    static /* synthetic */ void f4(w0 w0Var, n4 n4Var, String str, long j16, int i16, String str2, String str3, Long l16, String str4, String str5, String str6, String str7, String str8, String str9, long j17, int i17, String str10, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: report21158");
        }
        ((yc2.p0) w0Var).Ra(n4Var, str, j16, i16, str2, (i18 & 32) != 0 ? null : str3, (i18 & 64) != 0 ? 0L : l16, (i18 & 128) != 0 ? "" : str4, (i18 & 256) != 0 ? "" : str5, (i18 & 512) != 0 ? "" : str6, (i18 & 1024) != 0 ? null : str7, (i18 & 2048) != 0 ? null : str8, (i18 & 4096) != 0 ? null : str9, (i18 & 8192) != 0 ? 0L : j17, (i18 & 16384) != 0 ? 0 : i17, (i18 & 32768) != 0 ? null : str10);
    }

    static /* synthetic */ void nf(w0 w0Var, m4 m4Var, String str, int i16, String str2, String str3, String str4, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportGift");
        }
        ((yc2.p0) w0Var).Cd(m4Var, str, i16, (i17 & 8) != 0 ? null : str2, (i17 & 16) != 0 ? null : str3, (i17 & 32) != 0 ? null : str4);
    }
}
