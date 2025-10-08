package dk4;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class f extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final int f212177d;

    /* renamed from: e, reason: collision with root package name */
    public final int f212178e;

    /* renamed from: f, reason: collision with root package name */
    public final int f212179f;

    public f(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f212177d = context.getResources().getDimensionPixelSize(R.dimen.f36518cz);
        this.f212178e = context.getResources().getDimensionPixelSize(R.dimen.f36518cz);
        this.f212179f = context.getResources().getDimensionPixelSize(R.dimen.f36543dn);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        outRect.top = this.f212177d;
        int iT0 = parent.t0(view);
        c2 adapter = parent.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        if (iT0 / 4 == (itemCount - 1) / 4) {
            if (itemCount <= 4) {
                outRect.bottom = this.f212179f;
            } else {
                outRect.bottom = this.f212178e;
            }
        }
    }
}
