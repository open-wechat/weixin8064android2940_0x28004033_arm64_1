package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.jp1;
import wq4.nf1;

/* loaded from: classes.dex */
public final class n2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xd2.b f107499d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l3 f107500e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(xd2.b bVar, l3 l3Var, Continuation continuation) {
        super(2, continuation);
        this.f107499d = bVar;
        this.f107500e = l3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n2(this.f107499d, this.f107500e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        xd2.b bVar = this.f107499d;
        jp1 jp1Var = bVar.f422629t;
        oh5.f0 f0Var = oh5.f0.f319900a;
        l3 l3Var = this.f107500e;
        if (jp1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.LiveAnchorAfterPlugin", "prepareReplayPanel:info.liveInfo is null", null);
            View view = l3Var.f107269u;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareReplayPanel$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareReplayPanel$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return f0Var;
        }
        if (l3Var.f107269u.getVisibility() != 0) {
            View view2 = l3Var.f107269u;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareReplayPanel$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareReplayPanel$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        jp1 jp1Var2 = bVar.f422629t;
        Integer num = jp1Var2 != null ? new Integer(jp1Var2.getInteger(31)) : null;
        nf1 nf1Var = bVar.f422630u;
        Integer num2 = nf1Var != null ? new Integer(nf1Var.getInteger(0)) : null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "Setup replay panel with status:" + num + ", canBeCancelled:" + num2, null);
        l3Var.A.setText(l3Var.B1(true));
        l3Var.F1(((zd2.v0) l3Var.P0(zd2.v0.class)).h4(), l3Var.f107274z, -1);
        if (bVar.f422625p == 0 || (num != null && num.intValue() == 7)) {
            l3Var.f107270v.setVisibility(8);
            l3Var.f107271w.setVisibility(0);
            View view3 = l3Var.f107273y;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareReplayPanel$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareReplayPanel$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            l3Var.f107272x.setText(l3Var.f3734d.getContext().getResources().getString(R.string.f47351nh3));
        } else if (num != null && num.intValue() == 3) {
            l3Var.f107270v.setVisibility(8);
            l3Var.f107271w.setVisibility(0);
            if (num2 != null && num2.intValue() == 1) {
                View view4 = l3Var.f107273y;
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareReplayPanel$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareReplayPanel$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                View view5 = l3Var.f107273y;
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareReplayPanel$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareReplayPanel$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            l3Var.f107272x.setText(l3Var.f3734d.getContext().getResources().getString(R.string.d3m));
        } else if (num != null && num.intValue() == 1) {
            l3Var.f107270v.setVisibility(8);
            l3Var.f107271w.setVisibility(0);
            View view6 = l3Var.f107273y;
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareReplayPanel$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$prepareReplayPanel$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            l3Var.f107272x.setText(l3Var.f3734d.getContext().getResources().getString(R.string.d3l));
        } else if (num != null && num.intValue() == 0) {
            l3Var.f107270v.setVisibility(0);
            l3Var.f107271w.setVisibility(8);
            s65.a1.h(l3Var.f107270v, new m2());
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.LiveAnchorAfterPlugin", "Unknown replay status: " + num, null);
            l3Var.f107270v.setVisibility(8);
            l3Var.f107271w.setVisibility(8);
        }
        return f0Var;
    }
}
