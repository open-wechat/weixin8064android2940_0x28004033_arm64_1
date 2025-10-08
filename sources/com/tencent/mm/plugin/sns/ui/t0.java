package com.tencent.mm.plugin.sns.ui;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class t0 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ AsyncMaskImageView f160630d;

    public t0(AsyncMaskImageView asyncMaskImageView) {
        this.f160630d = asyncMaskImageView;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        SnsMethodCalculate.markStartTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.AsyncMaskImageView$2");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/AsyncMaskImageView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int i16 = AsyncMaskImageView.f156486h;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.AsyncMaskImageView");
        AsyncMaskImageView asyncMaskImageView = this.f160630d;
        boolean z16 = asyncMaskImageView.f156490g;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.AsyncMaskImageView");
        boolean z17 = false;
        if (!z16) {
            ie0.a.i(false, this, "com/tencent/mm/plugin/sns/ui/AsyncMaskImageView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.AsyncMaskImageView$2");
            return false;
        }
        asyncMaskImageView.getClass();
        SnsMethodCalculate.markStartTimeMs("updateState", "com.tencent.mm.plugin.sns.ui.AsyncMaskImageView");
        int action = motionEvent.getAction();
        if (action == 0) {
            view.setPressed(true);
            view.invalidate();
            asyncMaskImageView.f156487d.removeCallbacks(asyncMaskImageView.f156488e);
        } else if (action == 1 || action == 3) {
            asyncMaskImageView.f156487d.post(asyncMaskImageView.f156488e);
        }
        if (!asyncMaskImageView.isClickable() && !asyncMaskImageView.isLongClickable()) {
            z17 = true;
        }
        SnsMethodCalculate.markEndTimeMs("updateState", "com.tencent.mm.plugin.sns.ui.AsyncMaskImageView");
        ie0.a.i(z17, this, "com/tencent/mm/plugin/sns/ui/AsyncMaskImageView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        SnsMethodCalculate.markEndTimeMs("onTouch", "com.tencent.mm.plugin.sns.ui.AsyncMaskImageView$2");
        return z17;
    }
}
