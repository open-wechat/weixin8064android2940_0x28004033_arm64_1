package k04;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public class c0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f285440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DynamicGridView f285441e;

    public c0(DynamicGridView dynamicGridView, View view) {
        this.f285441e = dynamicGridView;
        this.f285440d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$8");
        DynamicGridView dynamicGridView = this.f285441e;
        DynamicGridView.f(dynamicGridView, false);
        DynamicGridView.g(dynamicGridView);
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        BitmapDrawable bitmapDrawable = dynamicGridView.f160273d;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        if (bitmapDrawable != null) {
            SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
            j0 j0Var = dynamicGridView.H;
            SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
            if (j0Var != null) {
                SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
                j0 j0Var2 = dynamicGridView.H;
                SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
                ((n) j0Var2).a();
            }
        }
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        dynamicGridView.v(this.f285440d);
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        m2.j("DynamicGridView", "animate end", null);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$8");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$8");
        DynamicGridView dynamicGridView = this.f285441e;
        DynamicGridView.f(dynamicGridView, true);
        DynamicGridView.g(dynamicGridView);
        m2.j("DynamicGridView", "animate start", null);
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$8");
    }
}
