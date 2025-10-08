package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes2.dex */
public final class ss extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s65.q3 f103173d;

    /* renamed from: e */
    public final /* synthetic */ lt f103174e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ss(s65.q3 q3Var, lt ltVar) {
        super(0);
        this.f103173d = q3Var;
        this.f103174e = ltVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        s65.q3 q3Var = this.f103173d;
        if (q3Var == null) {
            q3Var = new s65.q3(0);
            q3Var.f352590c = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.era);
        }
        lt ltVar = this.f103174e;
        RecyclerView recyclerView = ltVar.f().getRecyclerView();
        androidx.recyclerview.widget.c2 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
        boolean z16 = (wxRecyclerAdapter != null ? wxRecyclerAdapter.v() : 0) <= 0;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.TimelineLbsPresenter", "[checkEmptyHeader] isEmpty=" + z16 + " reason=" + q3Var, null);
        boolean z17 = q3Var.f352588a != 2 && q3Var.f352589b == -2;
        sf2.q qVar = ltVar.f101460p;
        if (z16 || z17) {
            if (z17) {
                ltVar.f101456i.getDataList().clear();
                if (wxRecyclerAdapter != null) {
                    wxRecyclerAdapter.notifyDataSetChanged();
                }
                ltVar.f101459o = true;
            }
            RefreshLoadMoreLayout refreshLoadMoreLayoutC = ltVar.f().c();
            if (refreshLoadMoreLayoutC != null) {
                refreshLoadMoreLayoutC.setEnableLoadMore(false);
            }
            String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.era);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            qVar.getClass();
            qVar.f355526d = string;
            qVar.f355527e = q3Var.f352589b;
            qVar.f355528f = 2;
            if ((wxRecyclerAdapter == null || wxRecyclerAdapter.S(qVar)) ? false : true) {
                wxRecyclerAdapter.M(qVar, false);
            } else if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.Z(qVar.hashCode());
            }
        } else if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.e0(qVar.hashCode(), false);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayoutC2 = ltVar.f().c();
        if (refreshLoadMoreLayoutC2 != null) {
            refreshLoadMoreLayoutC2.setEnableNestedScroll((q3Var.f352589b == -1 && z16) ? false : true);
        }
        return oh5.f0.f319900a;
    }
}
