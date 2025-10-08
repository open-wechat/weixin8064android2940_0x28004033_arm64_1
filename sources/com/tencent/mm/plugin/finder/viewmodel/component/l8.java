package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.view.refresh.FinderProfileLoaderMoreFooter;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class l8 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public FinderRefreshLayout f126995d;

    /* renamed from: e, reason: collision with root package name */
    public WxRecyclerView f126996e;

    /* renamed from: f, reason: collision with root package name */
    public WxRecyclerAdapter f126997f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f126998g;

    /* renamed from: h, reason: collision with root package name */
    public o55.r f126999h;

    /* renamed from: i, reason: collision with root package name */
    public volatile com.tencent.mm.protobuf.g f127000i;

    /* renamed from: m, reason: collision with root package name */
    public int f127001m;

    /* renamed from: n, reason: collision with root package name */
    public final String f127002n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126998g = new ArrayList();
        this.f127002n = "Finder.FinderContinueWatchUIC";
    }

    public final void B3() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ma5.g gVarJ = new g32.j0(((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3().getInteger(5), this.f127000i).j();
        gVarJ.I(getActivity());
        ah0.v.S(gVarJ, new k8(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.e2r;
    }

    public final WxRecyclerView getRecyclerView() {
        WxRecyclerView wxRecyclerView = this.f126996e;
        if (wxRecyclerView != null) {
            return wxRecyclerView;
        }
        kotlin.jvm.internal.o.o("recyclerView");
        throw null;
    }

    public final FinderRefreshLayout getRlLayout() {
        FinderRefreshLayout finderRefreshLayout = this.f126995d;
        if (finderRefreshLayout != null) {
            return finderRefreshLayout;
        }
        kotlin.jvm.internal.o.o("rlLayout");
        throw null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        List listT0;
        this.f126999h = new o55.r(getContext());
        this.f127001m = getIntent().getIntExtra("key_continue_flag", 0);
        this.f126998g.clear();
        ArrayList arrayList = this.f126998g;
        String stringExtra = getIntent().getStringExtra("key_continue_prompt");
        if (stringExtra == null) {
            stringExtra = "";
        }
        arrayList.add(new h8(stringExtra));
        ArrayList arrayList2 = this.f126998g;
        synchronized (cl2.r.f24726a) {
            listT0 = ph5.n0.T0(cl2.r.f24727b);
        }
        arrayList2.addAll(listT0);
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_continue_lastbuf");
        if (byteArrayExtra != null) {
            this.f127000i = new com.tencent.mm.protobuf.g(byteArrayExtra, 0, byteArrayExtra.length);
        }
        View viewFindViewById = getRootView().findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f126995d = (FinderRefreshLayout) viewFindViewById;
        FinderProfileLoaderMoreFooter finderProfileLoaderMoreFooter = new FinderProfileLoaderMoreFooter(getContext(), null);
        finderProfileLoaderMoreFooter.j(R.layout.bsd);
        getRlLayout().D(finderProfileLoaderMoreFooter);
        View viewFindViewById2 = getRootView().findViewById(R.id.lqa);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f126996e = (WxRecyclerView) viewFindViewById2;
        getRecyclerView().setHasFixedSize(true);
        getRecyclerView().setItemViewCacheSize(4);
        androidx.recyclerview.widget.k2 itemAnimator = getRecyclerView().getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.f7812f = 0L;
        }
        getRecyclerView().setLayoutManager(new FinderLinearLayoutManager(getContext()));
        WxRecyclerView recyclerView = getRecyclerView();
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderContinueWatchUIC$getAdapter$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == sf2.j0.class.getName().hashCode()) {
                    return new g8(this.this$0);
                }
                if (type == h8.class.getName().hashCode()) {
                    return new i8();
                }
                j42.k.a(this.this$0.f127002n, type);
                return new com.tencent.mm.plugin.finder.convert.l2();
            }
        }, this.f126998g, false);
        this.f126997f = wxRecyclerAdapter;
        recyclerView.setAdapter(wxRecyclerAdapter);
        getRlLayout().setOnSimpleAction(new j8(this));
        if (this.f127001m == 1) {
            B3();
        } else {
            getRlLayout().E(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f126998g = new ArrayList();
        this.f127002n = "Finder.FinderContinueWatchUIC";
    }
}
