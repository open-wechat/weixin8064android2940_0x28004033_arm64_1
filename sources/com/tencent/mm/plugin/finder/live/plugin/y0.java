package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class y0 extends i implements com.tencent.mm.modelbase.u0 {

    /* renamed from: p, reason: collision with root package name */
    public final p62.p f109063p;

    /* renamed from: q, reason: collision with root package name */
    public final p62.q f109064q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        p62.r rVar = new p62.r(context, S0(), statusMonitor);
        this.f109063p = rVar;
        Context context2 = root.getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        p62.t tVar = new p62.t(root, (MMActivity) context2, rVar);
        rVar.f325093e = tVar;
        tVar.f325135i = new x0(tVar);
        this.f109064q = tVar;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        p62.q qVar;
        p62.q qVar2;
        p62.q qVar3;
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        p62.p pVar = this.f109063p;
        if (iOrdinal == 219) {
            if (pVar == null || (qVar = ((p62.r) pVar).f325093e) == null) {
                return;
            }
            p62.t tVar = (p62.t) qVar;
            if (com.tencent.mm.sdk.platformtools.r4.G().getBoolean("MMKVFinderLiveAllowanceGiftCardViewCallbackAnchor", false)) {
                return;
            }
            com.tencent.mm.sdk.platformtools.r4.G().putBoolean("MMKVFinderLiveAllowanceGiftCardViewCallbackAnchor", true);
            View view = tVar.f325132f;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showVisitorGuideCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showVisitorGuideCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view2 = tVar.f325133g;
            if (view2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showVisitorGuideCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showVisitorGuideCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view3 = tVar.f325134h;
            if (view3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showVisitorGuideCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showVisitorGuideCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view4 = tVar.f325130d;
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showVisitorGuideCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showVisitorGuideCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (iOrdinal == 221) {
            if (pVar == null || (qVar2 = ((p62.r) pVar).f325093e) == null) {
                return;
            }
            p62.t tVar2 = (p62.t) qVar2;
            View view5 = tVar2.f325132f;
            if (view5 != null) {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showFailedCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showFailedCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view6 = tVar2.f325133g;
            if (view6 != null) {
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal6 = je0.c.f279565a;
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showFailedCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showFailedCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view7 = tVar2.f325134h;
            if (view7 != null) {
                ArrayList arrayList7 = new ArrayList();
                ThreadLocal threadLocal7 = je0.c.f279565a;
                arrayList7.add(8);
                Collections.reverse(arrayList7);
                ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showFailedCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showFailedCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view8 = tVar2.f325130d;
            ArrayList arrayList8 = new ArrayList();
            ThreadLocal threadLocal8 = je0.c.f279565a;
            arrayList8.add(0);
            Collections.reverse(arrayList8);
            ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showFailedCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showFailedCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (iOrdinal != 222 || pVar == null || (qVar3 = ((p62.r) pVar).f325093e) == null) {
            return;
        }
        p62.t tVar3 = (p62.t) qVar3;
        View view9 = tVar3.f325132f;
        if (view9 != null) {
            ArrayList arrayList9 = new ArrayList();
            ThreadLocal threadLocal9 = je0.c.f279565a;
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(view9, arrayList9.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showAnchorGuideCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showAnchorGuideCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view10 = tVar3.f325133g;
        if (view10 != null) {
            ArrayList arrayList10 = new ArrayList();
            ThreadLocal threadLocal10 = je0.c.f279565a;
            arrayList10.add(0);
            Collections.reverse(arrayList10);
            ie0.a.d(view10, arrayList10.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showAnchorGuideCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showAnchorGuideCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view11 = tVar3.f325134h;
        if (view11 != null) {
            ArrayList arrayList11 = new ArrayList();
            ThreadLocal threadLocal11 = je0.c.f279565a;
            arrayList11.add(8);
            Collections.reverse(arrayList11);
            ie0.a.d(view11, arrayList11.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showAnchorGuideCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view11.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(view11, "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showAnchorGuideCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view12 = tVar3.f325130d;
        ArrayList arrayList12 = new ArrayList();
        ThreadLocal threadLocal12 = je0.c.f279565a;
        arrayList12.add(0);
        Collections.reverse(arrayList12);
        ie0.a.d(view12, arrayList12.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showAnchorGuideCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view12.setVisibility(((Integer) arrayList12.get(0)).intValue());
        ie0.a.f(view12, "com/tencent/mm/plugin/finder/live/component/FinderLiveAllowanceGiftCardViewCallback", "showAnchorGuideCardView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        View view;
        super.O0();
        p62.q qVar = this.f109064q;
        if (qVar == null || (view = ((p62.t) qVar).f325134h) == null) {
            return;
        }
        view.setBackground(null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        View view;
        Resources resources;
        p62.q qVar = this.f109064q;
        if (qVar == null || (view = ((p62.t) qVar).f325134h) == null) {
            return;
        }
        Context context = view.getContext();
        view.setBackground((context == null || (resources = context.getResources()) == null) ? null : resources.getDrawable(R.drawable.c47));
    }
}
