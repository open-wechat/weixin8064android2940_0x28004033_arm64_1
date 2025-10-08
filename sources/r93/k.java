package r93;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class k extends WxRecyclerAdapter {
    public final /* synthetic */ e0 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(e0 e0Var, c75.s sVar, ArrayList arrayList) {
        super(sVar, arrayList, true);
        this.H = e0Var;
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, androidx.recyclerview.widget.c2
    /* renamed from: x0 */
    public void onViewAttachedToWindow(c75.s0 holder) {
        View viewFindViewById;
        c2 adapter;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewAttachedToWindow(holder);
        this.H.getClass();
        RecyclerView recyclerViewL = holder.l();
        if (((recyclerViewL == null || (adapter = recyclerViewL.getAdapter()) == null) ? 0 : adapter.getItemCount()) >= 2 && (viewFindViewById = holder.itemView.findViewById(R.id.hhd)) != null && viewFindViewById.getLayoutParams().width != MultiTaskUIC.K) {
            viewFindViewById.getLayoutParams().height = MultiTaskUIC.L;
            viewFindViewById.getLayoutParams().width = MultiTaskUIC.K;
            RoundedCornerFrameLayout roundedCornerFrameLayout = (RoundedCornerFrameLayout) holder.itemView.findViewById(R.id.jvd);
            if (roundedCornerFrameLayout != null) {
                roundedCornerFrameLayout.getLayoutParams().height = MultiTaskUIC.Q;
            }
            viewFindViewById.requestLayout();
        }
        holder.getLayoutPosition();
    }
}
