package tz3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.gi;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.MultiTouchImageView;

/* loaded from: classes4.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f368359d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FlexibleLivePhotoView f368360e;

    public k(Bitmap bitmap, FlexibleLivePhotoView flexibleLivePhotoView) {
        this.f368359d = bitmap;
        this.f368360e = flexibleLivePhotoView;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$checkShowTranslateResImg$1$1");
        FlexibleLivePhotoView flexibleLivePhotoView = this.f368360e;
        Bitmap bitmap = this.f368359d;
        if (bitmap != null) {
            flexibleLivePhotoView.m("set trans img success");
            v0 v0VarD = FlexibleLivePhotoView.d(flexibleLivePhotoView);
            if (v0VarD == null) {
                kotlin.jvm.internal.o.o("snsInfoFlipCallback");
                throw null;
            }
            ((gi) v0VarD).b(FlexibleLivePhotoView.e(flexibleLivePhotoView), FlexibleLivePhotoView.c(flexibleLivePhotoView));
            FlexibleLivePhotoView.e(flexibleLivePhotoView).setEnableHorLongBmpMode(true);
            MultiTouchImageView multiTouchImageViewE = FlexibleLivePhotoView.e(flexibleLivePhotoView);
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            multiTouchImageViewE.f186055o = width;
            multiTouchImageViewE.f186056p = height;
            FlexibleLivePhotoView.e(flexibleLivePhotoView).setImageBitmap(bitmap);
            FlexibleLivePhotoView.e(flexibleLivePhotoView).setVisibility(0);
            int width2 = bitmap.getWidth();
            SnsMethodCalculate.markStartTimeMs("access$setBmWidth$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
            flexibleLivePhotoView.f159298z = width2;
            SnsMethodCalculate.markEndTimeMs("access$setBmWidth$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
            int height2 = bitmap.getHeight();
            SnsMethodCalculate.markStartTimeMs("access$setBmHeight$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
            flexibleLivePhotoView.A = height2;
            SnsMethodCalculate.markEndTimeMs("access$setBmHeight$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
            SnsMethodCalculate.markStartTimeMs("access$getBmWidth$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
            int i16 = flexibleLivePhotoView.f159298z;
            SnsMethodCalculate.markEndTimeMs("access$getBmWidth$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
            SnsMethodCalculate.markStartTimeMs("access$getBmHeight$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
            int i17 = flexibleLivePhotoView.A;
            SnsMethodCalculate.markEndTimeMs("access$getBmHeight$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
            FlexibleLivePhotoView.q(flexibleLivePhotoView, i16, i17, false, null, 12, null);
            FlexibleLivePhotoView.e(flexibleLivePhotoView).post(new j(flexibleLivePhotoView));
            FlexibleLivePhotoView.h(flexibleLivePhotoView);
        } else {
            m2.e("MicroMsg.FlexibleLivePhotoView", "set trans img error", null);
            f fVar = f.f368342f;
            int i18 = FlexibleLivePhotoView.F;
            SnsMethodCalculate.markStartTimeMs("access$setBigImageDownLoadState$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
            flexibleLivePhotoView.f159295w = fVar;
            SnsMethodCalculate.markEndTimeMs("access$setBigImageDownLoadState$p", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$checkShowTranslateResImg$1$1");
    }
}
