package com.tencent.mm.plugin.sns.ui;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class v5 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ MaskLinearLayout f160752d;

    public v5(MaskLinearLayout maskLinearLayout) {
        this.f160752d = maskLinearLayout;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.MaskLinearLayout$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/MaskLinearLayout$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        com.tencent.mm.sdk.platformtools.m2.e("test", "touch: " + motionEvent.getAction(), null);
        int i16 = MaskLinearLayout.f156645h;
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.MaskLinearLayout");
        MaskLinearLayout maskLinearLayout = this.f160752d;
        boolean z16 = maskLinearLayout.f156648f;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.MaskLinearLayout");
        if (!z16) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/MaskLinearLayout$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.MaskLinearLayout$2");
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            view.setPressed(true);
            MaskLinearLayout.a(maskLinearLayout);
            view.invalidate();
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.MaskLinearLayout");
            com.tencent.mm.sdk.platformtools.q3 q3Var = maskLinearLayout.f156646d;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.MaskLinearLayout");
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.MaskLinearLayout");
            Runnable runnable = maskLinearLayout.f156647e;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.MaskLinearLayout");
            q3Var.removeCallbacks(runnable);
        } else if (action == 1 || action == 3) {
            SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.MaskLinearLayout");
            com.tencent.mm.sdk.platformtools.q3 q3Var2 = maskLinearLayout.f156646d;
            SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.ui.MaskLinearLayout");
            SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.MaskLinearLayout");
            Runnable runnable2 = maskLinearLayout.f156647e;
            SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.MaskLinearLayout");
            q3Var2.post(runnable2);
        }
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.MaskLinearLayout");
        List<MaskImageView> list = maskLinearLayout.f156649g;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.MaskLinearLayout");
        if (list != null) {
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.MaskLinearLayout");
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.MaskLinearLayout");
            for (MaskImageView maskImageView : list) {
                maskImageView.p(maskImageView, motionEvent);
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/MaskLinearLayout$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.MaskLinearLayout$2");
        return false;
    }
}
