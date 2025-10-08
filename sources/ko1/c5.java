package ko1;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes7.dex */
public final class c5 extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f291893d;

    /* renamed from: e, reason: collision with root package name */
    public final int f291894e;

    /* renamed from: f, reason: collision with root package name */
    public final int f291895f;

    /* renamed from: g, reason: collision with root package name */
    public final int f291896g;

    /* renamed from: h, reason: collision with root package name */
    public final int f291897h;

    public c5(Context context, List items) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(items, "items");
        this.f291893d = items;
        this.f291894e = context.getResources().getDimensionPixelSize(R.dimen.ais);
        this.f291895f = context.getResources().getDimensionPixelSize(R.dimen.aih);
        this.f291896g = context.getResources().getDimensionPixelSize(R.dimen.f36373yd);
        this.f291897h = context.getResources().getDimensionPixelSize(R.dimen.aii);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        super.e(outRect, view, parent, state);
        int iT0 = parent.t0(view);
        b5 b5Var = (b5) this.f291893d.get(iT0);
        boolean z16 = b5Var.f291851b;
        int i16 = this.f291895f;
        if (z16) {
            if (iT0 == 0) {
                outRect.top = i16;
                return;
            }
            return;
        }
        int i17 = b5Var.f291853d;
        int i18 = i17 & 1;
        int i19 = this.f291894e;
        int i26 = this.f291897h;
        if (i18 == 0) {
            outRect.left = i26;
            outRect.right = i19;
        } else {
            outRect.left = i19;
            outRect.right = i26;
        }
        if (i17 < 2) {
            i16 = this.f291896g;
        }
        outRect.top = i16;
        if (i17 / 2 == (((i17 == iT0 ? r7.size() : ((b5) r7.get((iT0 - i17) - 1)).f291853d) + 1) / 2) - 1) {
            outRect.bottom = i26;
        }
    }
}
