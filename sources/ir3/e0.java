package ir3;

import com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.y0;

/* loaded from: classes4.dex */
public final class e0 implements y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdOpenAppHalfScreenHelper f272190d;

    public e0(AdOpenAppHalfScreenHelper adOpenAppHalfScreenHelper) {
        this.f272190d = adOpenAppHalfScreenHelper;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper$showBottomSheet$7");
        this.f272190d.o();
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ad.halfscreen.AdOpenAppHalfScreenHelper$showBottomSheet$7");
    }
}
