package gz3;

import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class b implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ SnsImproveCoverLayout f257174d;

    /* renamed from: e */
    public final /* synthetic */ View f257175e;

    public b(SnsImproveCoverLayout snsImproveCoverLayout, View view) {
        this.f257174d = snsImproveCoverLayout;
        this.f257175e = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        SnsMethodCalculate.markStartTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout$addView$1");
        SnsImproveCoverLayout snsImproveCoverLayout = this.f257174d;
        snsImproveCoverLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        SnsMethodCalculate.markStartTimeMs("access$addViewImpl", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout");
        snsImproveCoverLayout.a(this.f257175e);
        SnsMethodCalculate.markEndTimeMs("access$addViewImpl", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout");
        SnsMethodCalculate.markEndTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout$addView$1");
    }
}
