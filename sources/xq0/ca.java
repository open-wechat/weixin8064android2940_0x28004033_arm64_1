package xq0;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class ca extends androidx.recyclerview.widget.m2 {

    /* renamed from: d */
    public final int f426274d = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 2);

    /* renamed from: e */
    public final int f426275e = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelSize(R.dimen.afq);

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, androidx.recyclerview.widget.e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int iT0 = parent.t0(view);
        int i16 = this.f426274d;
        outRect.right = i16;
        outRect.left = i16;
        int iB = state.b() - 1;
        int i17 = this.f426275e;
        if (iT0 == iB) {
            outRect.right = (parent.getWidth() - i17) / 2;
        }
        if (iT0 == 0) {
            outRect.left = (parent.getWidth() - i17) / 2;
        }
    }
}
