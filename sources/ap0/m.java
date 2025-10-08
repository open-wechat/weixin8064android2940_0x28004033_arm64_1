package ap0;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k2;
import androidx.recyclerview.widget.l3;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import np0.z2;
import ph5.c0;
import ph5.n0;

/* loaded from: classes6.dex */
public final class m extends bp0.f {
    public RecyclerView I;

    /* renamed from: J, reason: collision with root package name */
    public View f8458J;
    public final oh5.g K;
    public i L;
    public boolean M;
    public boolean N;
    public String P;
    public j Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.K = oh5.h.a(new l(this));
        this.M = true;
        this.P = "";
        this.Q = j.f8453d;
    }

    public static final void K(m mVar, int i16, op0.c cVar) {
        Object next;
        Iterator it = mVar.getTimbreAdapter().f347609d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((op0.c) next).f321278d) {
                    break;
                }
            }
        }
        op0.c cVar2 = (op0.c) next;
        if (cVar.f321278d) {
            if (cVar.f321277c != lo0.i.f298888g) {
                return;
            }
        }
        i iVar = mVar.L;
        if (iVar != null) {
            ((y) iVar).a(cVar2, cVar, mVar.Q);
        }
    }

    private final z2 getTimbreAdapter() {
        return (z2) ((oh5.n) this.K).getValue();
    }

    @Override // bp0.f
    public boolean D() {
        return this.N;
    }

    public final void L(op0.e selectedPack) {
        z2 timbreAdapter = getTimbreAdapter();
        timbreAdapter.getClass();
        kotlin.jvm.internal.o.g(selectedPack, "selectedPack");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = timbreAdapter.f347609d;
        int i16 = 0;
        for (Object obj : arrayList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            op0.c cVar = (op0.c) obj;
            if (cVar.f321278d) {
                linkedHashMap.put(Integer.valueOf(i16), op0.c.a(cVar, null, null, null, false, 7, null));
            }
            i16 = i17;
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            op0.c cVar2 = (op0.c) linkedHashMap.get(Integer.valueOf(iIntValue));
            if (cVar2 != null) {
                arrayList.set(iIntValue, cVar2);
                timbreAdapter.notifyItemChanged(iIntValue);
            }
        }
        int i18 = selectedPack.f321283b;
        op0.c cVar3 = (op0.c) n0.Y(arrayList, i18);
        if (cVar3 != null) {
            timbreAdapter.v(i18, op0.c.a(cVar3, null, null, null, true, 7, null));
        }
        if (cVar3 != null) {
            RecyclerView recyclerView = this.I;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("timbreRv");
                throw null;
            }
            or0.f.b(recyclerView, selectedPack.f321283b, false, 2, null);
        }
    }

    public final void M(op0.d state) {
        i iVar;
        kotlin.jvm.internal.o.g(state, "state");
        state.toString();
        op0.l lVar = state.f321281c;
        boolean z16 = lVar instanceof op0.h;
        Object obj = null;
        List list = state.f321279a;
        op0.e eVar = state.f321280b;
        if (z16) {
            getTimbreAdapter().w(list);
            L(eVar);
            RecyclerView recyclerView = this.I;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("timbreRv");
                throw null;
            }
            recyclerView.setVisibility(0);
            View view = this.f8458J;
            if (view == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/timbre/TimbrePanel", "showContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/timbre/TimbrePanel", "showContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (lVar instanceof op0.k) {
            L(eVar);
            return;
        }
        if (lVar instanceof op0.i) {
            op0.i iVar2 = (op0.i) lVar;
            getTimbreAdapter().x(iVar2.f321286a, iVar2.f321287b);
            return;
        }
        if (lVar instanceof op0.j) {
            L(eVar);
            op0.j jVar = (op0.j) lVar;
            getTimbreAdapter().x(jVar.f321288a, jVar.f321289b);
            op0.c cVar = (op0.c) n0.Y(list, eVar.f321283b);
            if (cVar == null || !isShown() || (iVar = this.L) == null) {
                return;
            }
            y yVar = (y) iVar;
            Segment segment = cVar.f321276b;
            if (segment == null) {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                segment = null;
            }
            if (segment == null) {
                return;
            }
            Object obj2 = yVar.f8481a.C.get(segment.C());
            if (obj2 == null) {
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            } else {
                obj = obj2;
            }
            g gVar = (g) obj;
            if (gVar == null) {
                return;
            }
            n nVar = (n) gVar.f8441a;
            nVar.getClass();
            if (nVar.f8460b.D.f8462b) {
                return;
            }
            nVar.f8459a.d(cVar);
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public void c(Context context, FrameLayout bodyContainerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bodyContainerLayout, "bodyContainerLayout");
        ad.b(context).inflate(R.layout.djq, bodyContainerLayout);
    }

    public final h getTimbrePanelArgs$plugin_mj_template_release() {
        return (h) BaseComposingPanel.k(this, "KEY_TIMBRE_ARGS", null, 2, null);
    }

    @Override // bp0.f
    public String getToolbarTitle() {
        return this.P;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void p() {
        h timbrePanelArgs$plugin_mj_template_release = getTimbrePanelArgs$plugin_mj_template_release();
        if (timbrePanelArgs$plugin_mj_template_release == null) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            timbrePanelArgs$plugin_mj_template_release = null;
        }
        if (timbrePanelArgs$plugin_mj_template_release == null) {
            return;
        }
        this.M = timbrePanelArgs$plugin_mj_template_release.f8451f;
        this.N = timbrePanelArgs$plugin_mj_template_release.f8452g;
        this.P = timbrePanelArgs$plugin_mj_template_release.f8448c;
        this.Q = timbrePanelArgs$plugin_mj_template_release.f8449d;
        timbrePanelArgs$plugin_mj_template_release.toString();
        G();
        RecyclerView recyclerView = this.I;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("timbreRv");
            throw null;
        }
        recyclerView.setVisibility(8);
        View view = this.f8458J;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/timbre/TimbrePanel", "hideContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/base/timbre/TimbrePanel", "hideContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void setTimbreCallback(i callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.L = callback;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void u(com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q panel) {
        kotlin.jvm.internal.o.g(panel, "panel");
        View viewFindViewById = findViewById(R.id.e4u);
        k2 itemAnimator = ((RecyclerView) viewFindViewById).getItemAnimator();
        l3 l3Var = itemAnimator instanceof l3 ? (l3) itemAnimator : null;
        if (l3Var != null) {
            l3Var.f7827g = false;
        }
        kotlin.jvm.internal.o.f(viewFindViewById, "apply(...)");
        this.I = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.hmo);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f8458J = viewFindViewById2;
        RecyclerView recyclerView = this.I;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("timbreRv");
            throw null;
        }
        recyclerView.setAdapter(getTimbreAdapter());
        RecyclerView recyclerView2 = this.I;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("timbreRv");
            throw null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        RecyclerView recyclerView3 = this.I;
        if (recyclerView3 != null) {
            recyclerView3.N(new fp0.a(is4.a.h(getContext(), R.dimen.f36506cn), is4.a.h(getContext(), R.dimen.f36489c8)));
        } else {
            kotlin.jvm.internal.o.o("timbreRv");
            throw null;
        }
    }
}
