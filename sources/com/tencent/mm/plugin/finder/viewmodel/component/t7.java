package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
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
import java.util.Collections;

/* loaded from: classes9.dex */
public final class t7 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public FinderRefreshLayout f127870d;

    /* renamed from: e, reason: collision with root package name */
    public WxRecyclerView f127871e;

    /* renamed from: f, reason: collision with root package name */
    public FrameLayout f127872f;

    /* renamed from: g, reason: collision with root package name */
    public View f127873g;

    /* renamed from: h, reason: collision with root package name */
    public View f127874h;

    /* renamed from: i, reason: collision with root package name */
    public View f127875i;

    /* renamed from: m, reason: collision with root package name */
    public WxRecyclerAdapter f127876m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f127877n;

    /* renamed from: o, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f127878o;

    /* renamed from: p, reason: collision with root package name */
    public final String f127879p;

    /* renamed from: q, reason: collision with root package name */
    public volatile com.tencent.mm.protobuf.g f127880q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f127881r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127877n = new ArrayList();
        this.f127878o = kotlinx.coroutines.y0.a(((kotlinx.coroutines.b3) kotlinx.coroutines.r3.a(null, 1, null)).plus(kotlinx.coroutines.p1.f293216c));
        this.f127879p = "Finder.FinderCollectionPurchaseListUIC";
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object B3(com.tencent.mm.plugin.finder.viewmodel.component.t7 r8, kotlin.coroutines.Continuation r9) {
        /*
            r8.getClass()
            boolean r0 = r9 instanceof com.tencent.mm.plugin.finder.viewmodel.component.i7
            if (r0 == 0) goto L16
            r0 = r9
            com.tencent.mm.plugin.finder.viewmodel.component.i7 r0 = (com.tencent.mm.plugin.finder.viewmodel.component.i7) r0
            int r1 = r0.f126623f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f126623f = r1
            goto L1b
        L16:
            com.tencent.mm.plugin.finder.viewmodel.component.i7 r0 = new com.tencent.mm.plugin.finder.viewmodel.component.i7
            r0.<init>(r8, r9)
        L1b:
            r5 = r0
            java.lang.Object r9 = r5.f126621d
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f126623f
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L7b
            goto L74
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlin.Result$Companion r9 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L7b
            g32.e1 r1 = new g32.e1     // Catch: java.lang.Throwable -> L7b
            com.tencent.mm.protobuf.g r9 = r8.f127880q     // Catch: java.lang.Throwable -> L7b
            android.app.Activity r8 = r8.getContext()     // Catch: java.lang.Throwable -> L7b
            java.lang.String r3 = "context"
            kotlin.jvm.internal.o.g(r8, r3)     // Catch: java.lang.Throwable -> L7b
            boolean r3 = r8 instanceof com.tencent.mm.ui.MMFragmentActivity     // Catch: java.lang.Throwable -> L7b
            r4 = 0
            if (r3 == 0) goto L5b
            androidx.appcompat.app.AppCompatActivity r8 = (androidx.appcompat.app.AppCompatActivity) r8     // Catch: java.lang.Throwable -> L7b
            d05.z r3 = d05.z.f207384a     // Catch: java.lang.Throwable -> L7b
            d05.v r8 = r3.a(r8)     // Catch: java.lang.Throwable -> L7b
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.jz> r3 = com.tencent.mm.plugin.finder.viewmodel.component.jz.class
            androidx.lifecycle.c1 r8 = r8.a(r3)     // Catch: java.lang.Throwable -> L7b
            com.tencent.mm.plugin.finder.viewmodel.component.jz r8 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r8     // Catch: java.lang.Throwable -> L7b
            goto L5c
        L5b:
            r8 = r4
        L5c:
            if (r8 == 0) goto L62
            wq4.al2 r4 = r8.J3()     // Catch: java.lang.Throwable -> L7b
        L62:
            r1.<init>(r9, r4)     // Catch: java.lang.Throwable -> L7b
            r8 = 0
            r4 = 0
            r6 = 3
            r7 = 0
            r5.f126623f = r2     // Catch: java.lang.Throwable -> L7b
            r2 = r8
            java.lang.Object r9 = ch0.h.a(r1, r2, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L7b
            if (r9 != r0) goto L74
            goto L87
        L74:
            wq4.w31 r9 = (wq4.w31) r9     // Catch: java.lang.Throwable -> L7b
            java.lang.Object r8 = kotlin.Result.m311constructorimpl(r9)     // Catch: java.lang.Throwable -> L7b
            goto L86
        L7b:
            r8 = move-exception
            kotlin.Result$Companion r9 = kotlin.Result.INSTANCE
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m311constructorimpl(r8)
        L86:
            r0 = r8
        L87:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.t7.B3(com.tencent.mm.plugin.finder.viewmodel.component.t7, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List C3(com.tencent.mm.plugin.finder.viewmodel.component.t7 r7, wq4.w31 r8) {
        /*
            r7.getClass()
            r0 = 1
            java.util.LinkedList r8 = r8.getList(r0)
            java.lang.String r1 = "getCollection_info(...)"
            kotlin.jvm.internal.o.f(r8, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r8 = r8.iterator()
        L16:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L7b
            java.lang.Object r2 = r8.next()
            wq4.ag2 r2 = (wq4.ag2) r2
            qi2.m r3 = new qi2.m
            kotlin.jvm.internal.o.d(r2)
            r3.<init>(r2)
            boolean r2 = r3.p()
            r4 = 13
            wq4.ag2 r5 = r3.f337394d
            r6 = 0
            if (r2 == 0) goto L46
            com.tencent.mm.protobuf.f r2 = r5.getCustom(r6)
            wq4.nu0 r2 = (wq4.nu0) r2
            if (r2 == 0) goto L42
            int r2 = r2.getInteger(r4)
            goto L43
        L42:
            r2 = r0
        L43:
            if (r2 != r0) goto L5d
            goto L5c
        L46:
            boolean r2 = r3.q()
            if (r2 == 0) goto L5c
            com.tencent.mm.protobuf.f r2 = r5.getCustom(r0)
            wq4.ew0 r2 = (wq4.ew0) r2
            if (r2 == 0) goto L59
            int r2 = r2.getInteger(r4)
            goto L5a
        L59:
            r2 = r0
        L5a:
            if (r2 != r0) goto L5d
        L5c:
            r6 = r0
        L5d:
            if (r6 == 0) goto L75
            long r2 = r3.m()
            java.lang.String r2 = ah0.v.t(r2)
            java.lang.String r3 = "skip course invalid "
            java.lang.String r2 = r3.concat(r2)
            java.lang.String r3 = r7.f127879p
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r4)
            r3 = r4
        L75:
            if (r3 == 0) goto L16
            r1.add(r3)
            goto L16
        L7b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.t7.C3(com.tencent.mm.plugin.finder.viewmodel.component.t7, wq4.w31):java.util.List");
    }

    public final FrameLayout D3() {
        FrameLayout frameLayout = this.f127872f;
        if (frameLayout != null) {
            return frameLayout;
        }
        kotlin.jvm.internal.o.o("loadingLayout");
        throw null;
    }

    public final View E3() {
        View view = this.f127875i;
        if (view != null) {
            return view;
        }
        kotlin.jvm.internal.o.o("retryView");
        throw null;
    }

    public final void F3() {
        D3().setVisibility(8);
        E3().setOnClickListener(null);
    }

    public final void G3() {
        D3().setVisibility(0);
        View view = this.f127873g;
        if (view == null) {
            kotlin.jvm.internal.o.o("loadingView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderCollectionPurchaseListUIC", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderCollectionPurchaseListUIC", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f127874h;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("nothingView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderCollectionPurchaseListUIC", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderCollectionPurchaseListUIC", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewE3 = E3();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewE3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderCollectionPurchaseListUIC", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewE3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewE3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderCollectionPurchaseListUIC", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final WxRecyclerView getRecyclerView() {
        WxRecyclerView wxRecyclerView = this.f127871e;
        if (wxRecyclerView != null) {
            return wxRecyclerView;
        }
        kotlin.jvm.internal.o.o("recyclerView");
        throw null;
    }

    public final FinderRefreshLayout getRlLayout() {
        FinderRefreshLayout finderRefreshLayout = this.f127870d;
        if (finderRefreshLayout != null) {
            return finderRefreshLayout;
        }
        kotlin.jvm.internal.o.o("rlLayout");
        throw null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        View viewFindViewById = getRootView().findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f127870d = (FinderRefreshLayout) viewFindViewById;
        FinderProfileLoaderMoreFooter finderProfileLoaderMoreFooter = new FinderProfileLoaderMoreFooter(getContext(), null);
        finderProfileLoaderMoreFooter.j(R.layout.bsd);
        getRlLayout().D(finderProfileLoaderMoreFooter);
        View viewFindViewById2 = getRootView().findViewById(R.id.lqa);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f127871e = (WxRecyclerView) viewFindViewById2;
        getRecyclerView().setHasFixedSize(true);
        getRecyclerView().setItemViewCacheSize(4);
        androidx.recyclerview.widget.k2 itemAnimator = getRecyclerView().getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.f7812f = 0L;
        }
        getRecyclerView().setLayoutManager(new FinderLinearLayoutManager(getContext()));
        WxRecyclerView recyclerView = getRecyclerView();
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderCollectionPurchaseListUIC$getAdapter$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == qi2.m.class.hashCode()) {
                    return new qi2.m1();
                }
                j42.k.a(this.this$0.f127879p, type);
                return new com.tencent.mm.plugin.finder.convert.l2();
            }
        }, this.f127877n, false);
        this.f127876m = wxRecyclerAdapter;
        wxRecyclerAdapter.f20416o = new j7(this);
        recyclerView.setAdapter(wxRecyclerAdapter);
        View viewFindViewById3 = getRootView().findViewById(R.id.kxr);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f127872f = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = getRootView().findViewById(R.id.oai);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f127873g = viewFindViewById4;
        View viewFindViewById5 = getRootView().findViewById(R.id.oao);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f127874h = viewFindViewById5;
        View viewFindViewById6 = getRootView().findViewById(R.id.oav);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f127875i = viewFindViewById6;
        F3();
        getRlLayout().setOnSimpleAction(new k7(this));
        G3();
        com.tencent.mm.sdk.platformtools.m2.j(this.f127879p, "requestInit CgiFinderGetTopicFeed", null);
        kotlinx.coroutines.l.d(this.f127878o, null, null, new o7(this, null), 3, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f127877n = new ArrayList();
        this.f127878o = kotlinx.coroutines.y0.a(((kotlinx.coroutines.b3) kotlinx.coroutines.r3.a(null, 1, null)).plus(kotlinx.coroutines.p1.f293216c));
        this.f127879p = "Finder.FinderCollectionPurchaseListUIC";
    }
}
