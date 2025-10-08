package com.tencent.mm.plugin.game.ui;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class s3 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final Drawable f133300d;

    /* renamed from: e, reason: collision with root package name */
    public final int f133301e;

    public s3(GameIndexListView gameIndexListView, Resources resources, int i16) {
        this.f133300d = new ColorDrawable(resources.getColor(i16));
        this.f133301e = resources.getDimensionPixelSize(R.dimen.f36624fx);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        rect.set(0, 0, 0, this.f133301e);
    }

    @Override // androidx.recyclerview.widget.m2
    public void f(Canvas canvas, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        int paddingLeft = recyclerView.getPaddingLeft();
        int width = recyclerView.getWidth() - recyclerView.getPaddingRight();
        int childCount = recyclerView.getChildCount();
        for (int i16 = 0; i16 < childCount - 1; i16++) {
            View childAt = recyclerView.getChildAt(i16);
            View childAt2 = ((ViewGroup) childAt).getChildAt(0);
            if (!(childAt2 instanceof GameBestSellingItemView) && !(childAt2 instanceof GameBestSellingTitle) && !(childAt2 instanceof GameFeedModuleTitle)) {
                int bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) childAt.getLayoutParams())).bottomMargin;
                int i17 = this.f133301e + bottom;
                Drawable drawable = this.f133300d;
                drawable.setBounds(paddingLeft, bottom, width, i17);
                drawable.draw(canvas);
            }
        }
    }
}
