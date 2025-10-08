package qs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final d0 f339545d = new d0();

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghIdUtil$linkToLandingPageProxy$1$1$1");
        m2.j("SnsAd.PageParameter", "the linking has been done", null);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghIdUtil$linkToLandingPageProxy$1$1$1");
    }
}
