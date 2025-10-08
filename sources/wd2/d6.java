package wd2;

import android.util.Base64;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import qb2.nc;
import wq4.gz1;
import wq4.v61;
import x52.nl;

/* loaded from: classes3.dex */
public final class d6 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final String f390835d;

    /* renamed from: e, reason: collision with root package name */
    public gz1 f390836e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f390837f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f390838g;

    /* renamed from: h, reason: collision with root package name */
    public v52.r2 f390839h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f390840i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f390841m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f390835d = "FinderLiveVisitorLoadDataUIC@" + hashCode() + '}';
        this.f390840i = oh5.h.a(a6.f390797d);
        this.f390841m = oh5.h.a(c6.f390824d);
    }

    public final void B3(g32.n5 netScene) {
        kotlin.jvm.internal.o.g(netScene, "netScene");
        gz1 gz1Var = this.f390836e;
        com.tencent.mm.protobuf.g gVar = this.f390837f;
        if (gz1Var == null || gVar == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f390835d, "fillRelatedCgi pullType:" + gz1Var.getInteger(1) + ", liveCookies:" + Base64.encodeToString(gVar.g(), 0), null);
        netScene.R().set(25, gVar);
        this.f390836e = null;
        this.f390837f = null;
    }

    public final int C3() {
        return ((Number) ((oh5.n) this.f390840i).getValue()).intValue();
    }

    public final void D3(v61 v61Var) {
        v52.r2 r2Var;
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        if (C3() == 1 && this.f390838g) {
            this.f390836e = v61Var != null ? (gz1) v61Var.getCustom(58) : null;
            this.f390837f = v61Var != null ? v61Var.getByteString(1) : null;
            nl nlVar = nl.f420402a;
            int iIntValue = ((Number) ((o32.g) ((oh5.n) nl.f420452g1).getValue()).p()).intValue();
            String str = this.f390835d;
            int itemCount = 0;
            if (iIntValue == 1) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "FINDER_LIVE_LOAD_DATA_NEW_STRATEGY_BAN_PRELOAD preload_flag 0", null);
                gz1 gz1Var = this.f390836e;
                if (gz1Var != null) {
                    gz1Var.set(0, 0L);
                }
            }
            StringBuilder sb6 = new StringBuilder("onJoinLiveResp preload_flag:");
            gz1 gz1Var2 = this.f390836e;
            sb6.append(gz1Var2 != null ? Long.valueOf(gz1Var2.getLong(0)) : null);
            sb6.append(" pullType:");
            gz1 gz1Var3 = this.f390836e;
            sb6.append(gz1Var3 != null ? Integer.valueOf(gz1Var3.getInteger(1)) : null);
            sb6.append(", liveCookies:");
            com.tencent.mm.protobuf.g gVar = this.f390837f;
            sb6.append(Base64.encodeToString(gVar != null ? gVar.g() : null, 0));
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            this.f390838g = false;
            gz1 gz1Var4 = this.f390836e;
            boolean z16 = ah0.v.z(gz1Var4 != null ? gz1Var4.getLong(0) : 0L, 1L);
            v52.r2 r2Var2 = this.f390839h;
            boolean z17 = r2Var2 != null ? r2Var2.f378629g : false;
            StringBuilder sb7 = new StringBuilder("checkCanAutoPreload ");
            sb7.append(z16);
            sb7.append(", ");
            sb7.append(!z17);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
            if (!(z16 && !z17) || (r2Var = this.f390839h) == null) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePresenter", "preloadFirstPageData", null);
            xd2.n nVar = nc.D;
            int iD = nVar != null ? nVar.d() : 0;
            v52.u1 u1Var = r2Var.f378627e;
            if (u1Var != null && (refreshLoadMoreLayout = ((FinderLiveViewCallback) u1Var).f105642d) != null && (recyclerView = refreshLoadMoreLayout.getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                itemCount = adapter.getItemCount();
            }
            r2Var.s(iD, itemCount, nc.E);
        }
    }
}
