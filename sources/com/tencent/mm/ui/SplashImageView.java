package com.tencent.mm.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class SplashImageView extends ImageView {

    /* renamed from: d, reason: collision with root package name */
    public boolean f185499d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.chatting.kd f185500e;

    public SplashImageView(Context context) {
        super(context);
        setBackgroundDrawable(getContext().getDrawable(R.drawable.cgq));
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        setBackgroundDrawable(getContext().getDrawable(R.drawable.cgq));
        if (this.f185499d) {
            return;
        }
        this.f185499d = true;
        com.tencent.mm.ui.chatting.kd kdVar = this.f185500e;
        if (kdVar != null) {
            ((SplashWelcomeView) kdVar).c();
        }
    }

    public void setOnDrawListener(com.tencent.mm.ui.chatting.kd kdVar) {
        this.f185500e = kdVar;
    }

    public SplashImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackgroundDrawable(getContext().getDrawable(R.drawable.cgq));
    }

    public SplashImageView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        setBackgroundDrawable(getContext().getDrawable(R.drawable.cgq));
    }
}
