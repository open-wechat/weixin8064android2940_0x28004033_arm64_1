package com.tencent.mm.blink;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.q3;
import ol.k;
import ol.l;

/* loaded from: classes9.dex */
public class FirstScreenFrameLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public l f60324d;

    public FirstScreenFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f60324d != null) {
            new q3(Looper.getMainLooper()).postAtFrontOfQueue(new k(this));
        }
    }

    @Override // android.view.View
    public void setPadding(int i16, int i17, int i18, int i19) {
        super.setPadding(i16, i17, i18, i19);
    }

    public FirstScreenFrameLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
