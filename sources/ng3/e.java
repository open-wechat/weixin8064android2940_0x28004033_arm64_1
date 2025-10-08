package ng3;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import androidx.recyclerview.widget.m2;
import com.tencent.mm.plugin.appbrand.ui.t5;
import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileFollowMoreView;

/* loaded from: classes3.dex */
public final class e extends m2 {

    /* renamed from: d */
    public final /* synthetic */ BizProfileFollowMoreView f311157d;

    public e(BizProfileFollowMoreView bizProfileFollowMoreView) {
        this.f311157d = bizProfileFollowMoreView;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect outRect, View view, RecyclerView parent, e3 state) {
        kotlin.jvm.internal.o.g(outRect, "outRect");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(state, "state");
        super.e(outRect, view, parent, state);
        Integer numValueOf = Integer.valueOf(parent.t0(view));
        if (!(numValueOf.intValue() == 0)) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            numValueOf.intValue();
            Context context = this.f311157d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            outRect.left = t5.a(context, 20);
        }
    }
}
