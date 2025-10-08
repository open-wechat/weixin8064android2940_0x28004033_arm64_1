package com.tencent.mm.ui.tools;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes10.dex */
public class PressImageView extends ImageView {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.sdk.platformtools.q3 f196896d;

    /* renamed from: e, reason: collision with root package name */
    public Runnable f196897e;

    /* renamed from: f, reason: collision with root package name */
    public final int f196898f;

    public PressImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f196898f = 90;
        this.f196896d = new com.tencent.mm.sdk.platformtools.q3();
        this.f196897e = new m6(this);
        super.setOnTouchListener(new n6(this));
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isPressed()) {
            canvas.drawARGB(this.f196898f, 0, 0, 0);
        }
    }

    @Override // android.view.View
    @Deprecated
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        nh5.a.g(null, false);
    }
}
