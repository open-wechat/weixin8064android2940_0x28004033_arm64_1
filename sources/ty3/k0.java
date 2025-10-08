package ty3;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes3.dex */
public final class k0 extends UIComponent {

    /* renamed from: d */
    public FlexibleVideoView f368181d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onBeforeFinish(Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onBeforeFinish", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleVideoViewUIC");
        super.onBeforeFinish(intent);
        SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleVideoViewUIC");
        FlexibleVideoView flexibleVideoView = this.f368181d;
        if (flexibleVideoView != null) {
            FlexibleVideoView.r(flexibleVideoView, false, false, false, 6, null);
        }
        this.f368181d = null;
        SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleVideoViewUIC");
        SnsMethodCalculate.markEndTimeMs("onBeforeFinish", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleVideoViewUIC");
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x00c3  */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r15) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 443
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ty3.k0.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleVideoViewUIC");
        SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleVideoViewUIC");
        FlexibleVideoView flexibleVideoView = this.f368181d;
        if (flexibleVideoView != null) {
            FlexibleVideoView.r(flexibleVideoView, false, false, false, 6, null);
        }
        this.f368181d = null;
        SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleVideoViewUIC");
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleVideoViewUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleVideoViewUIC");
        super.onPause();
        FlexibleVideoView flexibleVideoView = this.f368181d;
        if (flexibleVideoView != null) {
            flexibleVideoView.k(false);
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleVideoViewUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleVideoViewUIC");
        FlexibleVideoView flexibleVideoView = this.f368181d;
        if (flexibleVideoView != null) {
            FlexibleVideoView.m(flexibleVideoView, false, false, false, 7, null);
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleVideoViewUIC");
    }
}
