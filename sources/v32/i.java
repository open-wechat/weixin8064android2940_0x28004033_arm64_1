package v32;

import ah0.v;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderLiveFeedCancelTipShowEvent;
import com.tencent.mm.plugin.finder.convert.xe;
import com.tencent.mm.plugin.finder.view.FinderFeedLiveRecommendView;
import com.tencent.mm.plugin.finder.view.FinderLiveBubbleLayoutCompatSlideEnter;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import rg0.j1;
import v32.c;
import v32.i;
import x52.nl;

/* loaded from: classes2.dex */
public final class i extends u42.c {

    /* renamed from: e, reason: collision with root package name */
    public e4 f378009e;

    /* renamed from: f, reason: collision with root package name */
    public e4 f378010f;

    /* renamed from: g, reason: collision with root package name */
    public ViewGroup f378011g;

    /* renamed from: h, reason: collision with root package name */
    public IListener f378012h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    @Override // u42.c
    public void C3() {
        m2.j("FinderLiveSlideEnterLiveTipController", "onBind", null);
        s0 s0Var = this.f369882d.f369890i;
        Object obj = s0Var != null ? s0Var.f20431e : null;
        final FragmentActivity fragmentActivity = obj instanceof FragmentActivity ? (FragmentActivity) obj : null;
        if (fragmentActivity != null) {
            this.f378012h = new IListener<FinderLiveFeedCancelTipShowEvent>(fragmentActivity) { // from class: com.tencent.mm.plugin.finder.convert.convertcontroller.FinderLiveSlideEnterLiveTipController$onBind$1$1
                {
                    this.__eventId = -441151460;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    FinderLiveFeedCancelTipShowEvent event = (FinderLiveFeedCancelTipShowEvent) iEvent;
                    o.g(event, "event");
                    m2.j("FinderLiveSlideEnterLiveTipController", "onStopTimeListener", null);
                    i iVar = this;
                    e4 e4Var = iVar.f378009e;
                    if (e4Var != null) {
                        e4Var.d();
                    }
                    v.V(new c(iVar));
                    return false;
                }
            };
        }
    }

