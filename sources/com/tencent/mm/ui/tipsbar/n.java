package com.tencent.mm.ui.tipsbar;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class n extends WxRecyclerAdapter {
    public final /* synthetic */ ChatTipsBarGroup H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(ChatTipsBarGroup chatTipsBarGroup, c75.s sVar, ArrayList arrayList) {
        super(sVar, arrayList, false);
        this.H = chatTipsBarGroup;
        registerAdapterDataObserver(new m());
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    public int v() {
        int iV = super.v();
        if (this.H.f196699p.f196710a != c.f196707d || iV <= 1) {
            return iV;
        }
        return 1;
    }
}
