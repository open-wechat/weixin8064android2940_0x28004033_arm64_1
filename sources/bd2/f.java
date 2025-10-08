package bd2;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class f extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f14469d;

    public f(q qVar) {
        this.f14469d = qVar;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        h3 h3VarL0 = this.f14469d.c().l0(view);
        int dimension = ((int) view.getContext().getResources().getDimension(R.dimen.f36490c9)) - is4.a.b(view.getContext(), 2);
        if (h3VarL0 != null && h3VarL0.getAdapterPosition() == 0) {
            outRect.left = dimension;
            outRect.right = dimension;
            outRect.bottom = 0;
            outRect.top = 0;
            return;
        }
        outRect.left = dimension;
        outRect.right = dimension;
        outRect.bottom = 0;
        outRect.top = dimension;
    }
}
