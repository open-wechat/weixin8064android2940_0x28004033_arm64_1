package ss3;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public final class h implements tt3.b {

    /* renamed from: d */
    public static final Map f358786d = new LinkedHashMap();

    /* renamed from: e */
    public static ut3.b f358787e;

    /* JADX WARN: Removed duplicated region for block: B:54:0x0037  */
    @Override // tt3.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.os.Bundle a(ut3.b r9, android.os.Bundle r10) {
        /*
            r8 = this;
            java.lang.String r0 = "onServerCall"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdMMIPCProxy"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            ut3.b r2 = ss3.h.f358787e
            r3 = 0
            if (r2 == 0) goto L37
            java.lang.String r4 = "access$isAlive"
            java.lang.String r5 = "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdMMIPCProxy$Companion"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r5)
            java.lang.String r6 = "isAlive"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r5)
            vt3.b r2 = (vt3.b) r2     // Catch: java.lang.Throwable -> L2c
            or4.e r2 = r2.d()     // Catch: java.lang.Throwable -> L2c
            if (r2 == 0) goto L2c
            android.os.IBinder r2 = r2.asBinder()     // Catch: java.lang.Throwable -> L2c
            if (r2 == 0) goto L2c
            boolean r2 = r2.isBinderAlive()     // Catch: java.lang.Throwable -> L2c
            goto L2d
        L2c:
            r2 = r3
        L2d:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r5)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r5)
            r4 = 1
            if (r2 != r4) goto L37
            goto L38
        L37:
            r4 = r3
        L38:
            java.lang.String r2 = "AdLandingIPCCall"
            r5 = 0
            if (r4 != 0) goto L45
            ss3.h.f358787e = r9
            java.lang.String r4 = "onServerCall() get callback binder!"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r5)
        L45:
            if (r10 == 0) goto L75
            java.lang.String r4 = "obj"
            android.os.Parcelable r4 = r10.getParcelable(r4)     // Catch: java.lang.Throwable -> L73
            if (r4 != 0) goto L51
            goto L75
        L51:
            java.lang.Class r6 = r4.getClass()     // Catch: java.lang.Throwable -> L73
            java.lang.String r6 = r6.getName()     // Catch: java.lang.Throwable -> L73
            java.util.Map r7 = ss3.h.f358786d     // Catch: java.lang.Throwable -> L73
            java.util.LinkedHashMap r7 = (java.util.LinkedHashMap) r7     // Catch: java.lang.Throwable -> L73
            java.lang.Object r6 = r7.get(r6)     // Catch: java.lang.Throwable -> L73
            di5.l r6 = (di5.l) r6     // Catch: java.lang.Throwable -> L73
            if (r6 != 0) goto L69
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)     // Catch: java.lang.Throwable -> L73
            return r5
        L69:
            r6.invoke(r4)     // Catch: java.lang.Throwable -> L73
            java.lang.String r4 = "onServerCall() call success~"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r5)     // Catch: java.lang.Throwable -> L73
            goto L80
        L73:
            r4 = move-exception
            goto L79
        L75:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)     // Catch: java.lang.Throwable -> L73
            return r5
        L79:
            java.lang.String r6 = "call with error"
            java.lang.Object[] r3 = new java.lang.Object[r3]
            com.tencent.mm.sdk.platformtools.m2.n(r2, r4, r6, r3)
        L80:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "onServerCall() called with: callbackResponse = "
            r3.<init>(r4)
            r3.append(r9)
            java.lang.String r9 = ", params = "
            r3.append(r9)
            r3.append(r10)
            java.lang.String r9 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r9, r5)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ss3.h.a(ut3.b, android.os.Bundle):android.os.Bundle");
    }
}
