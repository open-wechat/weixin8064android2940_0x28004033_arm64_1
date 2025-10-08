package bv3;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.modelsns.SnsAdClick;
import com.tencent.mm.plugin.sns.ad.animproxy.SnsAdAnimProxyUI;
import com.tencent.mm.plugin.sns.model.k4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y3;
import mx3.s1;

/* loaded from: classes4.dex */
public final class o0 {

    /* renamed from: a */
    public static final o0 f18326a = new o0();

    /* renamed from: b */
    public static final kotlinx.coroutines.q0 f18327b;

    /* renamed from: c */
    public static kotlinx.coroutines.x0 f18328c;

    static {
        int i16 = kotlinx.coroutines.q0.J0;
        f18327b = new n0(kotlinx.coroutines.p0.f293213d);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean a(java.lang.String r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "checkShouldUseDynamicXml"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r2 = 0
            if (r4 != 0) goto Le
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        Le:
            if (r5 != 0) goto L14
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        L14:
            boolean r3 = d()
            if (r3 == 0) goto L37
            java.lang.String r3 = ".adxml.canvasShareInfo.canvasId"
            java.lang.String r4 = c(r4, r5, r3)
            r5 = 1
            if (r4 == 0) goto L30
            int r4 = r4.length()
            if (r4 <= 0) goto L2b
            r4 = r5
            goto L2c
        L2b:
            r4 = r2
        L2c:
            if (r4 != r5) goto L30
            r4 = r5
            goto L31
        L30:
            r4 = r2
        L31:
            if (r4 == 0) goto L37
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r5
        L37:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: bv3.o0.a(java.lang.String, java.lang.String):boolean");
    }

    public static final void b(long j16, int i16, String str, String str2, MMActivity activity, String str3, di5.l onFetchValid, di5.l onInValid) {
        SnsMethodCalculate.markStartTimeMs("commonFetchDynamicAdCanvas", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(onFetchValid, "onFetchValid");
        kotlin.jvm.internal.o.g(onInValid, "onInValid");
        m2.j("OpenAdCanvasHelper", "commonJumpDynamicAdCanvas() called with: pageId = " + j16 + ", fromSource = " + i16 + ", uxInfo = " + str + ", canvasDynamicInfo = " + str2 + ", activity = " + activity, null);
        mx3.a aVar = new mx3.a();
        aVar.f307504d = false;
        String strC = s1.b().c(j16, 0, 0, 0, i16, str, str2, aVar);
        if (!(strC == null || wk5.n0.K(strC)) && mx3.z0.u(strC)) {
            m2.j("OpenAdCanvasHelper", "commonJumpDynamicAdCanvas() , use cache xml!", null);
            String strH = h(strC, str3);
            if (strH == null) {
                strH = str3;
            }
            if (mx3.z0.u(strH)) {
                if (strH == null) {
                    strH = "";
                }
                onFetchValid.invoke(strH);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1967, 0);
                SnsMethodCalculate.markEndTimeMs("commonFetchDynamicAdCanvas", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
                return;
            }
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlinx.coroutines.x0 x0VarB = us4.m.b(activity);
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        ((b3) kotlinx.coroutines.l.d(x0VarB, kotlinx.coroutines.internal.b0.f293133a.plus(f18327b), null, new h0(h0Var, activity, j16, i16, str, str2, aVar, str3, onFetchValid, onInValid, null), 2, null)).N(new i0(h0Var));
        SnsMethodCalculate.markEndTimeMs("commonFetchDynamicAdCanvas", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
    }

    public static final String c(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("getXmlValueByTag", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            SnsMethodCalculate.markEndTimeMs("getXmlValueByTag", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
            return "";
        }
        try {
            String str4 = (String) da.c(str, str2, null).get(str3);
            SnsMethodCalculate.markEndTimeMs("getXmlValueByTag", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
            return str4;
        } catch (Exception e16) {
            m2.e("OpenAdCanvasHelper", "getXmlValueByTag exp=" + e16, null);
            SnsMethodCalculate.markEndTimeMs("getXmlValueByTag", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean d() {
        /*
            java.lang.String r0 = "OpenAdCanvasHelper"
            java.lang.String r1 = "isEnableDynamicXmlInShare called "
            java.lang.String r2 = "isEnableDynamicXmlInShare"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            r4 = 0
            r5 = 0
            java.lang.Class<iw1.e0> r6 = iw1.e0.class
            bv4.m r6 = bv4.n0.c(r6)     // Catch: java.lang.Throwable -> L31
            iw1.e0 r6 = (iw1.e0) r6     // Catch: java.lang.Throwable -> L31
            iw1.d0 r7 = iw1.d0.clicfg_ad_enable_share_use_dynamic_xml_cfg_android     // Catch: java.lang.Throwable -> L31
            oy1.e r6 = (oy1.e) r6     // Catch: java.lang.Throwable -> L31
            int r6 = r6.sa(r7, r5)     // Catch: java.lang.Throwable -> L31
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2f
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L2f
            r7.append(r6)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r1 = r7.toString()     // Catch: java.lang.Throwable -> L2f
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r4)     // Catch: java.lang.Throwable -> L2f
            goto L45
        L2f:
            r1 = move-exception
            goto L33
        L31:
            r1 = move-exception
            r6 = r5
        L33:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "isEnableDynamicXmlInShare, exp="
            r7.<init>(r8)
            r7.append(r1)
            java.lang.String r1 = r7.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r4)
        L45:
            if (r6 <= 0) goto L48
            r5 = 1
        L48:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: bv3.o0.d():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x020d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void e(java.lang.String r21, int r22, com.tencent.mm.plugin.sns.storage.SnsInfo r23, mt3.a1 r24, int r25, com.tencent.mm.ui.MMActivity r26, android.view.View r27, com.tencent.mm.plugin.sns.model.k4 r28, int r29, int r30, com.tencent.mm.modelsns.SnsAdClick r31, au3.x r32) {
        /*
            Method dump skipped, instructions count: 695
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bv3.o0.e(java.lang.String, int, com.tencent.mm.plugin.sns.storage.SnsInfo, mt3.a1, int, com.tencent.mm.ui.MMActivity, android.view.View, com.tencent.mm.plugin.sns.model.k4, int, int, com.tencent.mm.modelsns.SnsAdClick, au3.x):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x027c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean f(wt3.b r21, int r22, android.content.Context r23, java.lang.Long r24, java.lang.String r25, java.lang.String r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 645
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bv3.o0.f(wt3.b, int, android.content.Context, java.lang.Long, java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    public static final String g(String str, String str2) {
        z0 z0VarF;
        z0 z0VarF2;
        List listC;
        SnsMethodCalculate.markStartTimeMs("replaceAdCanvasInfo", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
        if (str == null || (z0VarF = e1.f(str)) == null) {
            SnsMethodCalculate.markEndTimeMs("replaceAdCanvasInfo", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
            return str2;
        }
        if (str2 == null || (z0VarF2 = e1.f(str2)) == null) {
            SnsMethodCalculate.markEndTimeMs("replaceAdCanvasInfo", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
            return str2;
        }
        z0 z0VarB = e1.b(z0VarF2);
        if (z0VarB == null) {
            SnsMethodCalculate.markEndTimeMs("replaceAdCanvasInfo", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
            return str2;
        }
        z0 z0VarC = e1.c(z0VarB, ".adxml.adCanvasInfo");
        if (z0VarC == null) {
            SnsMethodCalculate.markEndTimeMs("replaceAdCanvasInfo", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
            return str2;
        }
        z0 z0VarC2 = e1.c(z0VarF, ".adxml.adCanvasInfo");
        if (z0VarC2 == null || (listC = z0VarC2.c()) == null) {
            SnsMethodCalculate.markEndTimeMs("replaceAdCanvasInfo", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
            return str2;
        }
        z0VarC.d(ph5.n0.T0(listC));
        String strH = e1.h(z0VarF2);
        SnsMethodCalculate.markEndTimeMs("replaceAdCanvasInfo", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
        return strH == null ? str2 : strH;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String h(java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bv3.o0.h(java.lang.String, java.lang.String):java.lang.String");
    }

    public static final void i(long j16, int i16, String str, String str2, MMActivity activity, SnsInfo snsInfo, mt3.a1 a1Var, int i17, View view, k4 k4Var, int i18, int i19, SnsAdClick snsAdClick, au3.x xVar) {
        int i26;
        kotlinx.coroutines.x0 x0VarB;
        SnsMethodCalculate.markStartTimeMs("requestAdCanvasXml", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
        kotlin.jvm.internal.o.g(activity, "activity");
        mx3.a aVar = new mx3.a();
        aVar.f307504d = false;
        m2.j("OpenAdCanvasHelper", "requestAdCanvasXml() called with: pageId = " + j16 + ", source = " + i16 + ", uxInfo = " + str + ", canvasDynamicInfo = " + str2 + ", adCanvasParams = " + aVar + ", activity = " + activity, null);
        s1 s1VarB = s1.b();
        SnsMethodCalculate.markStartTimeMs("toFromSource", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
        int i27 = 2;
        if (i16 == 1) {
            i26 = i27;
        } else if (i16 != 2) {
            i26 = 1;
        } else {
            i27 = 16;
            i26 = i27;
        }
        SnsMethodCalculate.markEndTimeMs("toFromSource", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
        String strC = s1VarB.c(j16, 0, 0, 0, i26, str, str2, aVar);
        if (!(strC == null || wk5.n0.K(strC)) && mx3.z0.u(strC)) {
            m2.j("OpenAdCanvasHelper", "requestAdCanvasXml() , use cache xml!", null);
            e(strC, i16, snsInfo, a1Var, i17, activity, view, k4Var, i18, i19, snsAdClick, xVar);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1967, 3);
            SnsMethodCalculate.markEndTimeMs("requestAdCanvasXml", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
            return;
        }
        m2.j("OpenAdCanvasHelper", "requestAdCanvasXml() , request xml!", null);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        kotlinx.coroutines.x0 x0Var = f18328c;
        if (x0Var != null) {
            kotlinx.coroutines.y0.c(x0Var, null);
        }
        if (activity instanceof SnsAdAnimProxyUI) {
            x0VarB = kotlinx.coroutines.y0.b();
            f18328c = x0VarB;
            m2.j("OpenAdCanvasHelper", "create mainScope", null);
        } else {
            x0VarB = us4.m.b(activity);
            m2.j("OpenAdCanvasHelper", "create lifecycleScope", null);
        }
        kotlinx.coroutines.x0 x0Var2 = x0VarB;
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        ((b3) kotlinx.coroutines.l.d(x0Var2, kotlinx.coroutines.internal.b0.f293133a.plus(f18327b), null, new j0(h0Var, activity, j16, i16, str, str2, aVar, snsInfo, a1Var, i17, view, k4Var, i18, i19, snsAdClick, xVar, null), 2, null)).N(new k0(h0Var));
        SnsMethodCalculate.markEndTimeMs("requestAdCanvasXml", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
    }

    public final Object j(long j16, int i16, int i17, int i18, String str, String str2, mx3.a aVar, c65.b bVar, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("requestAdCanvasXmlByNet", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
        m2.j("OpenAdCanvasHelper", "requestAdCanvasXml() called with: pageId = " + j16 + ", preload = " + i16 + ", preloadInnerRes = " + i17 + ", source = " + i18 + ", uxInfo = " + str + ", canvasDynamicInfo = " + str2 + ", adCanvasParams = " + aVar + ", keeper = " + bVar, null);
        Object objC = y3.c(10000L, new m0(j16, i16, i17, i18, str, str2, aVar, bVar, null), continuation);
        SnsMethodCalculate.markEndTimeMs("requestAdCanvasXmlByNet", "com.tencent.mm.plugin.sns.ad.utils.OpenAdCanvasHelper");
        return objC;
    }
}
