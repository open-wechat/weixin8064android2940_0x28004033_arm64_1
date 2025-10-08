package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.ui.widget.MMProcessBar;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class ea extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s65.q3 f100786d;

    /* renamed from: e */
    public final /* synthetic */ la f100787e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ea(s65.q3 q3Var, la laVar) {
        super(0);
        this.f100786d = q3Var;
        this.f100787e = laVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        s65.q3 q3Var;
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        View f200111x;
        MMProcessBar mMProcessBar;
        RefreshLoadMoreLayout refreshLoadMoreLayout2;
        RefreshLoadMoreLayout refreshLoadMoreLayout3;
        RecyclerView recyclerView;
        s65.q3 q3Var2 = this.f100786d;
        if (q3Var2 == null) {
            q3Var = new s65.q3(0);
            q3Var.f352590c = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.erb);
        } else {
            q3Var = q3Var2;
        }
        la laVar = this.f100787e;
        j1 j1Var = laVar.f103192f;
        androidx.recyclerview.widget.c2 adapter = (j1Var == null || (recyclerView = j1Var.getRecyclerView()) == null) ? null : recyclerView.getAdapter();
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        boolean z16 = (wxRecyclerAdapter != null ? wxRecyclerAdapter.v() : 0) <= 0;
        com.tencent.mm.sdk.platformtools.m2.j("FinderFollowFeedUIContract.Presenter", "[checkEmptyHeader] isEmpty=" + z16 + " reason=" + q3Var, null);
        if (q3Var2 != null) {
            if (((Number) ((o32.g) ((oh5.n) a20.Sa).getValue()).p()).intValue() == 1) {
                j1 j1Var2 = laVar.f103192f;
                RefreshLoadMoreLayout refreshLoadMoreLayout4 = j1Var2 != null ? j1Var2.f101166n : null;
                if (refreshLoadMoreLayout4 != null) {
                    refreshLoadMoreLayout4.setEnableLoadMore(false);
                }
            }
            if (q3Var2.f352593f) {
                j1 j1Var3 = laVar.f103192f;
                if ((j1Var3 == null || (refreshLoadMoreLayout3 = j1Var3.f101166n) == null || refreshLoadMoreLayout3.getEnableLoadMore()) ? false : true) {
                    j1 j1Var4 = laVar.f103192f;
                    RefreshLoadMoreLayout refreshLoadMoreLayout5 = j1Var4 != null ? j1Var4.f101166n : null;
                    if (refreshLoadMoreLayout5 != null) {
                        refreshLoadMoreLayout5.setEnableLoadMore(true);
                    }
                    j1 j1Var5 = laVar.f103192f;
                    if (j1Var5 != null && (refreshLoadMoreLayout2 = j1Var5.f101166n) != null) {
                        View viewInflate = com.tencent.mm.ui.ad.b(laVar.f103190d).inflate(R.layout.bk1, (ViewGroup) null);
                        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
                        refreshLoadMoreLayout2.setLoadMoreFooter(viewInflate);
                    }
                    j1 j1Var6 = laVar.f103192f;
                    if (j1Var6 instanceof ua) {
                    }
                    if (j1Var6 != null && (refreshLoadMoreLayout = j1Var6.f101166n) != null && (f200111x = refreshLoadMoreLayout.getF200111x()) != null && (mMProcessBar = (MMProcessBar) f200111x.findViewById(R.id.m6l)) != null) {
                        mMProcessBar.setBackgroundResource(R.drawable.avk);
                    }
                }
            } else {
                j1 j1Var7 = laVar.f103192f;
                RefreshLoadMoreLayout refreshLoadMoreLayout6 = j1Var7 != null ? j1Var7.f101166n : null;
                if (refreshLoadMoreLayout6 != null) {
                    refreshLoadMoreLayout6.setEnableLoadMore(false);
                }
            }
        }
        c75.w wVar = laVar.f101414q;
        if (z16) {
            if (wVar instanceof sf2.q) {
                kotlin.jvm.internal.o.e(wVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FeedHeaderEmptyData");
                String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.erb);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                ((sf2.q) wVar).f355526d = string;
                kotlin.jvm.internal.o.e(wVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FeedHeaderEmptyData");
                ((sf2.q) wVar).f355527e = q3Var.f352589b;
                kotlin.jvm.internal.o.e(wVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FeedHeaderEmptyData");
                ((sf2.q) wVar).f355528f = laVar.f101410m;
            }
            if ((wxRecyclerAdapter == null || wxRecyclerAdapter.S(wVar)) ? false : true) {
                wxRecyclerAdapter.M(wVar, false);
            } else if (q3Var2 != null && wxRecyclerAdapter != null) {
                wxRecyclerAdapter.Z(((sf2.q) wVar).hashCode());
            }
        } else if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.e0(((sf2.q) wVar).hashCode(), false);
        }
        j1 j1Var8 = laVar.f103192f;
        RefreshLoadMoreLayout refreshLoadMoreLayout7 = j1Var8 != null ? j1Var8.f101166n : null;
        if (refreshLoadMoreLayout7 != null) {
            refreshLoadMoreLayout7.setEnableNestedScroll((q3Var.f352589b == -1 && z16) ? false : true);
        }
        return oh5.f0.f319900a;
    }
}
