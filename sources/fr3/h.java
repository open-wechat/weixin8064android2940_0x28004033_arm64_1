package fr3;

import android.content.Context;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.qa;
import dz0.w6;
import f12.a1;
import java.util.Map;
import kotlin.jvm.internal.o;
import pp2.f5;
import s00.x0;
import tw4.u7;
import v52.c5;
import v52.l3;
import v52.o3;
import v52.p3;

/* loaded from: classes4.dex */
public abstract class h {
    public static c5 a() {
        SnsMethodCalculate.markStartTimeMs("getFinderUtilApi", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest");
        if (((f5) n0.c(f5.class)) == null) {
            SnsMethodCalculate.markEndTimeMs("getFinderUtilApi", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest");
            return null;
        }
        p3 p3Var = p3.f378610a;
        SnsMethodCalculate.markEndTimeMs("getFinderUtilApi", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest");
        return p3Var;
    }

    public static void b(Context context, int i16) {
        SnsMethodCalculate.markStartTimeMs("promptResult", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest");
        try {
            m2.j("SnsAd.FinderLivingRequest", "promptResult, errCode=" + i16, null);
        } catch (Throwable unused) {
        }
        if (context == null) {
            SnsMethodCalculate.markEndTimeMs("promptResult", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest");
            return;
        }
        if (i16 == 0) {
            u7.h(context, context.getString(R.string.j7_));
        } else if (i16 == -200045) {
            u7.g(context, context.getString(R.string.j78));
        } else if (i16 == -200023) {
            u7.g(context, context.getString(R.string.j77));
        } else {
            u7.g(context, context.getString(R.string.j79));
        }
        SnsMethodCalculate.markEndTimeMs("promptResult", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest");
    }

    public static void c(String str, String str2, String str3, b bVar) {
        c5 c5VarA;
        SnsMethodCalculate.markStartTimeMs("requestLivingNoticeState", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest");
        try {
            c5VarA = a();
        } catch (Throwable unused) {
            m2.e("SnsAd.FinderLivingRequest", "requestLivingNoticeState is failed: sns id = " + str, null);
        }
        if (c5VarA == null) {
            m2.e("SnsAd.FinderLivingRequest", "the IFinderUtilApi is null in requestLivingNoticeState, is there something wrong in wechat??!!", null);
            SnsMethodCalculate.markEndTimeMs("requestLivingNoticeState", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest");
        } else {
            ((p3) c5VarA).c(str2, str3, new f(str, 1, bVar), new e(str, 1, bVar));
            SnsMethodCalculate.markEndTimeMs("requestLivingNoticeState", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest");
        }
    }

    public static void d(String str, String str2, String str3, b bVar) {
        SnsMethodCalculate.markStartTimeMs("requestLivingState", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest");
        try {
        } catch (Throwable unused) {
            m2.e("SnsAd.FinderLivingRequest", "requestLivingState is failed: sns id = " + str, null);
        }
        if (a() == null) {
            m2.e("SnsAd.FinderLivingRequest", "the IFinderUtilApi is null in requestLivingState, is there something wrong in wechat??!!", null);
            SnsMethodCalculate.markEndTimeMs("requestLivingState", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest");
            return;
        }
        f fVar = new f(str, 3, bVar);
        long jE1 = x8.E1(str3);
        if (jE1 != 0) {
            m mVarC = n0.c(x0.class);
            o.f(mVarC, "getService(...)");
            x0.g9((x0) mVarC, jE1, false, null, new l3(fVar), 0, null, null, null, 246, null);
        } else {
            m2.e("SnsAd.FinderLivingRequest", "is the liveId not number in requestLivingState????, liveId=" + str3, null);
        }
        SnsMethodCalculate.markEndTimeMs("requestLivingState", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest");
    }

    public static void e(Context context, String str, String str2, String str3, String str4, Map map, String str5, b bVar) {
        g0 g0Var;
        c5 c5VarA;
        SnsMethodCalculate.markStartTimeMs("showLivingRoom", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest");
        try {
            g0Var = g0.INSTANCE;
            g0Var.y(1837, 6);
            m2.j("SnsAd.FinderLivingRequest", "showLivingRoom, liveId=" + str2 + ", username=" + str + ", snsId=" + str5, null);
            c5VarA = a();
        } catch (Throwable th6) {
            m2.e("SnsAd.FinderLivingRequest", "showLivingRoom is failed! sns id = " + str5 + ", exp=" + th6.toString(), null);
            if (bVar != null) {
                try {
                    bVar.a(str5, 4, -1, null);
                } catch (Throwable unused) {
                }
            }
        }
        if (c5VarA == null) {
            m2.e("SnsAd.FinderLivingRequest", "the IFinderUtilApi is null in showLivingRoom, is there something wrong in wechat??!!, snsId=" + str5, null);
            SnsMethodCalculate.markEndTimeMs("showLivingRoom", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest");
            return;
        }
        long jE1 = x8.E1(str2);
        if (jE1 != 0) {
            ((p3) c5VarA).j(null, str, str3, new e(str5, 4, bVar), str4, jE1, new g(str5, 4, bVar), ((w6) n0.c(w6.class)).lc(4, 4, 105), (12032 & 256) != 0 ? "" : null, (12032 & 512) != 0 ? null : null, (12032 & 1024) != 0 ? 0L : 0L, (12032 & 2048) != 0 ? null : null, (12032 & 4096) != 0 ? null : map, (12032 & 8192) != 0 ? null : null);
        } else {
            m2.e("SnsAd.FinderLivingRequest", "is the liveId not number in showLivingRoom????, snsId=" + str5 + ", livingId=" + jE1, null);
            g0Var.y(1837, 5);
        }
        SnsMethodCalculate.markEndTimeMs("showLivingRoom", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest");
    }

    public static void f(String str, String str2, String str3, b bVar) {
        SnsMethodCalculate.markStartTimeMs("subscribeLivingNotice", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest");
        try {
        } catch (Throwable unused) {
            m2.e("SnsAd.FinderLivingRequest", "subscribeLivingNotice is failed: sns id = " + str, null);
        }
        if (a() == null) {
            m2.e("SnsAd.FinderLivingRequest", "the IFinderUtilApi is null in subscribeLivingNotice, is there something wrong in wechat??!!", null);
            SnsMethodCalculate.markEndTimeMs("subscribeLivingNotice", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest");
            return;
        }
        g gVar = new g(str, 2, bVar);
        e eVar = new e(str, 2, bVar);
        if (x8.K0(str2) || x8.K0(str3) || str2 == null || str3 == null) {
            eVar.a(-1000);
        } else {
            ((a1) ((qa) n0.c(qa.class))).sa(str2, str3, 1, null, 1).j().K(new o3(gVar, eVar));
        }
        SnsMethodCalculate.markEndTimeMs("subscribeLivingNotice", "com.tencent.mm.plugin.sns.ad.finder.FinderLivingRequest");
    }
}
