package vi2;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class w4 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z4 f382434d;

    public w4(z4 z4Var) {
        this.f382434d = z4Var;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int dimension = (int) view.getContext().getResources().getDimension(R.dimen.f36462bl);
        outRect.left = dimension;
        if (parent.t0(view) == (parent.getAdapter() != null ? r4.getItemCount() : this.f382434d.f382461f) - 1) {
            outRect.right = dimension * 6;
        } else {
            outRect.right = dimension;
        }
    }
}
