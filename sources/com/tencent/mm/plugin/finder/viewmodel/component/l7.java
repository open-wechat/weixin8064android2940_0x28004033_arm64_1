package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class l7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t7 f126988d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(t7 t7Var, Continuation continuation) {
        super(2, continuation);
        this.f126988d = t7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l7(this.f126988d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l7 l7Var = (l7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        l7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        t7 t7Var = this.f126988d;
        t7Var.F3();
        if (t7Var.f127877n.isEmpty()) {
            t7Var.D3().setVisibility(0);
            View view = t7Var.f127873g;
            if (view == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderCollectionPurchaseListUIC", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderCollectionPurchaseListUIC", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = t7Var.f127874h;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("nothingView");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderCollectionPurchaseListUIC", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderCollectionPurchaseListUIC", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewE3 = t7Var.E3();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewE3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderCollectionPurchaseListUIC", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewE3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewE3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderCollectionPurchaseListUIC", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view3 = t7Var.f127874h;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("nothingView");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderCollectionPurchaseListUIC", "hideAllTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderCollectionPurchaseListUIC", "hideAllTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewE32 = t7Var.E3();
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewE32, arrayList5.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderCollectionPurchaseListUIC", "hideAllTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewE32.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewE32, "com/tencent/mm/plugin/finder/viewmodel/component/FinderCollectionPurchaseListUIC", "hideAllTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            t7Var.D3().setVisibility(8);
            WxRecyclerAdapter wxRecyclerAdapter = t7Var.f127876m;
            if (wxRecyclerAdapter == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            wxRecyclerAdapter.notifyDataSetChanged();
            if (!t7Var.f127881r) {
                t7Var.getRlLayout().l();
            }
        }
        return oh5.f0.f319900a;
    }
}
