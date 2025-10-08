package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class sz extends WxRecyclerAdapter {
    public sz(FinderSelfContinueWatchUIC$onCreate$2 finderSelfContinueWatchUIC$onCreate$2, ArrayList arrayList) {
        super(finderSelfContinueWatchUIC$onCreate$2, arrayList, false);
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, c75.n0
    public int v() {
        if (super.v() > 5) {
            return 5;
        }
        return super.v();
    }
}
