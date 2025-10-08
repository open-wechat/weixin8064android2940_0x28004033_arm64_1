package kp0;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k2;
import androidx.recyclerview.widget.l3;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: classes6.dex */
public final class f0 extends com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.l {

    /* renamed from: J, reason: collision with root package name */
    public di5.a f293395J;
    public di5.p K;
    public di5.l L;
    public di5.a M;
    public final oh5.g N;
    public final oh5.g P;
    public final oh5.g Q;
    public final oh5.g R;
    public r S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(Context context, pq0.r focusedSegmentVM) {
        super(context, focusedSegmentVM);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(focusedSegmentVM, "focusedSegmentVM");
        this.N = oh5.h.a(new e0(this));
        this.P = oh5.h.a(new d0(this));
        this.Q = oh5.h.a(new b0(this));
        this.R = oh5.h.a(new z(this));
        r rVar = r.f293441d;
        this.S = r.f293441d;
    }

    public static final void K(f0 f0Var, int i16, r rVar) {
        di5.p pVar;
        f0Var.getClass();
        if (rVar.f293444c) {
            lo0.i iVar = lo0.i.f298888g;
            lo0.i iVar2 = rVar.f293443b;
            if (iVar2 != iVar && iVar2 != lo0.i.f298887f) {
                return;
            }
        }
        pq0.j0 transitionSegmentVM = f0Var.getTransitionSegmentVM();
        if (transitionSegmentVM == null || (pVar = f0Var.K) == null) {
            return;
        }
        pVar.invoke(rVar, transitionSegmentVM);
    }

