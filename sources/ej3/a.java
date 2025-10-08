package ej3;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a extends m2 {

    /* renamed from: d */
    public final int f221805d;

    public a(int i16) {
        this.f221805d = i16;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        o.g(outRect, "outRect");
        o.g(view, "view");
        o.g(parent, "parent");
        o.g(state, "state");
        super.e(outRect, view, parent, state);
        int iT0 = parent.t0(view);
        if (iT0 == 0) {
            outRect.left = is4.a.b(view.getContext(), 8);
        }
        if (iT0 == this.f221805d - 1) {
            outRect.right = is4.a.b(view.getContext(), 8);
        }
    }
}
