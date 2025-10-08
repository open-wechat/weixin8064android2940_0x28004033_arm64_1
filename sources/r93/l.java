package r93;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.ui.minusscreen.MinusScreenGridLayoutManager;
import com.tencent.mm.plugin.multitask.ui.minusscreen.view.MinusScreenRoundFrameLayout;
import com.tencent.mm.plugin.multitask.ui.panel.MultiTaskCoordinatorLayout;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes9.dex */
public final class l extends androidx.recyclerview.widget.z {

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ e0 f343595t;

    public l(e0 e0Var) {
        this.f343595t = e0Var;
    }

    @Override // androidx.recyclerview.widget.l3
    public void A(h3 h3Var) {
        MultiTaskCoordinatorLayout multiTaskCoordinatorLayout;
        if ((h3Var != null ? h3Var.getAdapterPosition() : 0) > 1 || (multiTaskCoordinatorLayout = this.f343595t.f343569m) == null) {
            return;
        }
        int i16 = MultiTaskCoordinatorLayout.I;
        multiTaskCoordinatorLayout.setMode(-1);
    }

    @Override // androidx.recyclerview.widget.k2
    public void q(h3 viewHolder) {
        c2 adapter;
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        v vVar = this.f343595t.f343581y;
        vVar.getClass();
        e0 e0Var = vVar.f343636a;
        e0Var.getClass();
        WxRecyclerView wxRecyclerView = e0Var.f343568i;
        int i16 = 0;
        if (((wxRecyclerView == null || (adapter = wxRecyclerView.getAdapter()) == null) ? 0 : adapter.getItemCount()) <= 3) {
            View viewFindViewById = viewHolder.itemView.findViewById(R.id.jvf);
            View viewFindViewById2 = viewHolder.itemView.findViewById(R.id.jva);
            if (viewFindViewById == null || viewFindViewById2 == null) {
                return;
            }
            viewFindViewById.setTranslationY(0.0f);
            if ((viewFindViewById2 instanceof MinusScreenRoundFrameLayout ? (MinusScreenRoundFrameLayout) viewFindViewById2 : null) != null) {
                MinusScreenRoundFrameLayout minusScreenRoundFrameLayout = (MinusScreenRoundFrameLayout) viewFindViewById2;
                minusScreenRoundFrameLayout.topOffset = 0;
                minusScreenRoundFrameLayout.invalidate();
                return;
            }
            return;
        }
        WxRecyclerView wxRecyclerView2 = e0Var.f343568i;
        RecyclerView.LayoutManager layoutManager = wxRecyclerView2 != null ? wxRecyclerView2.getLayoutManager() : null;
        MinusScreenGridLayoutManager minusScreenGridLayoutManager = layoutManager instanceof MinusScreenGridLayoutManager ? (MinusScreenGridLayoutManager) layoutManager : null;
        if (minusScreenGridLayoutManager != null) {
            int iW = minusScreenGridLayoutManager.w();
            View viewFindViewById3 = viewHolder.itemView.findViewById(R.id.jvf);
            View viewFindViewById4 = viewHolder.itemView.findViewById(R.id.jvd);
            if (viewFindViewById3 == null || viewFindViewById4 == null) {
                return;
            }
            Rect rect = e0Var.f343567h;
            viewFindViewById4.getLocalVisibleRect(rect);
            int iHeight = MultiTaskUIC.Q - rect.height();
            if (iHeight <= MultiTaskUIC.Q * 0.8f && viewHolder.getAdapterPosition() <= iW + 1) {
                i16 = iHeight;
            }
            viewFindViewById3.setTranslationY(i16);
            View viewFindViewById5 = viewHolder.itemView.findViewById(R.id.jva);
            if ((viewFindViewById5 instanceof MinusScreenRoundFrameLayout ? (MinusScreenRoundFrameLayout) viewFindViewById5 : null) != null) {
                MinusScreenRoundFrameLayout minusScreenRoundFrameLayout2 = (MinusScreenRoundFrameLayout) viewFindViewById5;
                minusScreenRoundFrameLayout2.topOffset = i16;
                minusScreenRoundFrameLayout2.invalidate();
            }
        }
    }

    @Override // androidx.recyclerview.widget.l3
    public void z(h3 h3Var) {
        e0 e0Var = this.f343595t;
        if (e0Var.f343566g.size() == 1) {
            e0Var.R3(((m93.a) e0Var.f343566g.get(0)).f303648d, false, false);
        } else {
            e0Var.R3(null, true, false);
        }
    }
}
