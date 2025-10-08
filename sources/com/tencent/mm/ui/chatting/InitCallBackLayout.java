package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.tencent.mm.ui.SplashWelcomeView;

/* loaded from: classes6.dex */
public class InitCallBackLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public boolean f186666d;

    /* renamed from: e, reason: collision with root package name */
    public kd f186667e;

    public InitCallBackLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f186666d) {
            return;
        }
        this.f186666d = true;
        kd kdVar = this.f186667e;
        if (kdVar != null) {
            ((SplashWelcomeView) kdVar).c();
        }
    }

    public void setListener(kd kdVar) {
        this.f186667e = kdVar;
    }
}
