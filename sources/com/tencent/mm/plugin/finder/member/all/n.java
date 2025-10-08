package com.tencent.mm.plugin.finder.member.all;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderMemberAllFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.member.ui.FinderMemberAllSubTabFragment;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import d05.z;
import java.util.ArrayList;
import java.util.Collections;
import wq4.al2;

/* loaded from: classes2.dex */
public final class n extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public FinderMemberAllFeedLoader f114173d;

    /* renamed from: e, reason: collision with root package name */
    public m f114174e;

    /* renamed from: f, reason: collision with root package name */
    public q f114175f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f114176g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.dcb;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String str;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        al2 al2VarJ3 = ((jz) z.f207384a.a(activity).a(jz.class)).J3();
        Fragment fragment = getFragment();
        FinderMemberAllSubTabFragment finderMemberAllSubTabFragment = fragment instanceof FinderMemberAllSubTabFragment ? (FinderMemberAllSubTabFragment) fragment : null;
        if (finderMemberAllSubTabFragment == null || (str = finderMemberAllSubTabFragment.f114460t) == null) {
            str = "";
        }
        String str2 = str;
        Fragment fragment2 = getFragment();
        FinderMemberAllSubTabFragment finderMemberAllSubTabFragment2 = fragment2 instanceof FinderMemberAllSubTabFragment ? (FinderMemberAllSubTabFragment) fragment2 : null;
        int i16 = finderMemberAllSubTabFragment2 != null ? finderMemberAllSubTabFragment2.f121580p : 0;
        this.f114173d = new FinderMemberAllFeedLoader(al2VarJ3, str2, np2.c.e(getContext()), null, i16 == 10 ? 1 : 0);
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity2;
        FinderMemberAllFeedLoader finderMemberAllFeedLoader = this.f114173d;
        if (finderMemberAllFeedLoader == null) {
            kotlin.jvm.internal.o.o("feedLoader");
            throw null;
        }
        this.f114174e = new m(mMActivity, str2, finderMemberAllFeedLoader);
        AppCompatActivity activity3 = getActivity();
        kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity2 = (MMActivity) activity3;
        View viewFindViewById = findViewById(R.id.qny);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        m mVar = this.f114174e;
        if (mVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        final q qVar = new q(mMActivity2, viewFindViewById, mVar, str2, i16);
        this.f114175f = qVar;
        View view = qVar.f114179d;
        View viewFindViewById2 = view.findViewById(R.id.f40819dg3);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        qVar.f114184i = viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.lbi);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        qVar.f114185m = viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.m2g);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        qVar.f114186n = viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.dft);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        qVar.f114187o = viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R.id.q0u);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        qVar.f114188p = (FinderRefreshLayout) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R.id.q0t);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        qVar.f114189q = (RecyclerView) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R.id.ilg);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        qVar.f114190r = viewFindViewById8;
        qVar.f114191s = new com.tencent.mm.plugin.finder.member.convert.c(qVar.f114180e, qVar.f114183h, qVar.f114181f, false, qVar.f114182g);
        RecyclerView recyclerView = qVar.f114189q;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView.setItemAnimator(null);
        RecyclerView recyclerView2 = qVar.f114189q;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        com.tencent.mm.plugin.finder.member.convert.c cVar = qVar.f114191s;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("config");
            throw null;
        }
        recyclerView2.setLayoutManager(cVar.d(qVar.f114183h));
        RecyclerView recyclerView3 = qVar.f114189q;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        com.tencent.mm.plugin.finder.member.convert.c cVar2 = qVar.f114191s;
        if (cVar2 == null) {
            kotlin.jvm.internal.o.o("config");
            throw null;
        }
        recyclerView3.N(cVar2.c());
        RecyclerView recyclerView4 = qVar.f114189q;
        if (recyclerView4 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView4.setAdapter(new WxRecyclerAdapter(new s() { // from class: com.tencent.mm.plugin.finder.member.all.FinderMemberAllViewCallback$initRecycleView$1
            @Override // c75.s
            public r getItemConvert(int type) {
                com.tencent.mm.plugin.finder.member.convert.c cVar3 = qVar.f114191s;
                if (cVar3 != null) {
                    return cVar3.b(null).getItemConvert(type);
                }
                kotlin.jvm.internal.o.o("config");
                throw null;
            }
        }, qVar.f114180e.f114165f.getDataList(), false));
        qVar.a().setOnSimpleAction(new o(qVar));
        m mVar2 = this.f114174e;
        if (mVar2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        q qVar2 = this.f114175f;
        if (qVar2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        mVar2.f114166g = qVar2;
        mVar2.f114167h = new a(mVar2, qVar2.a());
        l lVar = new l(mVar2);
        FinderMemberAllFeedLoader finderMemberAllFeedLoader2 = mVar2.f114165f;
        finderMemberAllFeedLoader2.f101645i = lVar;
        q qVar3 = mVar2.f114166g;
        if (qVar3 != null) {
            View view2 = qVar3.f114184i;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("emptyLayout");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = qVar3.f114187o;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("emptyTip");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = qVar3.f114186n;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("retryTip");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view5 = qVar3.f114185m;
            if (view5 == null) {
                kotlin.jvm.internal.o.o("progress");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/member/all/FinderMemberAllViewCallback", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        a aVar = mVar2.f114167h;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("actionCallback");
            throw null;
        }
        Dispatcher.register$default(finderMemberAllFeedLoader2, aVar, false, 2, null);
        mVar2.f114169m.alive();
        mVar2.f114170n.alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        m mVar = this.f114174e;
        if (mVar != null) {
            mVar.onDetach();
        } else {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
        super.onUserVisibleFocused();
        if (this.f114176g) {
            return;
        }
        this.f114176g = true;
        m mVar = this.f114174e;
        if (mVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        FinderMemberAllFeedLoader finderMemberAllFeedLoader = mVar.f114165f;
        BaseFeedLoader.requestInit$default(finderMemberAllFeedLoader, false, 1, null);
        finderMemberAllFeedLoader.requestRefresh();
    }
}
