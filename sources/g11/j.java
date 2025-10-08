package g11;

import android.content.Context;
import android.view.View;
import cb1.d3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible;
import com.tencent.mm.plugin.appbrand.ad.ui.AppBrandAdUI;
import com.tencent.mm.plugin.appbrand.ad.ui.AppBrandAdUI1;
import com.tencent.mm.plugin.appbrand.ad.ui.AppBrandAdUI2;
import com.tencent.mm.plugin.appbrand.ad.ui.AppBrandAdUI3;
import com.tencent.mm.plugin.appbrand.ad.ui.AppBrandAdUI4;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.repairer.config.ad.RepairerConfigAppBrandAdOpen;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import v55.c1;

/* loaded from: classes8.dex */
public abstract class j {

    /* renamed from: a */
    public static final Map f235055a;

    /* renamed from: b */
    public static final Set f235056b;

    static {
        HashMap map = new HashMap();
        map.put(":appbrand0", AppBrandAdUI.class);
        map.put(":appbrand1", AppBrandAdUI1.class);
        map.put(":appbrand2", AppBrandAdUI2.class);
        map.put(":appbrand3", AppBrandAdUI3.class);
        map.put(":appbrand4", AppBrandAdUI4.class);
        f235055a = Collections.unmodifiableMap(map);
        HashSet hashSet = new HashSet();
        f235056b = hashSet;
        hashSet.add(com.tencent.mm.plugin.appbrand.ad.jsapi.n.NAME);
        hashSet.add(com.tencent.mm.plugin.appbrand.ad.jsapi.m.NAME);
        hashSet.add(com.tencent.mm.plugin.appbrand.ad.jsapi.k.NAME);
        hashSet.add(com.tencent.mm.plugin.appbrand.ad.jsapi.i.NAME);
        hashSet.add(com.tencent.mm.plugin.appbrand.ad.jsapi.g.NAME);
        hashSet.add(com.tencent.mm.plugin.appbrand.ad.jsapi.s.NAME);
        hashSet.add(w71.o.NAME);
        hashSet.add(w71.q.NAME);
        hashSet.add(w71.n.NAME);
        hashSet.add(w71.p.NAME);
        hashSet.add(w71.m.NAME);
    }

    public static boolean a(AppBrandInitConfigWC appBrandInitConfigWC) {
        boolean z16 = true;
        if (k6.W2) {
            int iG = c1.f378898a.g(new RepairerConfigAppBrandAdOpen());
            if (iG != 0 && iG == 1) {
                return true;
            }
        }
        if (!d.b()) {
            m2.j("MicroMsg.AppBrandAdUtils[AppBrandSplashAd]", "isAdContact, showad experiment closed", null);
            return false;
        }
        boolean z17 = appBrandInitConfigWC.f() ? appBrandInitConfigWC.f72864c2 : appBrandInitConfigWC.f72863b2;
        if (d.a()) {
            m2.j("MicroMsg.AppBrandAdUtils[AppBrandSplashAd]", "isAdContact, set to all show ad", null);
        } else {
            z16 = z17;
        }
        m2.j("MicroMsg.AppBrandAdUtils[AppBrandSplashAd]", "isAdContact, appId:%s, canShowAd:%s", appBrandInitConfigWC.f72848d, Boolean.valueOf(z16));
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(com.tencent.mm.plugin.appbrand.k6 r10, com.tencent.mm.plugin.appbrand.task.c0 r11, boolean r12) {
        /*
            int r11 = r11.ordinal()
            r0 = 3
            r1 = 2
            r2 = 1
            if (r11 == 0) goto L12
            if (r11 == r2) goto L10
            if (r11 == r1) goto Le
            goto L12
        Le:
            r11 = r0
            goto L13
        L10:
            r11 = r1
            goto L13
        L12:
            r11 = r2
        L13:
            com.tencent.mm.plugin.appbrand.report.quality.QualitySessionRuntime r3 = com.tencent.mm.plugin.appbrand.report.quality.c.a(r10)
            if (r3 != 0) goto L2b
            com.tencent.mm.plugin.appbrand.report.quality.QualitySession r3 = new com.tencent.mm.plugin.appbrand.report.quality.QualitySession
            java.lang.String r5 = ""
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r6 = r10.a0()
            com.tencent.mm.plugin.appbrand.report.AppBrandStatObject r7 = r10.H1()
            r8 = 0
            r4 = r3
            r4.<init>(r5, r6, r7, r8)
        L2b:
            com.tencent.mm.plugin.report.service.g0 r10 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r4 = 7
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r5 = 0
            java.lang.String r6 = r3.f83043e
            r4[r5] = r6
            int r5 = r3.f83047i
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4[r2] = r5
            int r5 = r3.f83044f
            if (r5 == r2) goto L4d
            if (r5 == r1) goto L4a
            if (r5 == r0) goto L47
            r2 = 0
            goto L4f
        L47:
            fl.e0 r2 = fl.e0.demo
            goto L4f
        L4a:
            fl.e0 r2 = fl.e0.debug
            goto L4f
        L4d:
            fl.e0 r2 = fl.e0.release
        L4f:
            r4[r1] = r2
            int r1 = r3.f83045g
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r4[r0] = r1
            int r0 = r3.f83046h
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1 = 4
            r4[r1] = r0
            r0 = 5
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r4[r0] = r11
            java.lang.Integer r11 = java.lang.Integer.valueOf(r12)
            r12 = 6
            r4[r12] = r11
            r11 = 21052(0x523c, float:2.95E-41)
            r10.c(r11, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g11.j.b(com.tencent.mm.plugin.appbrand.k6, com.tencent.mm.plugin.appbrand.task.c0, boolean):void");
    }

    public static void c(q qVar) {
        if (!AppBrandRuntimeWCAccessible.isGame(qVar.getRuntime())) {
            cb1.i iVar = qVar.getFakeActionBar().f234987f;
            iVar.setCapsuleContentAreaMarginEnd(iVar.getContext().getResources().getDimensionPixelSize(R.dimen.lt));
            return;
        }
        View actionView = qVar.getFakeActionBar().getActionView();
        kotlin.jvm.internal.o.g(actionView, "<this>");
        Context context = actionView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d3.a(actionView, context, false);
        cb1.i iVar2 = qVar.getFakeActionBar().f234987f;
        kotlin.jvm.internal.o.g(iVar2, "<this>");
        Context context2 = iVar2.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        d3.c(iVar2, context2, false);
    }
}
