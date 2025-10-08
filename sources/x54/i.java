package x54;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.t1;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class i extends hq.i {

    /* renamed from: q, reason: collision with root package name */
    public final boolean f420891q;

    public i(boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this.f420891q = (i16 & 1) != 0 ? true : z16;
    }

    @Override // hq.i
    public View o(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager == null) {
            return null;
        }
        if (layoutManager.getF116385r()) {
            return j(layoutManager, m(layoutManager));
        }
        if (layoutManager.canScrollHorizontally()) {
            return j(layoutManager, l(layoutManager));
        }
        return null;
    }

    @Override // hq.i
    public boolean p(View view, RecyclerView.LayoutManager layoutManager, t1 helper) {
        RecyclerView recyclerView;
        o.g(layoutManager, "layoutManager");
        o.g(helper, "helper");
        if (!this.f420891q) {
            return false;
        }
        h3 h3VarV0 = null;
        if (view != null && (recyclerView = this.f264323h) != null) {
            h3VarV0 = recyclerView.v0(view);
        }
        if (h3VarV0 != null && h3VarV0.getAdapterPosition() == layoutManager.getItemCount() - 1) {
            if ((helper.k() + helper.l()) - helper.e(view) > helper.c(view) / 2) {
                return true;
            }
        }
        super.p(view, layoutManager, helper);
        return false;
    }
}
