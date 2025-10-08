package com.tencent.mm.plugin.finder.playlist;

import android.view.View;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class j2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f115429d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(q2 q2Var, Continuation continuation) {
        super(2, continuation);
        this.f115429d = q2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j2(this.f115429d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j2 j2Var = (j2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        j2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        t2 t2Var = this.f115429d.f115500c;
        if (t2Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        t2Var.e();
        if (this.f115429d.f115499b.isEmpty()) {
            t2 t2Var2 = this.f115429d.f115500c;
            if (t2Var2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            t2Var2.a().setVisibility(0);
            View view = t2Var2.f115553f;
            if (view == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListViewCallback", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/playlist/FinderPlayListViewCallback", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = t2Var2.f115554g;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("nothingView");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListViewCallback", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/playlist/FinderPlayListViewCallback", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewC = t2Var2.c();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewC, arrayList3.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListViewCallback", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewC.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewC, "com/tencent/mm/plugin/finder/playlist/FinderPlayListViewCallback", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            t2 t2Var3 = this.f115429d.f115500c;
            if (t2Var3 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            View view3 = t2Var3.f115554g;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("nothingView");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListViewCallback", "hideAllTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/playlist/FinderPlayListViewCallback", "hideAllTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewC2 = t2Var3.c();
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewC2, arrayList5.toArray(), "com/tencent/mm/plugin/finder/playlist/FinderPlayListViewCallback", "hideAllTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewC2.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewC2, "com/tencent/mm/plugin/finder/playlist/FinderPlayListViewCallback", "hideAllTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            t2Var3.a().setVisibility(8);
            WxRecyclerAdapter wxRecyclerAdapter = this.f115429d.f115501d;
            if (wxRecyclerAdapter == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            wxRecyclerAdapter.notifyDataSetChanged();
            if (!this.f115429d.f115506i) {
                t2 t2Var4 = this.f115429d.f115500c;
                if (t2Var4 == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                t2Var4.d().l();
            }
        }
        return oh5.f0.f319900a;
    }
}
