package ir0;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import ph5.n0;

/* loaded from: classes6.dex */
public final class a0 extends t2 {

    /* renamed from: d */
    public final /* synthetic */ d0 f272064d;

    public a0(d0 d0Var) {
        this.f272064d = d0Var;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$setupScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$setupScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$setupScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iW = ((LinearLayoutManager) layoutManager).w();
        RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        ji5.k kVar = new ji5.k(iW, ((LinearLayoutManager) layoutManager2).y());
        if (!kotlin.jvm.internal.o.b(kVar, this.f272064d.f272095n)) {
            m2.j("MicroMsg.TemplateTabPageView", "onScrolled tab: " + this.f272064d.f272089e.f261971a + ", currentVisibleTemplatePositionRange: " + kVar, null);
        }
        if (this.f272064d.f272096o) {
            if (kotlin.jvm.internal.o.b(this.f272064d.f272095n, new ji5.k(Integer.MIN_VALUE, Integer.MIN_VALUE))) {
                int i18 = kVar.f280343e;
                if (iW <= i18) {
                    while (true) {
                        this.f272064d.f272093i.y(iW);
                        if (iW == i18) {
                            break;
                        } else {
                            iW++;
                        }
                    }
                }
            } else {
                Iterator it = n0.E0(kVar, this.f272064d.f272095n).iterator();
                while (it.hasNext()) {
                    this.f272064d.f272093i.y(((Number) it.next()).intValue());
                }
                Iterator it5 = n0.E0(this.f272064d.f272095n, kVar).iterator();
                while (it5.hasNext()) {
                    this.f272064d.f272093i.x(((Number) it5.next()).intValue());
                }
            }
        }
        this.f272064d.f272095n = kVar;
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/template_panel/TemplateTabPageView$setupScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
