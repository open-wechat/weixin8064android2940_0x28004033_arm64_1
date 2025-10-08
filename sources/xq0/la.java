package xq0;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public final class la extends androidx.recyclerview.widget.t2 {

    /* renamed from: d, reason: collision with root package name */
    public int f426527d;

    /* renamed from: e, reason: collision with root package name */
    public final Map f426528e = new LinkedHashMap();

    /* renamed from: f, reason: collision with root package name */
    public boolean f426529f = true;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ma f426530g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ea f426531h;

    public la(ma maVar, ea eaVar) {
        this.f426530g = maVar;
        this.f426531h = eaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        ph5.p0 p0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/TemplateUIPlugin$setupScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveFinderRecordTemplateUIPlugin", "onScrollStateChanged lastState = " + this.f426527d + ", newState = " + i16, null);
        this.f426527d = i16;
        ma maVar = this.f426530g;
        if (!maVar.f426568r) {
            this.f426529f = false;
            ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/TemplateUIPlugin$setupScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
            return;
        }
        if (i16 == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager == null) {
                ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/TemplateUIPlugin$setupScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
                return;
            }
            View viewF = this.f426531h.f(linearLayoutManager);
            if (viewF == null) {
                ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/TemplateUIPlugin$setupScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
                return;
            }
            androidx.recyclerview.widget.h3 h3VarP0 = maVar.f426557d.p0(linearLayoutManager.getPosition(viewF), false);
            fa faVar = h3VarP0 instanceof fa ? (fa) h3VarP0 : null;
            if (faVar == null) {
                ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/TemplateUIPlugin$setupScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
                return;
            }
            ArrayList arrayList2 = maVar.f426562i;
            Iterator it = arrayList2.iterator();
            int i17 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i17 = -1;
                    break;
                } else if (kotlin.jvm.internal.o.b(((hi3.o) it.next()).f261957b, faVar.f426361d)) {
                    break;
                } else {
                    i17++;
                }
            }
            int i18 = i17;
            int size = arrayList2.size();
            int i19 = size - i18;
            z zVar = maVar.f426559f;
            if (i19 < 3) {
                Map map = this.f426528e;
                Object obj = ((LinkedHashMap) map).get(Integer.valueOf(size));
                Boolean bool = Boolean.TRUE;
                if (!kotlin.jvm.internal.o.b(obj, bool)) {
                    map.put(Integer.valueOf(size), bool);
                    jr0.z7 z7Var = ((ShootComposingPluginLayout) zVar).f65472v;
                    kotlinx.coroutines.l.d(z7Var.I, null, null, new jr0.d3(z7Var, null), 3, null);
                }
            }
            Integer num = maVar.f426560g;
            if (num != null && i18 == num.intValue()) {
                this.f426529f = false;
                ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/TemplateUIPlugin$setupScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
                return;
            }
            boolean z16 = this.f426529f;
            oh5.g gVar = maVar.f426567q;
            if (!z16 && kotlin.jvm.internal.o.b(faVar.f426361d, "kEmptyTemplateId")) {
                int iIntValue = ((Number) gVar.getValue()).intValue();
                if (iIntValue <= size) {
                    size = iIntValue;
                }
                List<hi3.o> listSubList = arrayList2.subList(0, size);
                kotlin.jvm.internal.o.f(listSubList, "subList(...)");
                ArrayList arrayList3 = new ArrayList(ph5.d0.q(listSubList, 10));
                for (hi3.o oVar : listSubList) {
                    arrayList3.add(new oh5.l(oVar.f261957b, Long.valueOf(oVar.f261960e)));
                }
                ma.a(maVar);
                ShootComposingPluginLayout shootComposingPluginLayout = (ShootComposingPluginLayout) zVar;
                shootComposingPluginLayout.getClass();
                if (!shootComposingPluginLayout.B1) {
                    kotlinx.coroutines.l.d(shootComposingPluginLayout.getScope(), null, null, new o9(false, shootComposingPluginLayout, arrayList3, null), 3, null);
                }
                this.f426529f = false;
                ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/TemplateUIPlugin$setupScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
                return;
            }
            this.f426529f = false;
            hi3.o oVar2 = (hi3.o) ph5.n0.Y(arrayList2, i18);
            if (oVar2 == null) {
                ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/TemplateUIPlugin$setupScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
                return;
            }
            maVar.c(i18);
            int i26 = i18 + 1;
            int iIntValue2 = ((Number) gVar.getValue()).intValue() + i26;
            if (iIntValue2 <= size) {
                size = iIntValue2;
            }
            if (i26 < size) {
                List<hi3.o> listSubList2 = arrayList2.subList(i26, size);
                kotlin.jvm.internal.o.f(listSubList2, "subList(...)");
                ArrayList arrayList4 = new ArrayList(ph5.d0.q(listSubList2, 10));
                for (hi3.o oVar3 : listSubList2) {
                    arrayList4.add(new oh5.l(oVar3.f261957b, Long.valueOf(oVar3.f261960e)));
                }
                p0Var = arrayList4;
            } else {
                p0Var = ph5.p0.f327427d;
            }
            ((ShootComposingPluginLayout) zVar).Q0(oVar2, i18, 0L, p0Var);
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/TemplateUIPlugin$setupScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/TemplateUIPlugin$setupScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iW = ((LinearLayoutManager) layoutManager).w();
        RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        ji5.k kVar = new ji5.k(iW, ((LinearLayoutManager) layoutManager2).y());
        if (kotlin.jvm.internal.o.b(this.f426530g.f426563m, new ji5.k(Integer.MIN_VALUE, Integer.MIN_VALUE))) {
            int i18 = kVar.f280343e;
            if (iW <= i18) {
                while (true) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveFinderRecordTemplateUIPlugin", "onTemplateVisibleAt: " + iW, null);
                    this.f426530g.f426561h.I(iW);
                    if (iW == i18) {
                        break;
                    } else {
                        iW++;
                    }
                }
            }
        } else {
            Iterator it = ph5.n0.E0(kVar, this.f426530g.f426563m).iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveFinderRecordTemplateUIPlugin", "onTemplateVisibleAt: " + iIntValue, null);
                this.f426530g.f426561h.I(iIntValue);
            }
            Iterator it5 = ph5.n0.E0(this.f426530g.f426563m, kVar).iterator();
            while (it5.hasNext()) {
                int iIntValue2 = ((Number) it5.next()).intValue();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveFinderRecordTemplateUIPlugin", "onTemplateInvisibleAt: " + iIntValue2, null);
                String strY = this.f426530g.f426561h.y(iIntValue2);
                if (strY != null) {
                    js0.m7 m7Var = (js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class));
                    m7Var.getClass();
                    kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.b6(m7Var, strY, null), 3, null);
                }
            }
        }
        this.f426530g.f426563m = kVar;
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/TemplateUIPlugin$setupScrollListener$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
