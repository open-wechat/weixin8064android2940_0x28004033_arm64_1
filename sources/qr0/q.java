package qr0;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;

/* loaded from: classes12.dex */
public final class q extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final x3.d f339233d;

    public q(x3.d insets) {
        kotlin.jvm.internal.o.g(insets, "insets");
        this.f339233d = insets;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        if (parent.getAdapter() == null) {
            return;
        }
        x3.d dVar = this.f339233d;
        outRect.top = dVar.f419669b;
        outRect.bottom = dVar.f419671d;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        int iB = ((RecyclerView.LayoutParams) layoutParams).b();
        if (iB == 0) {
            outRect.left = dVar.f419668a;
        }
        if (iB == r4.getItemCount() - 1) {
            outRect.right = dVar.f419670c;
        }
    }
}
