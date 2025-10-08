package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class av extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s65.q3 f100435d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yx f100436e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av(s65.q3 q3Var, yx yxVar) {
        super(0);
        this.f100435d = q3Var;
        this.f100436e = yxVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        int i16;
        RecyclerView recyclerView;
        s65.q3 q3Var = this.f100435d;
        if (q3Var == null) {
            q3Var = new s65.q3(0);
            q3Var.f352590c = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.erb);
        }
        yx yxVar = this.f100436e;
        or orVar = yxVar.f105318m;
        androidx.recyclerview.widget.c2 adapter = (orVar == null || (recyclerView = ((gz) orVar).getRecyclerView()) == null) ? null : recyclerView.getAdapter();
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        yxVar.X = (wxRecyclerAdapter != null ? wxRecyclerAdapter.v() : 0) <= 0;
        com.tencent.mm.sdk.platformtools.m2.j(yxVar.T, "[checkEmptyHeader] isEmpty=" + yxVar.X + " reason=" + q3Var, null);
        int i17 = yxVar.f105321p;
        boolean z16 = i17 == 35 && ((i16 = q3Var.f352589b) == -3 || i16 == -4);
        boolean z17 = yxVar.X;
        c75.w wVar = yxVar.f105339x0;
        if (z17 || z16) {
            if (z16) {
                yxVar.C.getDataList().clear();
                if (wxRecyclerAdapter != null) {
                    wxRecyclerAdapter.notifyDataSetChanged();
                }
            }
            or orVar2 = yxVar.f105318m;
            RefreshLoadMoreLayout refreshLoadMoreLayoutG = orVar2 != null ? ((gz) orVar2).g() : null;
            if (refreshLoadMoreLayoutG != null) {
                refreshLoadMoreLayoutG.setEnableLoadMore(false);
            }
            if (wVar instanceof sf2.q) {
                kotlin.jvm.internal.o.e(wVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FeedHeaderEmptyData");
                String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.erb);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                ((sf2.q) wVar).f355526d = string;
                kotlin.jvm.internal.o.e(wVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FeedHeaderEmptyData");
                ((sf2.q) wVar).f355527e = q3Var.f352589b;
                kotlin.jvm.internal.o.e(wVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FeedHeaderEmptyData");
                ((sf2.q) wVar).f355528f = i17;
                Object obj = q3Var.f352592e;
                sf2.h5 h5Var = obj instanceof sf2.h5 ? (sf2.h5) obj : null;
                if (h5Var != null) {
                    kotlin.jvm.internal.o.e(wVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.FeedHeaderEmptyData");
                    ((sf2.q) wVar).f355529g = h5Var;
                }
            }
            if ((wxRecyclerAdapter == null || wxRecyclerAdapter.S(wVar)) ? false : true) {
                wxRecyclerAdapter.M(wVar, false);
            } else if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.Z(((sf2.q) wVar).hashCode());
            }
        } else if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.e0(((sf2.q) wVar).hashCode(), false);
        }
        or orVar3 = yxVar.f105318m;
        RefreshLoadMoreLayout refreshLoadMoreLayoutG2 = orVar3 != null ? ((gz) orVar3).g() : null;
        if (refreshLoadMoreLayoutG2 != null) {
            refreshLoadMoreLayoutG2.setEnableNestedScroll((q3Var.f352589b == -1 && yxVar.X) ? false : true);
        }
        return oh5.f0.f319900a;
    }
}
