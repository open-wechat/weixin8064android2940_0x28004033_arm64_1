package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes3.dex */
public final class o5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ u5 f112684d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(u5 u5Var) {
        super(1);
        this.f112684d = u5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Number) obj).intValue() > 0) {
            WxRecyclerView wxRecyclerView = this.f112684d.f113281y0;
            androidx.recyclerview.widget.c2 adapter = wxRecyclerView != null ? wxRecyclerView.getAdapter() : null;
            od2.l lVar = adapter instanceof od2.l ? (od2.l) adapter : null;
            if (lVar != null) {
                lVar.v(true);
            }
        }
        return oh5.f0.f319900a;
    }
}
