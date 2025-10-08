package ir0;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class o extends m2 {

    /* renamed from: d */
    public final int f272137d;

    /* renamed from: e */
    public final int f272138e;

    /* renamed from: f */
    public final int f272139f;

    /* renamed from: g */
    public final int f272140g;

    public o(Context context, int i16, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f272137d = i16;
        this.f272138e = i17;
        this.f272139f = context.getResources().getDimensionPixelSize(R.dimen.ait);
        this.f272140g = context.getResources().getDimensionPixelSize(R.dimen.aoi);
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        int width = parent.getWidth();
        int iT0 = parent.t0(view);
        int i16 = this.f272137d;
        int i17 = iT0 % i16;
        int i18 = this.f272139f;
        int i19 = this.f272138e;
        outRect.left = (i18 + (i17 * (i19 + (((width - (i18 * 2)) - (i16 * i19)) / (i16 - 1))))) - ((((width - (i16 * i19)) / i16) + i19) * i17);
        if (iT0 < i16) {
            outRect.top = this.f272140g;
        }
    }
}
