package ku1;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;

/* loaded from: classes10.dex */
public final class f extends m2 {

    /* renamed from: d */
    public final int f294068d;

    /* renamed from: e */
    public final int f294069e;

    /* renamed from: f */
    public final int f294070f;

    /* renamed from: g */
    public final mu1.w f294071g;

    /* renamed from: h */
    public int f294072h;

    /* renamed from: i */
    public int f294073i;

    public f(int i16, int i17, int i18, mu1.w sizeResolver) {
        kotlin.jvm.internal.o.g(sizeResolver, "sizeResolver");
        this.f294068d = i16;
        this.f294069e = i17;
        this.f294070f = i18;
        this.f294071g = sizeResolver;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        super.e(outRect, view, parent, state);
        mu1.w wVar = this.f294071g;
        this.f294072h = wVar.f307097b;
        this.f294073i = wVar.f307098c;
        c2 adapter = parent.getAdapter();
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        int iB = ((RecyclerView.LayoutParams) layoutParams).b();
        if (iB < 0 || itemCount <= 0) {
            return;
        }
        c2 adapter2 = parent.getAdapter();
        int itemViewType = adapter2 != null ? adapter2.getItemViewType(iB) : -1;
        int i16 = this.f294069e;
        if (itemViewType != 4) {
            if (itemViewType == 7) {
                int i17 = i16 + wVar.f307100e;
                outRect.set(i17, 0, i17, 0);
                return;
            } else {
                if (itemViewType != 8) {
                    return;
                }
                outRect.set(0, 0, 0, 0);
                return;
            }
        }
        int i18 = iB - this.f294070f;
        int i19 = this.f294072h;
        int i26 = i18 % i19;
        int i27 = i18 / i19;
        outRect.bottom = this.f294068d;
        float f16 = (((i16 * 2) + ((i19 - 1) * r1)) * 1.0f) / i19;
        float f17 = i16 + (i26 * (this.f294073i - f16));
        outRect.left = fi5.d.b(f17);
        outRect.right = fi5.d.b(f16 - f17);
    }
}
