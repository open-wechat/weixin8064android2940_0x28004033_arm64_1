package lb2;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class e extends m2 {

    /* renamed from: d */
    public final /* synthetic */ View f297353d;

    public e(View view) {
        this.f297353d = view;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        outRect.left = 0;
        outRect.right = this.f297353d.getContext().getResources().getDimensionPixelOffset(R.dimen.cn);
        outRect.top = 0;
        outRect.bottom = 0;
    }
}
