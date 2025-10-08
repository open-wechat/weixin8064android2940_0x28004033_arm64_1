package qe2;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class o1 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final /* synthetic */ a2 f336226d;

    public o1(a2 a2Var) {
        this.f336226d = a2Var;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        outRect.left = 0;
        outRect.right = 0;
        outRect.top = 0;
        outRect.bottom = this.f336226d.f336079o.getContext().getResources().getDimensionPixelOffset(R.dimen.cn);
    }
}
