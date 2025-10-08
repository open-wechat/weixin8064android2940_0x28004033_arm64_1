package m22;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class b extends m2 {
    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        o.g(outRect, "outRect");
        o.g(view, "view");
        o.g(parent, "parent");
        o.g(state, "state");
        int dimension = (int) view.getContext().getResources().getDimension(R.dimen.bl);
        outRect.left = 0;
        outRect.right = dimension;
        outRect.bottom = dimension;
        outRect.top = dimension;
    }
}