    private final View getApplyToAllButton() {
        Object value = ((oh5.n) this.R).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    private final View getLoadingView() {
        Object value = ((oh5.n) this.Q).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    private final q getTransitionAdapter() {
        return (q) ((oh5.n) this.P).getValue();
    }

    private final RecyclerView getTransitionRv() {
        Object value = ((oh5.n) this.N).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (RecyclerView) value;
    }

    private final pq0.j0 getTransitionSegmentVM() {
        pq0.r focusedSegmentVM = getFocusedSegmentVM();
        if (focusedSegmentVM instanceof pq0.j0) {
            return (pq0.j0) focusedSegmentVM;
        }
        return null;
    }

    @Override // bp0.f
    public boolean D() {
        return true;
    }

    public final void L(g0 selectedPack) {
        q transitionAdapter = getTransitionAdapter();
        transitionAdapter.getClass();
        kotlin.jvm.internal.o.g(selectedPack, "selectedPack");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = transitionAdapter.f347609d;
        int i16 = 0;
        for (Object obj : arrayList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            r rVar = (r) obj;
            if (rVar.f293444c) {
                linkedHashMap.put(Integer.valueOf(i16), r.a(rVar, null, null, false, 3, null));
            }
            i16 = i17;
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            r rVar2 = (r) linkedHashMap.get(Integer.valueOf(iIntValue));
            if (rVar2 != null) {
                arrayList.set(iIntValue, rVar2);
                transitionAdapter.notifyItemChanged(iIntValue);
            }
        }
        int i18 = selectedPack.f293399b;
        r rVar3 = (r) ph5.n0.Y(arrayList, i18);
        if (rVar3 != null) {
            transitionAdapter.v(i18, r.a(rVar3, null, null, true, 3, null));
        }
        if (rVar3 != null) {
            or0.f.b(getTransitionRv(), selectedPack.f293399b, false, 2, null);
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q
    public void c(Context context, FrameLayout bodyContainerLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bodyContainerLayout, "bodyContainerLayout");
        ad.b(context).inflate(R.layout.dlw, bodyContainerLayout);
    }

    public final di5.l getOnApplyToAllButtonClicked() {
        return this.L;
    }

    public final di5.a getOnAttached() {
        return this.f293395J;
    }

    public final di5.a getOnClosed() {
        return this.M;
    }

    public final di5.p getOnTransitionSelected() {
        return this.K;
    }

    public final r getSelectedTransitionInfo() {
        return this.S;
    }

    @Override // bp0.f
    public String getToolbarTitle() throws Resources.NotFoundException {
        String string = js4.m.a(getContext()).getString(R.string.m1p);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.l, com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void p() {
        super.p();
        getTransitionRv().setVisibility(8);
        View applyToAllButton = getApplyToAllButton();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(applyToAllButton, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionPanel", "hideContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        applyToAllButton.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(applyToAllButton, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionPanel", "hideContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View loadingView = getLoadingView();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(loadingView, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionPanel", "hideContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        loadingView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(loadingView, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionPanel", "hideContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        di5.a aVar = this.f293395J;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void s() {
        di5.a aVar = this.M;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    public final void setInitTransitionInfo(r initTransitionInfo) {
        kotlin.jvm.internal.o.g(initTransitionInfo, "initTransitionInfo");
        this.S = initTransitionInfo;
    }

    public final void setOnApplyToAllButtonClicked(di5.l lVar) {
        this.L = lVar;
    }

    public final void setOnAttached(di5.a aVar) {
        this.f293395J = aVar;
    }

    public final void setOnClosed(di5.a aVar) {
        this.M = aVar;
    }

    public final void setOnTransitionSelected(di5.p pVar) {
        this.K = pVar;
    }

    public final void setSelectedTransitionInfo(r rVar) {
        kotlin.jvm.internal.o.g(rVar, "<set-?>");
        this.S = rVar;
    }

    public final void setTransitionUiState(h0 state) {
        kotlin.jvm.internal.o.g(state, "state");
        n0 n0Var = state.f293404c;
        boolean z16 = n0Var instanceof j0;
        g0 g0Var = state.f293403b;
        if (!z16) {
            if (n0Var instanceof m0) {
                L(g0Var);
                return;
            }
            if (n0Var instanceof k0) {
                k0 k0Var = (k0) n0Var;
                getTransitionAdapter().x(k0Var.f293416a, k0Var.f293417b);
                return;
            } else {
                if (n0Var instanceof l0) {
                    L(g0Var);
                    l0 l0Var = (l0) n0Var;
                    getTransitionAdapter().x(l0Var.f293422a, l0Var.f293423b);
                    return;
                }
                return;
            }
        }
        getTransitionAdapter().w(state.f293402a);
        L(g0Var);
        getTransitionRv().setVisibility(0);
        View applyToAllButton = getApplyToAllButton();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(applyToAllButton, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionPanel", "showContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        applyToAllButton.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(applyToAllButton, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionPanel", "showContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View loadingView = getLoadingView();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(loadingView, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionPanel", "showContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        loadingView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(loadingView, "com/tencent/mm/mj_publisher/finder/movie_composing/panel/clip/transition/TransitionPanel", "showContent", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel
    public void u(com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.q panel) {
        kotlin.jvm.internal.o.g(panel, "panel");
        Resources resourcesA = js4.m.a(getContext());
        RecyclerView transitionRv = getTransitionRv();
        transitionRv.setLayoutManager(new LinearLayoutManager(transitionRv.getContext(), 0, false));
        k2 itemAnimator = transitionRv.getItemAnimator();
        l3 l3Var = itemAnimator instanceof l3 ? (l3) itemAnimator : null;
        if (l3Var != null) {
            l3Var.f7827g = false;
        }
        transitionRv.N(new wo0.c(resourcesA.getDimensionPixelSize(R.dimen.f36490c9), resourcesA.getDimensionPixelSize(R.dimen.f36506cn), resourcesA.getDimensionPixelSize(R.dimen.f36506cn), 0, 0, wo0.f.f394095f, 24, null));
        transitionRv.setAdapter(getTransitionAdapter());
        getApplyToAllButton().setOnClickListener(new a0(this));
    }
}
