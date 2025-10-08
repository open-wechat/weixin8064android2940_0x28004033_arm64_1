package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderTagClickEvent;
import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.storage.FinderStaggeredConfig$getItemConvertFactory$1;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.plugin.finder.storage.wc0;
import com.tencent.mm.plugin.finder.storage.xc0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import wq4.tr0;

/* loaded from: classes2.dex */
public final class n70 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.ju f127174d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n70(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b_d;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        getActivity().finish();
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).setMMTitle(R.string.ckm);
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity2).setBackBtn(new m70(this));
        AppCompatActivity activity3 = getActivity();
        kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        this.f127174d = new com.tencent.mm.plugin.finder.feed.ju((MMActivity) activity3);
        AppCompatActivity activity4 = getActivity();
        kotlin.jvm.internal.o.e(activity4, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity4;
        com.tencent.mm.plugin.finder.feed.ju juVar = this.f127174d;
        if (juVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        com.tencent.mm.plugin.finder.feed.ou ouVar = new com.tencent.mm.plugin.finder.feed.ou(mMActivity, juVar, getRootView(), getFragment());
        final com.tencent.mm.plugin.finder.feed.ju juVar2 = this.f127174d;
        if (juVar2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        juVar2.f101275i = ouVar;
        com.tencent.mm.plugin.finder.feed.vt vtVarC = juVar2.c();
        FinderTimelineFeedLoader finderTimelineFeedLoader = juVar2.f101280q;
        ArrayList data = finderTimelineFeedLoader.getDataListJustForAdapter();
        com.tencent.mm.plugin.finder.feed.ou ouVar2 = (com.tencent.mm.plugin.finder.feed.ou) vtVarC;
        kotlin.jvm.internal.o.g(data, "data");
        Resources resources = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources();
        ouVar2.f().setLimitTopRequest(((int) resources.getDimension(R.dimen.f37309zi)) - ((int) resources.getDimension(R.dimen.f36474bu)));
        ouVar2.f().setRefreshTargetY(((int) resources.getDimension(R.dimen.f36539dj)) - ((int) resources.getDimension(R.dimen.f37309zi)));
        ouVar2.f().setDamping(1.85f);
        RecyclerView recyclerView = ouVar2.f().getRecyclerView();
        jd0 jd0Var = ouVar2.f102816i;
        MMActivity activity5 = ouVar2.f102811d;
        recyclerView.setRecycledViewPool(jd0Var.e(activity5));
        ouVar2.f102817m = new WxRecyclerAdapter(new FinderStaggeredConfig$getItemConvertFactory$1((xc0) jd0Var, new com.tencent.mm.plugin.finder.feed.ku(ouVar2)), data, false);
        Context context = ouVar2.f102813f.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        recyclerView.setLayoutManager(jd0Var.d(context));
        recyclerView.N(new wc0());
        com.tencent.mm.plugin.finder.feed.ju juVar3 = (com.tencent.mm.plugin.finder.feed.ju) ouVar2.f102812e;
        juVar3.getClass();
        LinkedList linkedList = new LinkedList();
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_COMMENT_INT_SYNC, 0);
        int iR2 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_LIKE_INT_SYNC, 0);
        int iR3 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_OBJECT_LIEK_LIKE_INT_SYNC, 0);
        int iR4 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_OBJECT_RECOMMEND_LIKE_INT_SYNC, 0);
        rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_FOLLOW_ACCEPT_INT_SYNC, 0);
        int iR5 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_FRIEND_RECOMMEND_INT_SYNC, 0);
        sf2.r rVar = juVar3.f101284u;
        rVar.f355549d = iR + iR2 + iR3 + iR4 + iR5;
        rVar.f355551f = iR;
        rVar.f355552g = iR5;
        rVar.f355550e = iR2 + iR3 + iR4;
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_WX_MENTION_AVATAR_STRING_SYNC, "");
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
        rVar.f355553h = (String) objM;
        linkedList.add(rVar);
        linkedList.add(juVar3.f101277n);
        linkedList.add(juVar3.f101282s);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            c75.n0.O(ouVar2.e(), (c75.w) it.next(), false, 2, null);
        }
        ouVar2.e().f20416o = new com.tencent.mm.plugin.finder.feed.lu(data, ouVar2);
        recyclerView.setAdapter(ouVar2.e());
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemViewCacheSize(4);
        ouVar2.f().setActionCallback(new com.tencent.mm.plugin.finder.feed.mu(ouVar2));
        kotlin.jvm.internal.o.g(activity5, "activity");
        h42.n nVarM3 = ((jz) d05.z.f207384a.a(activity5).a(jz.class)).M3(4);
        if (nVarM3 != null) {
            nVarM3.d(ouVar2.f().getRecyclerView());
        }
        Dispatcher.register$default(finderTimelineFeedLoader, ouVar.f(), false, 2, null);
        Dispatcher.register$default(juVar2.f101271e, juVar2.f101281r, false, 2, null);
        juVar2.f101272f.A3(4).f366220c.size();
        BaseFeedLoader.requestInit$default(finderTimelineFeedLoader, false, 1, null);
        finderTimelineFeedLoader.f101796z = new com.tencent.mm.plugin.finder.feed.zt(juVar2);
        ((com.tencent.mm.plugin.finder.feed.ou) juVar2.c()).getRecyclerView().f(new com.tencent.mm.plugin.finder.feed.au(juVar2));
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<FinderTagClickEvent> iListener = new IListener<FinderTagClickEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderTimelineMachinePresenter$onAttach$3
            {
                this.__eventId = 1775861366;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderTagClickEvent event = (FinderTagClickEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.V(new du(event, juVar2));
                return true;
            }
        };
        juVar2.f101283t = iListener;
        iListener.alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.plugin.finder.feed.ju juVar = this.f127174d;
        if (juVar != null) {
            juVar.onDetach();
        } else {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        super.onFinished();
        com.tencent.mm.plugin.finder.feed.ju juVar = this.f127174d;
        if (juVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        to2.l0.J3(juVar.f101272f, "Finder.TimelineMachinePresenter_finish", 4, 0, juVar.f101276m, juVar.f101280q.getDataListJustForAdapter(), null, null, false, false, 480, null);
        tr0 tr0Var = juVar.f101278o;
        if (tr0Var != null) {
            to2.y1 y1Var = juVar.f101273g;
            y1Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTagCacheVm", "tabType=4 lastExitPosition=-1  lastDataList size=" + tr0Var.getList(0).size() + ' ', null);
            ConcurrentHashMap concurrentHashMap = y1Var.f366421d;
            to2.x1 x1Var = new to2.x1(4);
            x1Var.f366413b = tr0Var;
            concurrentHashMap.put(4, x1Var);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
        super.onUserVisibleFocused();
        com.tencent.mm.plugin.finder.feed.ju juVar = this.f127174d;
        if (juVar != null) {
            ah0.v.J(null, new com.tencent.mm.plugin.finder.feed.gu(juVar));
        } else {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
    }
}
