package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderLbsStaggeredConfig$getItemConvertFactory$1;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.jd0;
import com.tencent.mm.plugin.finder.storage.y30;
import com.tencent.mm.plugin.finder.storage.z30;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class tt implements rr {

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f103254d;

    /* renamed from: e, reason: collision with root package name */
    public final qr f103255e;

    /* renamed from: f, reason: collision with root package name */
    public final View f103256f;

    /* renamed from: g, reason: collision with root package name */
    public final String f103257g;

    /* renamed from: h, reason: collision with root package name */
    public final jd0 f103258h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f103259i;

    public tt(MMActivity baseContext, qr presenter, View parent) {
        kotlin.jvm.internal.o.g(baseContext, "baseContext");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f103254d = baseContext;
        this.f103255e = presenter;
        this.f103256f = parent;
        this.f103257g = "FinderTimelineLbsContract";
        this.f103258h = new z30(baseContext);
        this.f103259i = oh5.h.a(new st(this));
    }

    public final RefreshLoadMoreLayout a() {
        Object value = ((oh5.n) this.f103259i).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (RefreshLoadMoreLayout) value;
    }

    @Override // com.tencent.mm.plugin.finder.feed.rr
    public RefreshLoadMoreLayout c() {
        return a();
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f103254d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.rr
    public RecyclerView getRecyclerView() {
        return a().getRecyclerView();
    }

    @Override // com.tencent.mm.plugin.finder.feed.rr
    public void n(ArrayList data) {
        kotlin.jvm.internal.o.g(data, "data");
        Resources resources = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources();
        a().setLimitTopRequest(((int) resources.getDimension(R.dimen.f37309zi)) - ((int) resources.getDimension(R.dimen.f36474bu)));
        a().setRefreshTargetY(((int) resources.getDimension(R.dimen.f36539dj)) - ((int) resources.getDimension(R.dimen.f37309zi)));
        a().setDamping(1.85f);
        RecyclerView recyclerView = a().getRecyclerView();
        jd0 jd0Var = this.f103258h;
        Context context = this.f103256f.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        recyclerView.setLayoutManager(jd0Var.d(context));
        z30 z30Var = (z30) jd0Var;
        recyclerView.N(new y30());
        MMActivity activity = this.f103254d;
        recyclerView.setRecycledViewPool(jd0Var.e(activity));
        androidx.recyclerview.widget.k2 itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.f7812f = 0L;
        }
        ot otVar = new ot(data, new FinderLbsStaggeredConfig$getItemConvertFactory$1(z30Var, new rt(this)));
        otVar.f20416o = new mt(data, this);
        recyclerView.setAdapter(otVar);
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemViewCacheSize(4);
        a20 a20Var = a20.f118939a;
        ((WxRecyclerView) recyclerView).setFlingSpeedFactor(((Number) ((o32.g) ((oh5.n) a20.T0).getValue()).p()).intValue());
        a().setActionCallback(new nt(this));
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        h42.n nVarM3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) c1VarA).M3(-1);
        if (nVarM3 != null) {
            nVarM3.d(recyclerView);
        }
    }
}
