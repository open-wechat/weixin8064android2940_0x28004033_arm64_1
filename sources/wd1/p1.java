package wd1;

import android.view.View;
import androidx.recyclerview.widget.h3;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class p1 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f390724d;

    /* renamed from: e, reason: collision with root package name */
    public final List f390725e;

    /* renamed from: f, reason: collision with root package name */
    public final r1 f390726f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(View view, List items, r1 itemAdapter) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(items, "items");
        kotlin.jvm.internal.o.g(itemAdapter, "itemAdapter");
        this.f390724d = view;
        this.f390725e = items;
        this.f390726f = itemAdapter;
    }

    public abstract void h(h1 h1Var);

    public final void i(boolean z16, h1 h1Var) {
        i1 i1Var;
        int size = this.f390725e.size();
        r1 r1Var = this.f390726f;
        if (size == 1) {
            j(true);
            if (!z16 || (i1Var = r1Var.f390734e) == null) {
                return;
            }
            i1Var.a(h1Var);
            return;
        }
        if (!z16) {
            j(false);
            return;
        }
        i1 i1Var2 = r1Var.f390734e;
        if (i1Var2 != null) {
            i1Var2.a(h1Var);
        }
        j(true);
    }

    public abstract void j(boolean z16);
}
