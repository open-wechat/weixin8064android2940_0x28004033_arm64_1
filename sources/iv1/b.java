package iv1;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b extends m2 {

    /* renamed from: d */
    public final int f272637d;

    /* renamed from: e */
    public final int f272638e;

    public b(Context context) {
        o.g(context, "context");
        this.f272637d = context.getResources().getDimensionPixelSize(R.dimen.ve);
        this.f272638e = context.getResources().getDimensionPixelSize(R.dimen.dv);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        o.g(outRect, "outRect");
        o.g(view, "view");
        o.g(parent, "parent");
        o.g(state, "state");
        int iT0 = parent.t0(view);
        c2 adapter = parent.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        c2 adapter2 = parent.getAdapter();
        Integer numValueOf = adapter2 != null ? Integer.valueOf(adapter2.getItemViewType(iT0)) : null;
        int i16 = this.f272637d;
        int i17 = this.f272638e;
        if (iT0 == 0) {
            outRect.set((parent.getWidth() - i16) / 2, 0, i17, 0);
        } else if (iT0 == itemCount - 1) {
            outRect.set(i17, 0, (numValueOf != null && numValueOf.intValue() == 2) ? ((parent.getWidth() / 2) - ((i16 / 2) * 3)) - (i17 * 2) : (parent.getWidth() - i16) / 2, 0);
        } else {
            outRect.set(i17, 0, i17, 0);
        }
    }
}
