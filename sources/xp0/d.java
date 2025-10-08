package xp0;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d extends m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f425779d;

    public d(int i16, int i17) {
        this.f425779d = i17;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        o.g(outRect, "outRect");
        o.g(view, "view");
        o.g(parent, "parent");
        o.g(state, "state");
        c2 adapter = parent.getAdapter();
        if (adapter == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(adapter.getItemCount() % 4);
        if (!(numValueOf.intValue() > 0)) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 4;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        if (((RecyclerView.LayoutParams) layoutParams).a() >= adapter.getItemCount() - iIntValue) {
            outRect.bottom = this.f425779d;
        }
    }
}
