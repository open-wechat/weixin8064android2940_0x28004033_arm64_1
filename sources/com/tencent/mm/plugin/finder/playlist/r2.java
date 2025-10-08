package com.tencent.mm.plugin.finder.playlist;

import android.app.Activity;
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

/* loaded from: classes14.dex */
public final class r2 extends UIComponent {

    /* renamed from: d */
    public q2 f115512d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b4u;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f115512d = new q2(getContext());
        Activity context = getContext();
        q2 q2Var = this.f115512d;
        if (q2Var == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        t2 t2Var = new t2(context, q2Var);
        q2 q2Var2 = this.f115512d;
        if (q2Var2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        q2Var2.f115503f = q2Var2.f115498a.getIntent().getStringExtra("finder_username");
        q2Var2.f115504g = q2Var2.f115498a.getIntent().getIntExtra("finder_collection_business_type", 0);
        byte[] byteArrayExtra = q2Var2.f115498a.getIntent().getByteArrayExtra("KEY_LAST_BUFFER");
        if (byteArrayExtra != null) {
            q2Var2.f115505h = new com.tencent.mm.protobuf.g(byteArrayExtra, 0, byteArrayExtra.length);
        }
        q2Var2.f115500c = t2Var;
        Activity activity = t2Var.f115548a;
        View viewFindViewById = activity.findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        t2Var.f115550c = (FinderRefreshLayout) viewFindViewById;
        FinderProfileLoaderMoreFooter finderProfileLoaderMoreFooter = new FinderProfileLoaderMoreFooter(activity, null);
        finderProfileLoaderMoreFooter.j(R.layout.bsd);
        t2Var.d().D(finderProfileLoaderMoreFooter);
        View viewFindViewById2 = activity.findViewById(R.id.lqa);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        t2Var.f115551d = (WxRecyclerView) viewFindViewById2;
        t2Var.b().setHasFixedSize(true);
        t2Var.b().setItemViewCacheSize(4);
        androidx.recyclerview.widget.k2 itemAnimator = t2Var.b().getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.f7812f = 0L;
        }
        t2Var.b().setLayoutManager(new FinderLinearLayoutManager(activity));
        WxRecyclerView wxRecyclerViewB = t2Var.b();
        q2 q2Var3 = t2Var.f115549b;
        q2Var3.getClass();
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.playlist.FinderPlayListPresenter$getAdapter$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == e.class.hashCode()) {
                    return new d();
                }
                j42.k.a("Finder.FinderPlayListPresenter", type);
                return new com.tencent.mm.plugin.finder.convert.l2();
            }
        }, q2Var3.f115499b, false);
        q2Var3.f115501d = wxRecyclerAdapter;
        wxRecyclerAdapter.f20416o = new h2(q2Var3);
        wxRecyclerViewB.setAdapter(wxRecyclerAdapter);
        View viewFindViewById3 = activity.findViewById(R.id.kxr);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        t2Var.f115552e = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = activity.findViewById(R.id.oai);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        t2Var.f115553f = viewFindViewById4;
        View viewFindViewById5 = activity.findViewById(R.id.oao);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        t2Var.f115554g = viewFindViewById5;
        View viewFindViewById6 = activity.findViewById(R.id.oav);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        t2Var.f115555h = viewFindViewById6;
        t2 t2Var2 = q2Var2.f115500c;
        if (t2Var2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        t2Var2.d().setOnSimpleAction(new i2(q2Var2));
        t2 t2Var3 = q2Var2.f115500c;
        if (t2Var3 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        t2Var3.e();
        q2Var2.b();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        q2 q2Var = this.f115512d;
        if (q2Var == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        kotlinx.coroutines.y0.d(q2Var.f115502e, q2Var + " onDetach", null, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
    }
}
