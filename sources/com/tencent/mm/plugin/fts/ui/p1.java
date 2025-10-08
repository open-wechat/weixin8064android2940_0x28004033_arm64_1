package com.tencent.mm.plugin.fts.ui;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class p1 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final int f129831d;

    /* renamed from: e */
    public final Paint f129832e = new Paint(1);

    public p1(FTSChattingConvUI fTSChattingConvUI) {
        this.f129831d = (int) fTSChattingConvUI.getResources().getDimension(R.dimen.j);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        super.e(rect, view, recyclerView, e3Var);
        int i16 = this.f129831d;
        rect.set(i16, i16, i16, i16);
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas canvas, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        Paint paint = this.f129832e;
        paint.setColor(-2434342);
        paint.setStrokeWidth(1.0f);
        paint.setStyle(Paint.Style.FILL);
        int childCount = recyclerView.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = recyclerView.getChildAt(i16);
            int i17 = this.f129831d;
            if (i16 == 1 || i16 == 4) {
                canvas.drawLine(childAt.getLeft() - i17, childAt.getTop(), childAt.getLeft() - i17, childAt.getBottom(), paint);
                canvas.drawLine(childAt.getRight() + i17, childAt.getTop(), childAt.getRight() + i17, childAt.getBottom(), paint);
            } else if (i16 == 7) {
                canvas.drawLine(childAt.getLeft() - i17, childAt.getTop(), childAt.getLeft() - i17, childAt.getBottom(), paint);
            }
        }
    }
}
