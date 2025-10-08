package ir3;

import com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.y0;

/* loaded from: classes4.dex */
public final class v implements y0 {

    /* renamed from: d */
    public final /* synthetic */ AdGalleryOpenAppHalfScreenHelper f272213d;

    public v(AdGalleryOpenAppHalfScreenHelper adGalleryOpenAppHalfScreenHelper) {
        this.f272213d = adGalleryOpenAppHalfScreenHelper;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper$setOnBottomSheetDismissListener$1");
        this.f272213d.o();
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ad.halfscreen.AdGalleryOpenAppHalfScreenHelper$setOnBottomSheetDismissListener$1");
    }
}
