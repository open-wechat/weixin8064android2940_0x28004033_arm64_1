package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.t30;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class qs implements rr {

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f102998d;

    /* renamed from: e, reason: collision with root package name */
    public final qr f102999e;

    /* renamed from: f, reason: collision with root package name */
    public final View f103000f;

    /* renamed from: g, reason: collision with root package name */
    public final t30 f103001g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f103002h;

    public qs(MMActivity baseContext, qr presenter, View parent) {
        kotlin.jvm.internal.o.g(baseContext, "baseContext");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f102998d = baseContext;
        this.f102999e = presenter;
        this.f103000f = parent;
        this.f103001g = new t30(null, null, baseContext, 3, null);
        this.f103002h = oh5.h.a(new ps(this));
    }

    public final RefreshLoadMoreLayout a() {
        Object value = ((oh5.n) this.f103002h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (RefreshLoadMoreLayout) value;
    }

    @Override // com.tencent.mm.plugin.finder.feed.rr
    public RefreshLoadMoreLayout c() {
        return a();
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f102998d;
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
        View view = this.f103000f;
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        final t30 t30Var = this.f103001g;
        t30Var.getClass();
        recyclerView.setLayoutManager(new FinderLinearLayoutManager(context));
        Context context2 = view.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        t30Var.getClass();
        recyclerView.N(new yn2.b(new ColorDrawable(context2.getResources().getColor(R.color.BW_93)), (int) context2.getResources().getDimension(R.dimen.f37232xa)));
        final os osVar = new os(this);
        t30Var.getClass();
        final qr presenter = this.f102999e;
        kotlin.jvm.internal.o.g(presenter, "presenter");
        recyclerView.setAdapter(new ls(data, new c75.s() { // from class: com.tencent.mm.plugin.finder.storage.FinderLbsConfig$getItemConvertFactory$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                c75.r rVar;
                if (type == -5) {
                    return new com.tencent.mm.plugin.finder.convert.ug();
                }
                if (type == 1001) {
                    return new com.tencent.mm.plugin.finder.convert.ln(presenter);
                }
                if (type == 1002) {
                    return new com.tencent.mm.plugin.finder.convert.in();
                }
                di5.l lVar = osVar;
                if (lVar != null && (rVar = (c75.r) lVar.invoke(Integer.valueOf(type))) != null) {
                    return rVar;
                }
                t30Var.getClass();
                j42.k.a("FinderLbsConfig", type);
                return new com.tencent.mm.plugin.finder.convert.l2();
            }
        }));
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemViewCacheSize(4);
        a().setActionCallback(new ks(this));
    }
}
