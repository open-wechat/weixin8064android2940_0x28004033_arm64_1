package xp0;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews.ReplaceStyleView;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class g extends m2 {

    /* renamed from: d */
    public final /* synthetic */ ReplaceStyleView f425782d;

    /* renamed from: e */
    public final /* synthetic */ int f425783e;

    public g(int i16, ReplaceStyleView replaceStyleView, int i17) {
        this.f425782d = replaceStyleView;
        this.f425783e = i17;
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
            di5.a getPanelDiffHeight = this.f425782d.getGetPanelDiffHeight();
            outRect.bottom = ((int) (getPanelDiffHeight != null ? ((Number) getPanelDiffHeight.invoke()).floatValue() : 0.0f)) + this.f425783e;
        }
    }
}
