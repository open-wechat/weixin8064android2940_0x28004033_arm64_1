package com.tencent.mm.ui.chatting.presenter;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class j extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final ColorDrawable f189933d;

    /* renamed from: e */
    public final int f189934e;

    /* renamed from: f */
    public final /* synthetic */ s f189935f;

    public j(s sVar) {
        this.f189935f = sVar;
        this.f189933d = new ColorDrawable(sVar.f189995d.getResources().getColor(R.color.lz));
        this.f189934e = (int) sVar.f189995d.getResources().getDimension(R.dimen.f);
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas canvas, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = recyclerView.getChildAt(i16);
            if (childAt.getTag() != null) {
                com.tencent.mm.ui.chatting.adapter.f0 f0VarI = this.f189935f.i(((Integer) childAt.getTag()).intValue() + 1);
                if (f0VarI == null || f0VarI.a() != Integer.MAX_VALUE) {
                    int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin;
                    int i17 = this.f189934e + bottom;
                    ColorDrawable colorDrawable = this.f189933d;
                    colorDrawable.setBounds(paddingLeft, bottom, width, i17);
                    colorDrawable.draw(canvas);
                }
            }
        }
    }
}
