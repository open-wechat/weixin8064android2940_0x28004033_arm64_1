package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes14.dex */
public final class s1 extends t1 {
    public s1(RecyclerView.LayoutManager layoutManager) {
        super(layoutManager, null);
    }

    @Override // androidx.recyclerview.widget.t1
    public int b(View view) {
        return this.f7911a.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.t1
    public int c(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return this.f7911a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.t1
    public int d(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        return this.f7911a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
    }

    @Override // androidx.recyclerview.widget.t1
    public int e(View view) {
        return this.f7911a.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
    }

    @Override // androidx.recyclerview.widget.t1
    public int f() {
        return this.f7911a.getHeight();
    }

    @Override // androidx.recyclerview.widget.t1
    public int g() {
        RecyclerView.LayoutManager layoutManager = this.f7911a;
        return layoutManager.getHeight() - layoutManager.getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.t1
    public int h() {
        return this.f7911a.getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.t1
    public int i() {
        return this.f7911a.getHeightMode();
    }

    @Override // androidx.recyclerview.widget.t1
    public int j() {
        return this.f7911a.getWidthMode();
    }

    @Override // androidx.recyclerview.widget.t1
    public int k() {
        return this.f7911a.getPaddingTop();
    }

    @Override // androidx.recyclerview.widget.t1
    public int l() {
        RecyclerView.LayoutManager layoutManager = this.f7911a;
        return (layoutManager.getHeight() - layoutManager.getPaddingTop()) - layoutManager.getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.t1
    public int n(View view) {
        RecyclerView.LayoutManager layoutManager = this.f7911a;
        Rect rect = this.f7913c;
        layoutManager.getTransformedBoundingBox(view, true, rect);
        return rect.bottom;
    }

    @Override // androidx.recyclerview.widget.t1
    public int o(View view) {
        RecyclerView.LayoutManager layoutManager = this.f7911a;
        Rect rect = this.f7913c;
        layoutManager.getTransformedBoundingBox(view, true, rect);
        return rect.top;
    }

    @Override // androidx.recyclerview.widget.t1
    public void p(int i16) {
        this.f7911a.offsetChildrenVertical(i16);
    }
}
