package rz3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class k implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveContentView f351199d;

    public k(ImproveContentView improveContentView) {
        this.f351199d = improveContentView;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        SnsMethodCalculate.markStartTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setText$$inlined$doOnLayout$1");
        view.removeOnLayoutChangeListener(this);
        ImproveContentView improveContentView = this.f351199d;
        improveContentView.post(new l(improveContentView));
        SnsMethodCalculate.markEndTimeMs("onLayoutChange", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveContentView$setText$$inlined$doOnLayout$1");
    }
}
