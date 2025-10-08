package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ar;
import com.tencent.mm.plugin.finder.feed.br;
import com.tencent.mm.plugin.finder.feed.sq;
import com.tencent.mm.plugin.finder.feed.tq;
import com.tencent.mm.plugin.finder.feed.vq;
import com.tencent.mm.plugin.finder.feed.xq;
import com.tencent.mm.plugin.finder.feed.yq;
import com.tencent.mm.plugin.finder.feed.zq;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.LinkedList;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public final class j0 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public vq f116955d;

    /* renamed from: e, reason: collision with root package name */
    public br f116956e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b8n;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String username;
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n2 n2Var = (n2) zVar.a((AppCompatActivity) context).e(n2.class);
        if (n2Var == null || (username = n2Var.getUsername()) == null) {
            username = "";
        }
        this.f116955d = new vq(true, username);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) activity;
        View rootView = getRootView();
        vq vqVar = this.f116955d;
        if (vqVar == null) {
            kotlin.jvm.internal.o.o("selectPresenter");
            throw null;
        }
        br brVar = new br(mMActivity, rootView, vqVar, false, 8, null);
        this.f116956e = brVar;
        vq vqVar2 = this.f116955d;
        if (vqVar2 == null) {
            kotlin.jvm.internal.o.o("selectPresenter");
            throw null;
        }
        vqVar2.f105066h = brVar;
        Pattern pattern = ah0.v.f3296a;
        ah0.v.S(ah0.v.I(e65.u.d(), new sq(vqVar2)), new tq(vqVar2));
        vqVar2.c(false);
        rg0.j1.d().a(6833, vqVar2);
        vqVar2.f105069n.alive();
        br brVar2 = this.f116956e;
        if (brVar2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        View view = brVar2.f100541e;
        View viewFindViewById = view.findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) viewFindViewById;
        brVar2.f100545i = refreshLoadMoreLayout;
        refreshLoadMoreLayout.setLimitTopRequest(((int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f37309zi)) - ((int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36474bu)));
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = brVar2.f100545i;
        if (refreshLoadMoreLayout2 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout2.setRefreshTargetY(((int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36539dj)) - ((int) com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f37309zi)));
        RefreshLoadMoreLayout refreshLoadMoreLayout3 = brVar2.f100545i;
        if (refreshLoadMoreLayout3 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout3.setDamping(1.85f);
        RefreshLoadMoreLayout refreshLoadMoreLayout4 = brVar2.f100545i;
        if (refreshLoadMoreLayout4 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout4.setEnablePullDownHeader(false);
        refreshLoadMoreLayout4.setActionCallback(new xq(brVar2, refreshLoadMoreLayout4));
        boolean z16 = brVar2.f100543g;
        if (!z16) {
            RefreshLoadMoreLayout refreshLoadMoreLayout5 = brVar2.f100545i;
            if (refreshLoadMoreLayout5 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout5.setSuperNestedScroll(true);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout6 = brVar2.f100545i;
        if (refreshLoadMoreLayout6 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout6.setEnablePullDownHeader(false);
        RefreshLoadMoreLayout refreshLoadMoreLayout7 = brVar2.f100545i;
        if (refreshLoadMoreLayout7 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        RecyclerView recyclerView = refreshLoadMoreLayout7.getRecyclerView();
        brVar2.f100544h = recyclerView;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(brVar2.f100540d));
        RecyclerView recyclerView2 = brVar2.f100544h;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView2.setHasFixedSize(true);
        RecyclerView recyclerView3 = brVar2.f100544h;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView3.setItemViewCacheSize(5);
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.FinderSelectContract$SelectViewCallback$initView$2
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == sf2.u4.class.getName().hashCode()) {
                    return new com.tencent.mm.plugin.finder.convert.lt();
                }
                if (type == sf2.v4.class.getName().hashCode()) {
                    return new com.tencent.mm.plugin.finder.convert.ot();
                }
                if (type == sf2.v.class.getName().hashCode()) {
                    return new com.tencent.mm.plugin.finder.convert.nt();
                }
                kotlin.jvm.internal.o.d(null);
                throw new oh5.d();
            }
        }, brVar2.f100542f.f105065g, true);
        brVar2.f100551r = wxRecyclerAdapter;
        wxRecyclerAdapter.E = new yq(brVar2);
        if (z16) {
            c75.n0.O(wxRecyclerAdapter, new sf2.u4(R.string.cjk), false, 2, null);
        }
        RecyclerView recyclerView4 = brVar2.f100544h;
        if (recyclerView4 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView4.setAdapter(brVar2.f100551r);
        WxRecyclerAdapter wxRecyclerAdapter2 = brVar2.f100551r;
        if (wxRecyclerAdapter2 != null) {
            wxRecyclerAdapter2.f20416o = new zq(brVar2);
        }
        View viewFindViewById2 = view.findViewById(R.id.oai);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        brVar2.f100546m = (ProgressBar) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.oav);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        brVar2.f100547n = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.l9h);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        brVar2.f100548o = (FrameLayout) viewFindViewById4;
        TextView textView = brVar2.f100547n;
        if (textView == null) {
            kotlin.jvm.internal.o.o("retryTextView");
            throw null;
        }
        textView.setOnClickListener(new ar(brVar2));
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        long j16 = kotlin.jvm.internal.o.b(username, np2.c.e(getContext())) ? 1L : 0L;
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        jz jzVar = context2 instanceof MMFragmentActivity ? (jz) zVar.a((AppCompatActivity) context2).a(jz.class) : null;
        f3Var.Qe(j16, "1", 3L, "", jzVar != null ? jzVar.J3() : null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        vq vqVar = this.f116955d;
        if (vqVar != null) {
            vqVar.onDetach();
        } else {
            kotlin.jvm.internal.o.o("selectPresenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileActivityUIC", "onResume", null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
        super.onUserVisibleFocused();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileActivityUIC", "onUserVisibleFocused", null);
        br brVar = this.f116956e;
        if (brVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        com.tencent.mm.sdk.platformtools.m2.j(br.f100539s, "onUserVisibleFocused : " + brVar.f100550q, null);
        LinkedList linkedList = brVar.f100550q;
        if (linkedList != null) {
            brVar.a(linkedList);
        }
    }
}
