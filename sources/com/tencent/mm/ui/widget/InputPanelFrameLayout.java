package com.tencent.mm.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import y45.v;
import y45.w;

/* loaded from: classes4.dex */
public class InputPanelFrameLayout extends FrameLayout implements v {

    /* renamed from: d, reason: collision with root package name */
    public w f197872d;

    /* renamed from: e, reason: collision with root package name */
    public v f197873e;

    public InputPanelFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void C2(boolean z16, int i16) {
        v vVar = this.f197873e;
        if (vVar != null) {
            vVar.C2(z16, i16);
        }
    }

    public w getInputPanelHelper() {
        return this.f197872d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f197872d.c();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        this.f197872d.d(i17);
        super.onMeasure(i16, i17);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16) {
            this.f197872d.g();
        } else {
            this.f197872d.c();
        }
    }

    public void setExternalListener(v vVar) {
        this.f197873e = vVar;
    }

    public InputPanelFrameLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f197872d = new w(this, this);
    }
}
