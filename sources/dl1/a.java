package dl1;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final int f214797d;

    /* renamed from: e, reason: collision with root package name */
    public final int f214798e;

    /* renamed from: f, reason: collision with root package name */
    public final int f214799f;

    /* renamed from: g, reason: collision with root package name */
    public final int f214800g;

    public a(int i16, int i17, int i18, int i19) {
        this.f214797d = i16;
        this.f214798e = i17;
        this.f214799f = i18;
        this.f214800g = i19;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        o.g(outRect, "outRect");
        o.g(view, "view");
        o.g(parent, "parent");
        o.g(state, "state");
        int iT0 = parent.t0(view);
        if (iT0 == -1) {
            return;
        }
        int i16 = this.f214797d;
        int i17 = iT0 % i16;
        int i18 = this.f214800g;
        if (i16 <= 1) {
            outRect.left = i18;
            outRect.right = i18;
            return;
        }
        int i19 = (this.f214798e - (this.f214799f * i16)) - (i18 * 2);
        int i26 = (i19 <= 0 || i16 <= 1) ? 0 : i19 / (i16 - 1);
        if (i17 == 0) {
            outRect.left = i18;
            outRect.right = i26 / 2;
        } else if (i17 == i16 - 1) {
            outRect.left = i26 / 2;
            outRect.right = i18;
        } else {
            int i27 = i26 / 2;
            outRect.left = i27;
            outRect.right = i27;
        }
    }
}
