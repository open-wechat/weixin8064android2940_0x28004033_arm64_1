package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes10.dex */
public class o2 implements w3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.LayoutManager f7862a;

    public o2(RecyclerView.LayoutManager layoutManager) {
        this.f7862a = layoutManager;
    }

    @Override // androidx.recyclerview.widget.w3
    public int a() {
        return this.f7862a.getPaddingTop();
    }

    @Override // androidx.recyclerview.widget.w3
    public int b() {
        RecyclerView.LayoutManager layoutManager = this.f7862a;
        return layoutManager.getHeight() - layoutManager.getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.w3
    public int c(View view) {
        return this.f7862a.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).topMargin;
    }

    @Override // androidx.recyclerview.widget.w3
    public int d(View view) {
        return this.f7862a.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.w3
    public View getChildAt(int i16) {
        return this.f7862a.getChildAt(i16);
    }
}
