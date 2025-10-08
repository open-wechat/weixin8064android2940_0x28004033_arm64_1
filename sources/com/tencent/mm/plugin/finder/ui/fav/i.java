package com.tencent.mm.plugin.finder.ui.fav;

import androidx.recyclerview.widget.c2;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import java.util.List;

/* loaded from: classes2.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ o f121496d;

    /* renamed from: e */
    public final /* synthetic */ FinderGlobalFavLoader f121497e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(o oVar, FinderGlobalFavLoader finderGlobalFavLoader) {
        super(1);
        this.f121496d = oVar;
        this.f121497e = finderGlobalFavLoader;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse resp = (IResponse) obj;
        kotlin.jvm.internal.o.g(resp, "resp");
        int size = this.f121497e.getDataList().size();
        List incrementList = resp.getIncrementList();
        o oVar = this.f121496d;
        if (incrementList != null) {
            oVar.c().addAll(incrementList);
            c2 adapter = oVar.e().d().getAdapter();
            if (adapter != null) {
                adapter.notifyItemRangeInserted(size, incrementList.size());
            }
        }
        oVar.e().e().E(!resp.getHasMore());
        oVar.e().f();
        if (oVar.c().isEmpty()) {
            oVar.e().k();
        }
        return oh5.f0.f319900a;
    }
}
