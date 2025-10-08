package k04;

import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public class f0 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final int f285453d;

    /* renamed from: e, reason: collision with root package name */
    public final int f285454e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g0 f285455f;

    public f0(g0 g0Var, int i16, int i17) {
        this.f285455f = g0Var;
        this.f285453d = i16;
        this.f285454e = i17;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$LSwitchCellAnimator$AnimateSwitchViewOnPreDrawListener");
        g0 g0Var = this.f285455f;
        g0Var.f285460c.getViewTreeObserver().removeOnPreDrawListener(this);
        SnsMethodCalculate.markStartTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$LSwitchCellAnimator");
        SnsMethodCalculate.markEndTimeMs("access$1400", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$LSwitchCellAnimator");
        int i16 = DynamicGridView.f160271x0;
        SnsMethodCalculate.markStartTimeMs("access$712", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        DynamicGridView dynamicGridView = g0Var.f285460c;
        dynamicGridView.f160278i += g0Var.f285458a;
        SnsMethodCalculate.markEndTimeMs("access$712", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        SnsMethodCalculate.markStartTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$LSwitchCellAnimator");
        SnsMethodCalculate.markEndTimeMs("access$1500", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$LSwitchCellAnimator");
        SnsMethodCalculate.markStartTimeMs("access$812", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        dynamicGridView.f160279m += g0Var.f285459b;
        SnsMethodCalculate.markEndTimeMs("access$812", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        DynamicGridView.c(dynamicGridView, this.f285453d, this.f285454e);
        m2.j("DynamicGridView", "id " + dynamicGridView.n(DynamicGridView.b(dynamicGridView)), null);
        if (DynamicGridView.h(dynamicGridView) == null) {
            SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$LSwitchCellAnimator$AnimateSwitchViewOnPreDrawListener");
            return true;
        }
        if (DynamicGridView.h(dynamicGridView) == null) {
            SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$LSwitchCellAnimator$AnimateSwitchViewOnPreDrawListener");
            return true;
        }
        View viewH = DynamicGridView.h(dynamicGridView);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewH, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridView$LSwitchCellAnimator$AnimateSwitchViewOnPreDrawListener", "onPreDraw", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewH.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewH, "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridView$LSwitchCellAnimator$AnimateSwitchViewOnPreDrawListener", "onPreDraw", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewO = dynamicGridView.o(DynamicGridView.b(dynamicGridView));
        SnsMethodCalculate.markStartTimeMs("access$902", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        dynamicGridView.P = viewO;
        SnsMethodCalculate.markEndTimeMs("access$902", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        if (DynamicGridView.h(dynamicGridView) == null) {
            SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$LSwitchCellAnimator$AnimateSwitchViewOnPreDrawListener");
            return true;
        }
        View viewH2 = DynamicGridView.h(dynamicGridView);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(viewH2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridView$LSwitchCellAnimator$AnimateSwitchViewOnPreDrawListener", "onPreDraw", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewH2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewH2, "com/tencent/mm/plugin/sns/ui/previewimageview/DynamicGridView$LSwitchCellAnimator$AnimateSwitchViewOnPreDrawListener", "onPreDraw", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$LSwitchCellAnimator$AnimateSwitchViewOnPreDrawListener");
        return true;
    }
}
