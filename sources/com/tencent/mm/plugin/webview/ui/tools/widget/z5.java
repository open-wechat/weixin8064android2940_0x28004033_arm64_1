package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* loaded from: classes6.dex */
public class z5 extends FrameLayout {

    /* renamed from: d */
    public final /* synthetic */ MailMMWebView f177463d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z5(MailMMWebView mailMMWebView, Context context) {
        super(context);
        this.f177463d = mailMMWebView;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        MailMMWebView mailMMWebView = this.f177463d;
        if (!mailMMWebView.K && !mailMMWebView.L) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        if (action == 1 || action == 3) {
            mailMMWebView.K = false;
            mailMMWebView.L = false;
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.View
    public void onSizeChanged(int i16, int i17, int i18, int i19) {
        super.onSizeChanged(i16, i17, i18, i19);
        MailMMWebView mailMMWebView = this.f177463d;
        if (this == mailMMWebView.I && mailMMWebView.getTitleHeight() > 0) {
            mailMMWebView.V0();
        } else {
            if (this != mailMMWebView.f176886J || mailMMWebView.getBottomHeight() <= 0) {
                return;
            }
            mailMMWebView.U0();
        }
    }
}
