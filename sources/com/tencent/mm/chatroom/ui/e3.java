package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public class e3 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final Paint f61212d;

    /* renamed from: e */
    public final int f61213e;

    public e3(Context context) {
        this.f61213e = is4.a.b(context, 8);
        Paint paint = new Paint();
        this.f61212d = paint;
        paint.setColor(context.getResources().getColor(R.color.c));
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        super.e(rect, view, recyclerView, e3Var);
        rect.bottom = this.f61213e;
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas canvas, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        int childCount = recyclerView.getChildCount();
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = recyclerView.getChildAt(i16);
            canvas.drawRect(paddingLeft, childAt.getBottom(), width, childAt.getBottom() + this.f61213e, this.f61212d);
        }
    }
}
