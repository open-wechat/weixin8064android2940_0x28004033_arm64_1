package com.tencent.mm.plugin.choosemsgfile.logic.ui;

import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes13.dex */
public class k extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final ColorDrawable f90160d = new ColorDrawable(a3.f181964e.getColor(R.color.f35791lz));

    /* renamed from: e, reason: collision with root package name */
    public final int f90161e = (int) a3.f181964e.getDimension(R.dimen.f36380f);

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f90162f;

    public k(l lVar) {
        this.f90162f = lVar;
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas canvas, RecyclerView recyclerView, e3 e3Var) {
        fo1.a aVarV;
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = recyclerView.getChildAt(i16);
            if (childAt.getTag() != null && ((aVarV = this.f90162f.f90163d.v(((Integer) childAt.getTag()).intValue() + 1)) == null || aVarV.h() != 0)) {
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin;
                int i17 = this.f90161e + bottom;
                ColorDrawable colorDrawable = this.f90160d;
                colorDrawable.setBounds(paddingLeft, bottom, width, i17);
                colorDrawable.draw(canvas);
            }
        }
    }
}
