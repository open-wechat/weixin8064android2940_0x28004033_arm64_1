package iv3;

import android.os.Build;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class r1 {
    public r1(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a() {
        SnsMethodCalculate.markStartTimeMs("disablePagPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$Companion");
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_sns_ad_disable_adfirework_pag_play_android, 0) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("AdFireworkCheerComponent", "disablePagPlayInOs14:android os >= 34, shouldDisablePlay " + z16, null);
        if (Build.VERSION.SDK_INT < 34) {
            com.tencent.mm.sdk.platformtools.m2.j("AdFireworkCheerComponent", "disablePagPlayInOs14:android os < 34, not disable play", null);
            SnsMethodCalculate.markEndTimeMs("disablePagPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$Companion");
            return false;
        }
        if (z16) {
            c(9);
        }
        SnsMethodCalculate.markEndTimeMs("disablePagPlay", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$Companion");
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(com.tencent.mm.plugin.sns.storage.SnsInfo r10) {
        /*
            r9 = this;
            java.lang.String r0 = "getFireworkGoldColor"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$Companion"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "com.tencent.mm.plugin.sns.storage.adsocial.ColorEntity"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.storage.adsocial.FireworkCheerInfo"
            java.lang.String r4 = "getLikedColor"
            r5 = 0
            if (r10 == 0) goto L33
            com.tencent.mm.plugin.sns.storage.ADXml r6 = r10.getAdXml()
            if (r6 == 0) goto L33
            zx3.c r6 = r6.adSocialInfo
            if (r6 == 0) goto L33
            zx3.p r6 = r6.f447926m
            if (r6 == 0) goto L33
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r3)
            zx3.m r6 = r6.f447981a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r3)
            if (r6 == 0) goto L33
            java.lang.String r7 = "getColor"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r2)
            java.lang.String r6 = r6.f447974a
            goto L34
        L33:
            r6 = r5
        L34:
            uu3.s3 r7 = uu3.s3.f376019a
            boolean r8 = com.tencent.mm.ui.oj.C()
            if (r8 != 0) goto L3d
            goto L71
        L3d:
            if (r10 == 0) goto L61
            com.tencent.mm.plugin.sns.storage.ADXml r10 = r10.getAdXml()
            if (r10 == 0) goto L61
            zx3.c r10 = r10.adSocialInfo
            if (r10 == 0) goto L61
            zx3.p r10 = r10.f447926m
            if (r10 == 0) goto L61
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r3)
            zx3.m r10 = r10.f447981a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r3)
            if (r10 == 0) goto L61
            java.lang.String r3 = "getColorDark"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r2)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r2)
            java.lang.String r5 = r10.f447975b
        L61:
            if (r5 == 0) goto L6c
            boolean r10 = wk5.n0.K(r5)
            if (r10 == 0) goto L6a
            goto L6c
        L6a:
            r10 = 0
            goto L6d
        L6c:
            r10 = 1
        L6d:
            if (r10 == 0) goto L70
            goto L71
        L70:
            r6 = r5
        L71:
            if (r6 != 0) goto L75
            java.lang.String r6 = ""
        L75:
            android.content.Context r10 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r2 = 2131102168(0x7f0609d8, float:1.7816766E38)
            int r10 = r10.getColor(r2)
            int r10 = r7.w(r6, r10)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: iv3.r1.b(com.tencent.mm.plugin.sns.storage.SnsInfo):int");
    }

    public final void c(int i16) {
        SnsMethodCalculate.markStartTimeMs("idKeyReport", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$Companion");
        com.tencent.mm.sdk.platformtools.m2.j("AdFireworkCheerComponent", "adIdKeyReport:" + i16, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(2037, i16);
        SnsMethodCalculate.markEndTimeMs("idKeyReport", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$Companion");
    }
}
