package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public class g4 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final Paint f61250d;

    /* renamed from: e */
    public final Paint f61251e;

    /* renamed from: f */
    public final int f61252f;

    /* renamed from: g */
    public final int f61253g;

    public g4(Context context, float f16, float f17) {
        this.f61252f = is4.a.a(context, f16);
        this.f61253g = is4.a.a(context, f17);
        Paint paint = new Paint();
        this.f61250d = paint;
        paint.setColor(context.getResources().getColor(R.color.BW_0_Alpha_0_1));
        Paint paint2 = new Paint();
        this.f61251e = paint2;
        paint2.setColor(context.getResources().getColor(R.color.BW_93));
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        super.e(rect, view, recyclerView, e3Var);
        rect.bottom = this.f61252f;
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas canvas, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        int childCount = recyclerView.getChildCount();
        int paddingLeft = recyclerView.getPaddingLeft();
        int i16 = this.f61253g + paddingLeft;
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = recyclerView.getChildAt(i17);
            float bottom = childAt.getBottom();
            float bottom2 = childAt.getBottom() + this.f61252f;
            if (i17 == childCount - 1) {
                canvas.drawRect(paddingLeft, bottom, width, bottom2, this.f61251e);
            } else {
                canvas.drawRect(i16, bottom, width, bottom2, this.f61250d);
            }
        }
    }
}