    @Override // u42.c
    public void D3() {
        Boolean boolValueOf;
        FinderLiveBubbleLayoutCompatSlideEnter finderLiveBubbleLayoutCompatSlideEnter;
        m2.j("FinderLiveSlideEnterLiveTipController", "onFocusFeedCenter", null);
        IListener iListener = this.f378012h;
        if (iListener != null) {
            iListener.alive();
        }
        m2.j("FinderLiveSlideEnterLiveTipController", "tryToStartGuideTimer", null);
        u42.g gVar = this.f369882d;
        s0 s0Var = gVar.f369890i;
        if (s0Var == null || (finderLiveBubbleLayoutCompatSlideEnter = (FinderLiveBubbleLayoutCompatSlideEnter) s0Var.n(R.id.szd)) == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(finderLiveBubbleLayoutCompatSlideEnter.L || finderLiveBubbleLayoutCompatSlideEnter.M);
        }
        if (kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE)) {
            m2.j("FinderLiveSlideEnterLiveTipController", "in sliding", null);
            return;
        }
        r rVar = gVar.f369891m;
        xe xeVar = rVar instanceof xe ? (xe) rVar : null;
        if (!(xeVar != null && xeVar.f98486h == 4)) {
            m2.s("FinderLiveSlideEnterLiveTipController", "tabType is unSupport", null);
            return;
        }
        nl nlVar = nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) nl.J6).getValue()).p()).intValue() != 1) {
            m2.s("FinderLiveSlideEnterLiveTipController", "switch is off", null);
            return;
        }
        if (j1.u().d().o(y2.USERINFO_FINDER_LIVE_FEED_SHOW_SLIDE_TO_ENTER_BOOLEAN_SYNC, false)) {
            m2.s("FinderLiveSlideEnterLiveTipController", "already tip", null);
            return;
        }
        e4 e4Var = this.f378009e;
        if (e4Var != null) {
            e4Var.d();
        }
        h hVar = new h(this);
        m2.j("FinderLiveSlideEnterLiveTipController", "startShowGuideTimer delaySecond=5", null);
        e4 e4Var2 = new e4("ShownSlideToClose::Timer", (d4) new g(hVar), false);
        long j16 = 5 * 1000;
        e4Var2.c(j16, j16);
        this.f378009e = e4Var2;
    }

    @Override // u42.c
    public void I3() {
        m2.j("FinderLiveSlideEnterLiveTipController", "onUnFocusFeedCenter", null);
        IListener iListener = this.f378012h;
        if (iListener != null) {
            iListener.dead();
        }
        e4 e4Var = this.f378009e;
        if (e4Var != null) {
            e4Var.d();
        }
        e4 e4Var2 = this.f378010f;
        if (e4Var2 != null) {
            e4Var2.d();
        }
    }

    @Override // u42.c
    public void L3() {
        m2.j("FinderLiveSlideEnterLiveTipController", "onViewRecycled", null);
        IListener iListener = this.f378012h;
        if (iListener != null) {
            iListener.dead();
        }
        e4 e4Var = this.f378009e;
        if (e4Var != null) {
            e4Var.d();
        }
        e4 e4Var2 = this.f378010f;
        if (e4Var2 != null) {
            e4Var2.d();
        }
    }

    public final void M3() {
        try {
            m2.j("FinderLiveSlideEnterLiveTipController", "clean", null);
            ViewGroup viewGroup = this.f378011g;
            if (viewGroup != null) {
                v.A(viewGroup);
            }
            ViewGroup viewGroup2 = this.f378011g;
            MMPAGView mMPAGView = viewGroup2 != null ? (MMPAGView) viewGroup2.findViewById(R.id.tw6) : null;
            if (mMPAGView != null) {
                mMPAGView.h();
            }
            ViewGroup viewGroup3 = this.f378011g;
            if (viewGroup3 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewGroup3, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                int iIntValue = ((Integer) arrayList.get(0)).intValue();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Integer.valueOf(iIntValue));
                Collections.reverse(arrayList2);
                ie0.a.d(viewGroup3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/convertcontroller/FinderLiveSlideEnterLiveTipController", "clean", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewGroup3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewGroup3, "com/tencent/mm/plugin/finder/convert/convertcontroller/FinderLiveSlideEnterLiveTipController", "clean", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ie0.a.f(viewGroup3, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } catch (Exception e16) {
            m2.e("FinderLiveSlideEnterLiveTipController", "clean fail " + e16, null);
        }
    }

    public final void N3(boolean z16) {
        FinderFeedLiveRecommendView finderFeedLiveRecommendView;
        s0 s0Var = this.f369882d.f369890i;
        if (s0Var == null || (finderFeedLiveRecommendView = (FinderFeedLiveRecommendView) s0Var.n(R.id.efr)) == null) {
            return;
        }
        m2.j("FinderFeedLiveRecommendView", "updateTouchTipVisible " + z16, null);
        if (z16) {
            View view = finderFeedLiveRecommendView.f123309e;
            if (view == null) {
                kotlin.jvm.internal.o.o("root");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/FinderFeedLiveRecommendView", "updateTouchTipVisible", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/view/FinderFeedLiveRecommendView", "updateTouchTipVisible", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            View view2 = finderFeedLiveRecommendView.f123309e;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("root");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderFeedLiveRecommendView", "updateTouchTipVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/view/FinderFeedLiveRecommendView", "updateTouchTipVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = finderFeedLiveRecommendView.f123309e;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList3.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/FinderFeedLiveRecommendView", "updateTouchTipVisible", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view3.setAlpha(((Float) arrayList3.get(0)).floatValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/view/FinderFeedLiveRecommendView", "updateTouchTipVisible", "(Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view4 = finderFeedLiveRecommendView.f123309e;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(4);
        Collections.reverse(arrayList4);
        ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/view/FinderFeedLiveRecommendView", "updateTouchTipVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/view/FinderFeedLiveRecommendView", "updateTouchTipVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
