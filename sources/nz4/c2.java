package nz4;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class c2 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final /* synthetic */ g2 f315646d;

    public c2(g2 g2Var) {
        this.f315646d = g2Var;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        outRect.right = (int) this.f315646d.getContext().getResources().getDimension(R.dimen.dv);
    }
}
