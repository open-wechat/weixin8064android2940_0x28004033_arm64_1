package tz3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f368362d;

    /* renamed from: e */
    public final /* synthetic */ FlexibleLivePhotoView f368363e;

    public l(String str, FlexibleLivePhotoView flexibleLivePhotoView) {
        this.f368362d = str;
        this.f368363e = flexibleLivePhotoView;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$checkShowTranslateResImg$1");
        Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(this.f368362d, null);
        ((rd5.t0) rd5.t0.f344539d).B(new k(bitmapF, this.f368363e));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleLivePhotoView$checkShowTranslateResImg$1");
    }
}
