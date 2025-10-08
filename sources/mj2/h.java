package mj2;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class h extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final int f305611d;

    /* renamed from: e, reason: collision with root package name */
    public int f305612e;

    /* renamed from: f, reason: collision with root package name */
    public int f305613f;

    public h(int i16, int i17, int i18, int i19, i iVar) {
        i17 = (i19 & 2) != 0 ? 0 : i17;
        i18 = (i19 & 4) != 0 ? 3 : i18;
        this.f305611d = i16;
        this.f305612e = i17;
        this.f305613f = i18;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        o.g(outRect, "outRect");
        o.g(view, "view");
        o.g(parent, "parent");
        o.g(state, "state");
        if (this.f305612e == 0) {
            return;
        }
        int iU0 = parent.u0(view);
        int i16 = this.f305612e;
        int i17 = this.f305613f;
        boolean z16 = false;
        int i18 = ((i16 / i17) * i17) - (i16 % i17 > 0 ? 0 : i17);
        int i19 = (i18 + i17) - 1;
        int i26 = this.f305611d;
        if (iU0 < i17) {
            outRect.bottom = i26;
            return;
        }
        if (i18 <= iU0 && iU0 <= i19) {
            z16 = true;
        }
        if (z16) {
            outRect.top = i26;
        } else {
            outRect.top = i26;
            outRect.bottom = i26;
        }
    }
}
