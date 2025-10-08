package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class k1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f153139d;

    /* renamed from: e */
    public final /* synthetic */ l1 f153140e;

    public k1(l1 l1Var, Bitmap bitmap) {
        this.f153140e = l1Var;
        this.f153139d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$6$1");
        Bitmap bitmap = this.f153139d;
        if (bitmap != null && !bitmap.isRecycled()) {
            l1 l1Var = this.f153140e;
            l1Var.f153156e.setImageBitmap(bitmap);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(l1Var.f153156e, "alpha", 0.5f, 1.0f);
            objectAnimatorOfFloat.setDuration(200L);
            objectAnimatorOfFloat.start();
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingHBCardComponent", "loadAvatarByUserName end, userName=" + l1Var.f153155d + ", w=" + bitmap.getWidth() + ", h=" + bitmap.getHeight(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHBCardComponent$6$1");
    }
}
