package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes.dex */
public final class a00 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c00 f125686d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a00(c00 c00Var) {
        super(1);
        this.f125686d = c00Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            c00 c00Var = this.f125686d;
            c00Var.f125917g.clear();
            WxRecyclerAdapter wxRecyclerAdapter = c00Var.f125918h;
            if (wxRecyclerAdapter == null) {
                kotlin.jvm.internal.o.o("continueWatchAdapter");
                throw null;
            }
            wxRecyclerAdapter.notifyDataSetChanged();
            c00Var.B3();
        }
        return oh5.f0.f319900a;
    }
}
