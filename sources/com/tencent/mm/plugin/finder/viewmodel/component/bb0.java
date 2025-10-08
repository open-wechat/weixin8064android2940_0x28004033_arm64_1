package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final class bb0 implements jm3.v {

    /* renamed from: a */
    public final /* synthetic */ ib0 f125854a;

    public bb0(ib0 ib0Var) {
        this.f125854a = ib0Var;
    }

    @Override // jm3.v
    public void onPageSelected(int i16) {
        ib0 ib0Var = this.f125854a;
        int i17 = ib0Var.f126648s;
        if (i17 != i16) {
            WxRecyclerAdapter wxRecyclerAdapter = ib0Var.f126644o;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyItemChanged(i17, Boolean.FALSE);
            }
            WxRecyclerAdapter wxRecyclerAdapter2 = ib0Var.f126644o;
            if (wxRecyclerAdapter2 != null) {
                wxRecyclerAdapter2.notifyItemChanged(i16, Boolean.TRUE);
            }
        }
        ib0Var.f126648s = i16;
    }
}
