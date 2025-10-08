package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class u1 implements com.tencent.mm.plugin.sns.model.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g2 f153227a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f153228b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f153229c;

    public u1(g2 g2Var, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.h0 h0Var2) {
        this.f153227a = g2Var;
        this.f153228b = h0Var;
        this.f153229c = h0Var2;
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void a(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$mOnBulletCommentClickListener$1$onClick$1");
        JSONObject jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingHalfEggCardComponent", "onBulletCommentCallback, retJson==null", null);
            SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$mOnBulletCommentClickListener$1$onClick$1");
            return;
        }
        g2 g2Var = this.f153227a;
        kotlin.jvm.internal.h0 h0Var = this.f153228b;
        kotlin.jvm.internal.h0 h0Var2 = this.f153229c;
        boolean zOptBoolean = jSONObject.optBoolean("isSuccess", false);
        long jOptLong = jSONObject.optLong("finderFeedId");
        String strOptString = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_COMMENT);
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", "onBulletCommentCallback, feedId=" + jOptLong + ", comment=" + strOptString + ", isSucc=" + zOptBoolean, null);
        SnsMethodCalculate.markStartTimeMs("access$getMFinderFeedId$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        long j16 = g2Var.V;
        SnsMethodCalculate.markEndTimeMs("access$getMFinderFeedId$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        if (jOptLong != j16 || !((String) h0Var.f292782d).equals(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingHalfEggCardComponent", "onBulletCommentCallback, not match", null);
            SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$mOnBulletCommentClickListener$1$onClick$1");
            return;
        }
        if (zOptBoolean) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1970, 12);
            String strI = g2Var.s().i();
            SnsMethodCalculate.markStartTimeMs("access$getMCurrentShowCardId$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            String str = g2Var.Q;
            SnsMethodCalculate.markEndTimeMs("access$getMCurrentShowCardId$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.j0.i(strI, str, (String) h0Var.f292782d, true);
        } else {
            ((rd5.t0) rd5.t0.f344539d).B(new t1(g2Var, h0Var2));
        }
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$mOnBulletCommentClickListener$1$onClick$1");
    }

    @Override // com.tencent.mm.plugin.sns.model.t
    public void b(int i16, int i17, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$mOnBulletCommentClickListener$1$onClick$1");
        SnsMethodCalculate.markEndTimeMs("onCallback", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$mOnBulletCommentClickListener$1$onClick$1");
    }
}
