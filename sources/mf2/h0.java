package mf2;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberSearchUI;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMemberSearchUI f304784d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f304785e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(FinderMemberSearchUI finderMemberSearchUI, List list, Continuation continuation) {
        super(2, continuation);
        this.f304784d = finderMemberSearchUI;
        this.f304785e = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f304784d, this.f304785e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h0 h0Var = (h0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        FinderMemberSearchUI finderMemberSearchUI = this.f304784d;
        finderMemberSearchUI.f114497x.addAll(this.f304785e);
        FrameLayout frameLayout = finderMemberSearchUI.f114492s;
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("loadingLayout");
            throw null;
        }
        frameLayout.setVisibility(8);
        View view = finderMemberSearchUI.retryView;
        if (view == null) {
            kotlin.jvm.internal.o.o("retryView");
            throw null;
        }
        view.setOnClickListener(null);
        if (finderMemberSearchUI.f114497x.isEmpty()) {
            FrameLayout frameLayout2 = finderMemberSearchUI.f114492s;
            if (frameLayout2 == null) {
                kotlin.jvm.internal.o.o("loadingLayout");
                throw null;
            }
            frameLayout2.setVisibility(0);
            View view2 = finderMemberSearchUI.loadingView;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/ui/FinderMemberSearchUI", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/member/ui/FinderMemberSearchUI", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = finderMemberSearchUI.nothingView;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("nothingView");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/member/ui/FinderMemberSearchUI", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/member/ui/FinderMemberSearchUI", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = finderMemberSearchUI.retryView;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("retryView");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/member/ui/FinderMemberSearchUI", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/member/ui/FinderMemberSearchUI", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view5 = finderMemberSearchUI.nothingView;
            if (view5 == null) {
                kotlin.jvm.internal.o.o("nothingView");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/member/ui/FinderMemberSearchUI", "hideAllTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/member/ui/FinderMemberSearchUI", "hideAllTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = finderMemberSearchUI.retryView;
            if (view6 == null) {
                kotlin.jvm.internal.o.o("retryView");
                throw null;
            }
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view6, arrayList5.toArray(), "com/tencent/mm/plugin/finder/member/ui/FinderMemberSearchUI", "hideAllTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/finder/member/ui/FinderMemberSearchUI", "hideAllTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            FrameLayout frameLayout3 = finderMemberSearchUI.f114492s;
            if (frameLayout3 == null) {
                kotlin.jvm.internal.o.o("loadingLayout");
                throw null;
            }
            frameLayout3.setVisibility(8);
            if (!finderMemberSearchUI.Y6()) {
                finderMemberSearchUI.W6().setVisibility(0);
            }
            WxRecyclerAdapter wxRecyclerAdapter = finderMemberSearchUI.f114496w;
            if (wxRecyclerAdapter == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            wxRecyclerAdapter.notifyDataSetChanged();
            if (finderMemberSearchUI.D != 1) {
                finderMemberSearchUI.W6().l();
            }
        }
        return oh5.f0.f319900a;
    }
}
