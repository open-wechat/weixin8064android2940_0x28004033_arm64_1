package com.tencent.mm.plugin.finder.profile.uic;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileDraftLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class h3 extends d6 {

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f116847i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f116848m;

    /* renamed from: n, reason: collision with root package name */
    public FrameLayout f116849n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f116850o;

    /* renamed from: p, reason: collision with root package name */
    public o55.r f116851p;

    /* renamed from: q, reason: collision with root package name */
    public WxRecyclerAdapter f116852q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f116853r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f116854s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f116847i = oh5.h.a(new g3(this));
        this.f116848m = oh5.h.a(new c3(this));
        this.f116850o = oh5.h.a(new b3(this));
        this.f116853r = oh5.h.a(new q2(this));
        this.f116854s = oh5.h.a(new r2(this));
    }

    public final FinderProfileDraftLoader B3() {
        return (FinderProfileDraftLoader) ((oh5.n) this.f116854s).getValue();
    }

    public final RefreshLoadMoreLayout C3() {
        return (RefreshLoadMoreLayout) ((oh5.n) this.f116848m).getValue();
    }

    public final void D3() {
        View f200111x = C3().getF200111x();
        if (f200111x != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(f200111x, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileDraftUIC", "showFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            f200111x.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(f200111x, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileDraftUIC", "showFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            f200111x.setBackgroundColor(f200111x.getResources().getColor(R.color.aaw));
            View viewFindViewById = f200111x.findViewById(R.id.ili);
            if (viewFindViewById != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileDraftUIC", "showFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileDraftUIC", "showFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            TextView textView = (TextView) f200111x.findViewById(R.id.d4d);
            if (textView != null) {
                textView.setText(f200111x.getResources().getString(R.string.ctm));
            }
            View viewFindViewById2 = f200111x.findViewById(R.id.ilg);
            if (viewFindViewById2 == null) {
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileDraftUIC", "showFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileDraftUIC", "showFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b6x;
    }

    @Override // com.tencent.mm.plugin.finder.profile.uic.d6, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Dispatcher.register$default(B3(), (p2) ((oh5.n) this.f116853r).getValue(), false, 2, null);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.l9h);
        this.f116849n = frameLayout;
        if (frameLayout != null) {
            frameLayout.setBackgroundResource(R.drawable.abi);
        }
        FrameLayout frameLayout2 = this.f116849n;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(0);
        }
        this.f116851p = new o55.r(getActivity());
        C3().setSuperNestedScroll(true);
        C3().setEnableRefresh(false);
        C3().setEnableLoadMore(false);
        C3().setActionCallback(new v2(this));
        Fragment fragment = getFragment();
        FinderProfileDraftFragment finderProfileDraftFragment = fragment instanceof FinderProfileDraftFragment ? (FinderProfileDraftFragment) fragment : null;
        final boolean z16 = finderProfileDraftFragment != null ? finderProfileDraftFragment.f116511t : false;
        RefreshLoadMoreLayout refreshLoadMoreLayoutC3 = C3();
        View viewInflate = com.tencent.mm.ui.ad.b(getActivity()).inflate(R.layout.ag7, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayoutC3.setLoadMoreFooter(viewInflate);
        oh5.g gVar = this.f116850o;
        ((RecyclerView) ((oh5.n) gVar).getValue()).setLayoutManager(new LinearLayoutManager(getActivity()));
        this.f116852q = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfileDraftUIC$onCreate$2
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return type == 7 ? new com.tencent.mm.plugin.finder.convert.i() : new com.tencent.mm.plugin.finder.convert.r1(z16);
            }
        }, B3().getDataListJustForAdapter(), true);
        ((RecyclerView) ((oh5.n) gVar).getValue()).setAdapter(this.f116852q);
        WxRecyclerAdapter wxRecyclerAdapter = this.f116852q;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.f20416o = new x2(this, z16);
        }
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.f20415n = new y2(this);
        }
        B3().f101707g = new a3(this);
        B3().requestInit(false);
        B3().requestRefresh();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        B3().unregister((p2) ((oh5.n) this.f116853r).getValue());
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() {
        super.onUserVisibleFocused();
    }
}
