package com.tencent.mm.plugin.finder.activity.poi.ui;

import androidx.recyclerview.widget.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import wq4.v71;

/* loaded from: classes10.dex */
public final class a1 implements k22.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderPoiNormalLbsListUI f96134a;

    public a1(FinderPoiNormalLbsListUI finderPoiNormalLbsListUI) {
        this.f96134a = finderPoiNormalLbsListUI;
    }

    @Override // k22.s
    public void a(String str, boolean z16) {
        c2 adapter;
        StringBuilder sb6 = new StringBuilder("[onRequest] keyWord:");
        FinderPoiNormalLbsListUI finderPoiNormalLbsListUI = this.f96134a;
        sb6.append(finderPoiNormalLbsListUI.f96129x);
        sb6.append(" input:");
        sb6.append(str);
        m2.j("Finder.FinderPoiLbsListNewUI", sb6.toString(), null);
        finderPoiNormalLbsListUI.f96122q = z16;
        boolean z17 = str == null || str.length() == 0;
        f0 f0Var = finderPoiNormalLbsListUI.f96121J;
        if (!z17) {
            if (kotlin.jvm.internal.o.b(str, finderPoiNormalLbsListUI.f96129x)) {
                return;
            }
            finderPoiNormalLbsListUI.f96129x = str.toString();
            l22.e eVar = (l22.e) ph5.n0.X(f0Var.f96147b);
            v71 v71Var = eVar != null ? eVar.f295304d : null;
            if (v71Var != null) {
                v71Var.set(1, finderPoiNormalLbsListUI.f96129x);
            }
            e0 e0Var = z16 ? f0Var.f96149d : f0Var.f96148c;
            e0Var.f96143a = null;
            e0Var.f96144b = null;
            FinderPoiNormalLbsListUI.f7(finderPoiNormalLbsListUI, finderPoiNormalLbsListUI.f96129x, z16, false, false, finderPoiNormalLbsListUI.a7(), 0, 44, null);
            return;
        }
        finderPoiNormalLbsListUI.f96129x = "";
        l22.e eVar2 = (l22.e) ph5.n0.X(f0Var.f96147b);
        v71 v71Var2 = eVar2 != null ? eVar2.f295304d : null;
        if (v71Var2 != null) {
            v71Var2.set(1, finderPoiNormalLbsListUI.f96129x);
        }
        WxRecyclerView wxRecyclerView = finderPoiNormalLbsListUI.f96126u;
        if (wxRecyclerView != null) {
            wxRecyclerView.setAdapter(f0Var.f96150e);
        }
        WxRecyclerView wxRecyclerView2 = finderPoiNormalLbsListUI.f96126u;
        if (wxRecyclerView2 == null || (adapter = wxRecyclerView2.getAdapter()) == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }
}
