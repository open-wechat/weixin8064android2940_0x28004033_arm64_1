package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class q6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f155693d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u6 f155694e;

    public q6(u6 u6Var, String str) {
        this.f155694e = u6Var;
        this.f155693d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePureImageComponet$3");
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(this.f155693d, options);
            or3.a.c(u6.L(this.f155694e), bitmapF, options);
            boolean z16 = true;
            or3.d.b(bitmapF != null);
            if (bitmapF == null) {
                z16 = false;
            }
            or3.d.c(z16, u6.L(this.f155694e), "pureImgComp");
            ((rd5.t0) rd5.t0.f344539d).B(new p6(this, bitmapF));
        } catch (Throwable th6) {
            or3.d.b(false);
            or3.d.c(false, u6.L(this.f155694e), "pureImgCompExp");
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagePureImageComponet", "setImageAsync, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPagePureImageComponet$3");
    }
}
