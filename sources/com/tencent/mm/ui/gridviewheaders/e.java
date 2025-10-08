package com.tencent.mm.ui.gridviewheaders;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* loaded from: classes10.dex */
public class e extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public int f195579d;

    /* renamed from: e, reason: collision with root package name */
    public int f195580e;

    public e(h hVar, Context context) {
        super(context);
    }

    public int getHeaderId() {
        return this.f195579d;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i16, int i17) {
        View view = (View) getTag();
        if (view.getLayoutParams() == null) {
            view.setLayoutParams(generateDefaultLayoutParams());
        }
        if (view.getVisibility() != 8 && view.getMeasuredHeight() == 0) {
            view.measure(View.MeasureSpec.makeMeasureSpec(this.f195580e, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i16), view.getMeasuredHeight());
    }

    public void setHeaderId(int i16) {
        this.f195579d = i16;
    }

    public void setHeaderWidth(int i16) {
        this.f195580e = i16;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-1, -1);
    }
}
