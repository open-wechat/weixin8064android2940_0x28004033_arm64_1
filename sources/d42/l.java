package d42;

import ah0.v;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.mi;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.ui.MMActivity;
import e65.u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class l extends mi {

    /* renamed from: r, reason: collision with root package name */
    public final g f208099r;

    /* renamed from: s, reason: collision with root package name */
    public View f208100s;

    /* renamed from: t, reason: collision with root package name */
    public View f208101t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(MMActivity context, g presenter, int i16, int i17) {
        super(context, presenter, i16, i17);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f208099r = presenter;
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public View g() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public void n(ArrayList data) {
        kotlin.jvm.internal.o.g(data, "data");
        super.n(data);
        View viewFindViewById = this.f103030d.findViewById(R.id.f40037aa4);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/drama/promotion/FinderNativeDramaPromotionContract$ViewCallback", "initView", "(Ljava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/drama/promotion/FinderNativeDramaPromotionContract$ViewCallback", "initView", "(Ljava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.feed.mi, com.tencent.mm.plugin.finder.feed.r0
    public void s() {
        Pattern pattern = v.f3296a;
        v.I(u.d(), new i(this));
    }

    public final s0 w() {
        RecyclerView recyclerView = l().getRecyclerView();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
        if (finderLinearLayoutManager == null) {
            return null;
        }
        h3 h3VarO0 = recyclerView.o0(finderLinearLayoutManager.w());
        s0 s0Var = h3VarO0 instanceof s0 ? (s0) h3VarO0 : null;
        boolean z16 = false;
        if (s0Var != null && s0Var.getItemViewType() == 4) {
            z16 = true;
        }
        if (z16) {
            return s0Var;
        }
        return null;
    }

    public final void x() {
        View view = this.f208100s;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/drama/promotion/FinderNativeDramaPromotionContract$ViewCallback", "hideLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/drama/promotion/FinderNativeDramaPromotionContract$ViewCallback", "hideLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void y() {
        View view = this.f208100s;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/drama/promotion/FinderNativeDramaPromotionContract$ViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/drama/promotion/FinderNativeDramaPromotionContract$ViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f208101t;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("retryView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/drama/promotion/FinderNativeDramaPromotionContract$ViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/drama/promotion/FinderNativeDramaPromotionContract$ViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
