package com.tencent.mm.plugin.fts.ui;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes3.dex */
public class u2 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final int f129857d;

    /* renamed from: e */
    public final int f129858e;

    /* renamed from: f */
    public final Paint f129859f = new Paint(1);

    public u2(FTSServiceNotifyUI fTSServiceNotifyUI) {
        this.f129857d = is4.a.b(fTSServiceNotifyUI.getContext(), 37);
        this.f129858e = is4.a.b(fTSServiceNotifyUI.getContext(), 18);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        super.e(rect, view, recyclerView, e3Var);
        int i16 = this.f129857d;
        int i17 = this.f129858e;
        rect.set(i16, i17, i16, i17);
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas canvas, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        Paint paint = this.f129859f;
        paint.setColor(-2434342);
        paint.setStrokeWidth(1.0f);
        paint.setStyle(Paint.Style.FILL);
        int childCount = recyclerView.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = recyclerView.getChildAt(i16);
            if (i16 == 0) {
                int right = childAt.getRight();
                int i17 = this.f129857d;
                canvas.drawLine(right + i17, childAt.getTop(), childAt.getRight() + i17, childAt.getBottom(), paint);
            }
        }
    }
}
