package com.tencent.mm.plugin.sns.ad.landingpage.helper.anim;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class v implements bv3.y {
    public void a(String str, Bitmap bitmap) {
        SnsMethodCalculate.markStartTimeMs("putBitmap", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$23");
        SnsMethodCalculate.markStartTimeMs("access$3900", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        synchronized (i0.class) {
            SnsMethodCalculate.markStartTimeMs("pubBitmapToCache", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
            if (!TextUtils.isEmpty(str) && bitmap != null && !bitmap.isRecycled()) {
                ((rj.l) i0.V).j(str, bitmap);
            }
            SnsMethodCalculate.markEndTimeMs("pubBitmapToCache", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        }
        SnsMethodCalculate.markEndTimeMs("access$3900", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper");
        SnsMethodCalculate.markEndTimeMs("putBitmap", "com.tencent.mm.plugin.sns.ad.landingpage.helper.anim.AdLandingPageEggCardHelper$23");
    }
}
