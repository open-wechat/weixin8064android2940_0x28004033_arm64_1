package p83;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import k83.i1;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class e extends m2 {

    /* renamed from: d */
    public final Context f325794d;

    /* renamed from: e */
    public int f325795e;

    /* renamed from: f */
    public final int f325796f;

    public e(Context context) {
        o.g(context, "context");
        this.f325794d = context;
        this.f325796f = i1.f287430b / 2;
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
        int i16 = this.f325796f;
        if (iT0 == 0) {
            outRect.set((parent.getWidth() - this.f325795e) / 2, 0, i16, 0);
        } else if (iT0 == itemCount - 1) {
            outRect.set(i16, 0, (parent.getWidth() - this.f325795e) / 2, 0);
        } else {
            outRect.set(i16, 0, i16, 0);
        }
    }
}
