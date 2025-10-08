package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes14.dex */
public abstract class t1 {

    /* renamed from: a, reason: collision with root package name */
    public final RecyclerView.LayoutManager f7911a;

    /* renamed from: b, reason: collision with root package name */
    public int f7912b = Integer.MIN_VALUE;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f7913c = new Rect();

    public t1(RecyclerView.LayoutManager layoutManager, r1 r1Var) {
        this.f7911a = layoutManager;
    }

    public static t1 a(RecyclerView.LayoutManager layoutManager, int i16) {
        if (i16 == 0) {
            return new r1(layoutManager);
        }
        if (i16 == 1) {
            return new s1(layoutManager);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public int m() {
        if (Integer.MIN_VALUE == this.f7912b) {
            return 0;
        }
        return l() - this.f7912b;
    }

    public abstract int n(View view);

    public abstract int o(View view);

    public abstract void p(int i16);
}
