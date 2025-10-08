package qs3;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLiveConstants;

/* loaded from: classes4.dex */
public final class b implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f339528a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f339529b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f339530c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f339531d;

    public b(di5.l lVar, Bundle bundle, Context context, String str) {
        this.f339528a = lVar;
        this.f339529b = bundle;
        this.f339530c = context;
        this.f339531d = str;
    }

    @Override // i40.f0
    public void fail() {
        SnsMethodCalculate.markStartTimeMs("fail", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher$launchDynamicPageReally$1");
        m2.j("SnsAd.LandPageLauncher", "start lite app failed!!!", null);
        Bundle bundle = this.f339529b;
        Context context = this.f339530c;
        String str = this.f339531d;
        try {
            j0.f339568a.b(bundle);
            c0.f339534a.b(context, str, bundle);
            di5.l lVar = this.f339528a;
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
            }
        } catch (Throwable th6) {
            pw3.p.c("launchDynamicPageReally_fail", th6);
        }
        SnsMethodCalculate.markEndTimeMs("fail", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher$launchDynamicPageReally$1");
    }

    @Override // i40.f0
    public void success() {
        SnsMethodCalculate.markStartTimeMs(oa.b.SUCCESS, "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher$launchDynamicPageReally$1");
        m2.j("SnsAd.LandPageLauncher", "start lite app success", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(TXLiveConstants.PLAY_EVT_VOD_PLAY_PREPARED, 1);
        di5.l lVar = this.f339528a;
        if (lVar != null) {
            try {
                lVar.invoke(Boolean.TRUE);
            } catch (Throwable th6) {
                pw3.p.c("launchDynamicPageReally", th6);
            }
        }
        SnsMethodCalculate.markEndTimeMs(oa.b.SUCCESS, "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher$launchDynamicPageReally$1");
    }
}
