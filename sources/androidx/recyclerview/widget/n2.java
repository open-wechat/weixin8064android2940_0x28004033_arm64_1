package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes13.dex */
public class n2 implements w3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.LayoutManager f7857a;

    public n2(RecyclerView.LayoutManager layoutManager) {
        this.f7857a = layoutManager;
    }

    @Override // androidx.recyclerview.widget.w3
    public int a() {
        return this.f7857a.getPaddingLeft();
    }

    @Override // androidx.recyclerview.widget.w3
    public int b() {
        RecyclerView.LayoutManager layoutManager = this.f7857a;
        return layoutManager.getWidth() - layoutManager.getPaddingRight();
    }

    @Override // androidx.recyclerview.widget.w3
    public int c(View view) {
        return this.f7857a.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).leftMargin;
    }

    @Override // androidx.recyclerview.widget.w3
    public int d(View view) {
        return this.f7857a.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).rightMargin;
    }

    @Override // androidx.recyclerview.widget.w3
    public View getChildAt(int i16) {
        return this.f7857a.getChildAt(i16);
    }
}
