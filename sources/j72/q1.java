package j72;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class q1 extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f278326d;

    public q1(c2 c2Var) {
        this.f278326d = c2Var;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        outRect.left = 0;
        outRect.right = 0;
        outRect.top = 0;
        outRect.bottom = (int) this.f278326d.f278131a.getContext().getResources().getDimension(R.dimen.f36490c9);
    }
}
