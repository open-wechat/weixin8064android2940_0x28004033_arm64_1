package pu3;

import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class b extends PopupWindow implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public PopupWindow.OnDismissListener f330792d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f330793e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f330794f;

    public b(Context context) {
        super(context);
        super.setOnDismissListener(this);
        this.f330794f = context;
    }

    public void a(float f16) {
        SnsMethodCalculate.markStartTimeMs("dimBehind", "com.tencent.mm.plugin.sns.ad.timeline.feedback.ui.FeedbackPopupWindow");
        try {
            View rootView = getContentView().getRootView();
            WindowManager windowManager = (WindowManager) this.f330794f.getSystemService("window");
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) rootView.getLayoutParams();
            layoutParams.flags |= 2;
            layoutParams.dimAmount = f16;
            windowManager.updateViewLayout(rootView, layoutParams);
        } catch (Throwable unused) {
            m2.s("FeedbackPopupWindow", "the window dim account is set failed!", null);
        }
        SnsMethodCalculate.markEndTimeMs("dimBehind", "com.tencent.mm.plugin.sns.ad.timeline.feedback.ui.FeedbackPopupWindow");
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        PopupWindow.OnDismissListener onDismissListener;
        SnsMethodCalculate.markStartTimeMs("dismiss", "com.tencent.mm.plugin.sns.ad.timeline.feedback.ui.FeedbackPopupWindow");
        try {
            super.dismiss();
        } catch (Throwable unused) {
            if (!this.f330793e && (onDismissListener = this.f330792d) != null) {
                onDismissListener.onDismiss();
            }
        }
        SnsMethodCalculate.markEndTimeMs("dismiss", "com.tencent.mm.plugin.sns.ad.timeline.feedback.ui.FeedbackPopupWindow");
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        SnsMethodCalculate.markStartTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ad.timeline.feedback.ui.FeedbackPopupWindow");
        try {
            this.f330793e = true;
            PopupWindow.OnDismissListener onDismissListener = this.f330792d;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onDismiss", "com.tencent.mm.plugin.sns.ad.timeline.feedback.ui.FeedbackPopupWindow");
    }

    @Override // android.widget.PopupWindow
    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        SnsMethodCalculate.markStartTimeMs("setOnDismissListener", "com.tencent.mm.plugin.sns.ad.timeline.feedback.ui.FeedbackPopupWindow");
        this.f330792d = onDismissListener;
        SnsMethodCalculate.markEndTimeMs("setOnDismissListener", "com.tencent.mm.plugin.sns.ad.timeline.feedback.ui.FeedbackPopupWindow");
    }
}
