package cc4;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;

/* loaded from: classes2.dex */
public final class x extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f22910d;

    public x(int i16) {
        this.f22910d = i16;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int i16 = this.f22910d;
        outRect.left = i16 / 2;
        outRect.bottom = 0;
        outRect.top = 0;
        outRect.right = i16 / 2;
    }
}
