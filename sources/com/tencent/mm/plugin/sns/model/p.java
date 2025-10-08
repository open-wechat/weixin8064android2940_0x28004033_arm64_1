package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdLandingPagesProxy.BulletCommentEventListener f154805d;

    public p(AdLandingPagesProxy.BulletCommentEventListener bulletCommentEventListener) {
        this.f154805d = bulletCommentEventListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$BulletCommentEventListener$1");
        AdLandingPagesProxy.BulletCommentEventListener bulletCommentEventListener = this.f154805d;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$BulletCommentEventListener");
        boolean z16 = bulletCommentEventListener.f154236h;
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$BulletCommentEventListener");
        if (z16) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$BulletCommentEventListener$1");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("AdLandingPagesProxy.BulletCommentEvent", "BulletEventListener auto dead, info=" + this.f154805d, null);
        try {
            AdLandingPagesProxy.BulletCommentEventListener bulletCommentEventListener2 = this.f154805d;
            SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$BulletCommentEventListener");
            bulletCommentEventListener2.f154236h = true;
            SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$BulletCommentEventListener");
            this.f154805d.dead();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy.BulletCommentEvent", "BulletEventListener auto dead exp=" + e16, null);
        }
        AdLandingPagesProxy.BulletCommentEventListener bulletCommentEventListener3 = this.f154805d;
        AdLandingPagesProxy adLandingPagesProxy = AdLandingPagesProxy.this;
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$BulletCommentEventListener");
        long j16 = bulletCommentEventListener3.f154232d;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$BulletCommentEventListener");
        Long lValueOf = Long.valueOf(j16);
        AdLandingPagesProxy.BulletCommentEventListener bulletCommentEventListener4 = this.f154805d;
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$BulletCommentEventListener");
        long j17 = bulletCommentEventListener4.f154233e;
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$BulletCommentEventListener");
        Long lValueOf2 = Long.valueOf(j17);
        AdLandingPagesProxy.BulletCommentEventListener bulletCommentEventListener5 = this.f154805d;
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$BulletCommentEventListener");
        String str = bulletCommentEventListener5.f154235g;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$BulletCommentEventListener");
        adLandingPagesProxy.CLIENT_CALL("onBulletCommentEvent", lValueOf, lValueOf2, str, Boolean.FALSE);
        AdLandingPagesProxy.BulletCommentEventListener bulletCommentEventListener6 = this.f154805d;
        SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$BulletCommentEventListener");
        bulletCommentEventListener6.f154233e = -1L;
        SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$BulletCommentEventListener");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$BulletCommentEventListener$1");
    }
}
