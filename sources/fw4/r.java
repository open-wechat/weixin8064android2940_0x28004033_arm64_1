package fw4;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;

/* loaded from: classes3.dex */
public final class r extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f233961d;

    public r(int i16) {
        this.f233961d = i16;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        super.e(outRect, view, parent, state);
        int i16 = this.f233961d;
        outRect.bottom = i16;
        outRect.left = i16 / 2;
        outRect.right = i16 / 2;
    }
}
