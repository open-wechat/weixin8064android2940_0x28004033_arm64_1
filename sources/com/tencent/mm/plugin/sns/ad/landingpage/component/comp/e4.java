package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class e4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f153072d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f4 f153073e;

    public e4(f4 f4Var, Bitmap bitmap) {
        this.f153073e = f4Var;
        this.f153072d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent$3$1");
        f4 f4Var = this.f153073e;
        Bitmap bitmap = this.f153072d;
        if (bitmap == null || bitmap.isRecycled()) {
            h4 h4Var = f4Var.f153082f;
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
            boolean z16 = h4Var.H;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
            h4 h4Var2 = f4Var.f153082f;
            String str = f4Var.f153080d;
            if (z16) {
                SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
                Map map = h4Var2.G;
                SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
                ((HashMap) map).put(str, f4Var.f153081e);
            }
            StringBuilder sb6 = new StringBuilder("loadAvatarByUserName end, userName=");
            sb6.append(str);
            sb6.append(", bmp=null, isNeedRetry=");
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
            boolean z17 = h4Var2.H;
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent");
            sb6.append(z17);
            com.tencent.mm.sdk.platformtools.m2.s("AdLandingSocialCardComponent", sb6.toString(), null);
        } else {
            f4Var.f153081e.setImageBitmap(bitmap);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(f4Var.f153081e, "alpha", 0.5f, 1.0f);
            objectAnimatorOfFloat.setDuration(200L);
            objectAnimatorOfFloat.start();
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingSocialCardComponent", "loadAvatarByUserName end, userName=" + f4Var.f153080d + ", w=" + bitmap.getWidth() + ", h=" + bitmap.getHeight(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingSocialCardComponent$3$1");
    }
}
