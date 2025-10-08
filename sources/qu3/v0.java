package qu3;

import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.appbrand.service.z4;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h21.m3;
import h21.q3;

/* loaded from: classes4.dex */
public final class v0 {

    /* renamed from: b */
    public static t0 f340389b;

    /* renamed from: a */
    public static final v0 f340388a = new v0();

    /* renamed from: c */
    public static final Object f340390c = new Object();

    public static final boolean a(v0 v0Var) {
        SnsMethodCalculate.markStartTimeMs("access$disablePreRenderWeapp", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper");
        v0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("disablePreRenderWeapp", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper");
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_sns_ad_disable_mini_program_pre_render, 0);
        m2.j("AdWeappPreRenderHelper", "disablePreRenderWeapp called " + iSa, null);
        boolean z16 = iSa > 0;
        SnsMethodCalculate.markEndTimeMs("disablePreRenderWeapp", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper");
        SnsMethodCalculate.markEndTimeMs("access$disablePreRenderWeapp", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper");
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:182:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0032 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean b(qu3.v0 r17, com.tencent.mm.plugin.sns.storage.SnsInfo r18, java.util.List r19, int r20) {
        /*
            Method dump skipped, instructions count: 722
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qu3.v0.b(qu3.v0, com.tencent.mm.plugin.sns.storage.SnsInfo, java.util.List, int):boolean");
    }

    public static final boolean d(AdClickActionInfo adClickActionInfo) {
        SnsMethodCalculate.markStartTimeMs("isPreRenderWeappType", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper");
        if (adClickActionInfo == null) {
            SnsMethodCalculate.markEndTimeMs("isPreRenderWeappType", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper");
            return false;
        }
        boolean z16 = adClickActionInfo.f152821b == 28;
        SnsMethodCalculate.markEndTimeMs("isPreRenderWeappType", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper");
        return z16;
    }

    public final void c(uq3.i0 i0Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("doPreRenderDefaultStrategy", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper");
        z4 z4Var = (z4) bv4.n0.c(z4.class);
        String strC = i0Var.c();
        ((m3) z4Var).getClass();
        String strD = TextUtils.isEmpty(strC) ? "" : q3.d(strC);
        boolean zAa = ((oc) ((b5) bv4.n0.c(b5.class))).aa(strD, -1);
        m2.j("AdWeappPreRenderHelper", "doPreRenderStrategyOneLogic, weappAppId is " + strD + ", isWeAppAlive is " + zAa, null);
        if (zAa) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1911, 20);
            SnsMethodCalculate.markEndTimeMs("doPreRenderDefaultStrategy", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper");
        } else {
            e(i0Var, i16);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1911, 19);
            SnsMethodCalculate.markEndTimeMs("doPreRenderDefaultStrategy", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper");
        }
    }

    public final void e(uq3.i0 i0Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("startPreRender", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper");
        j11.w0 w0Var = new j11.w0();
        w0Var.f275950a = i0Var.c();
        SnsMethodCalculate.markStartTimeMs("getWeappVersion", "com.tencent.mm.plugin.sns.ad.adxml.AdGamePlayableClickActionInfo");
        SnsMethodCalculate.markEndTimeMs("getWeappVersion", "com.tencent.mm.plugin.sns.ad.adxml.AdGamePlayableClickActionInfo");
        w0Var.f275956d = i0Var.f374937c;
        w0Var.f275960f = i0Var.a();
        w0Var.f275967k = i16;
        m2.j("AdWeappPreRenderHelper", "startPreRender", null);
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ((oc) ((b5) bv4.n0.c(b5.class))).Pa(w0Var, new s0(i0Var, jElapsedRealtime));
        SnsMethodCalculate.markEndTimeMs("startPreRender", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdWeappPreRenderHelper");
    }
}
