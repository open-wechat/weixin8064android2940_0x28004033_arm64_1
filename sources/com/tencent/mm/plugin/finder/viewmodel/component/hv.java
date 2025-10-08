package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class hv extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ u70 f126591d;

    /* renamed from: e */
    public final /* synthetic */ kv f126592e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hv(u70 u70Var, kv kvVar) {
        super(0);
        this.f126591d = u70Var;
        this.f126592e = kvVar;
    }

    @Override // di5.a
    public Object invoke() {
        DataBuffer<T> dataListJustForAdapter;
        int iC3;
        try {
            FinderTimelineFeedLoader finderTimelineFeedLoaderD3 = this.f126591d.D3();
            if (finderTimelineFeedLoaderD3 != null && (dataListJustForAdapter = finderTimelineFeedLoaderD3.getDataListJustForAdapter()) != 0 && (iC3 = this.f126591d.C3()) >= 0 && iC3 < dataListJustForAdapter.size()) {
                long itemId = ((sf2.j5) dataListJustForAdapter.get(iC3)).getItemId();
                kv kvVar = this.f126592e;
                if (itemId == kvVar.f126943q) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPopupUIC", "remove feed fail,feed " + ah0.v.t(this.f126592e.f126943q) + " is playing!", null);
                } else {
                    u70 u70Var = this.f126591d;
                    synchronized (dataListJustForAdapter) {
                        Iterator it = dataListJustForAdapter.iterator();
                        int i16 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i16 = -1;
                                break;
                            }
                            if (((sf2.j5) it.next()).getItemId() == kvVar.f126943q) {
                                break;
                            }
                            i16++;
                        }
                        if (i16 >= 0) {
                            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPopupUIC", "tabType:" + kvVar.f126942p + " remove feed " + ah0.v.t(kvVar.f126943q) + ",pos:" + i16 + '!', null);
                            kvVar.J3(0L);
                            kvVar.f126942p = -1;
                            dataListJustForAdapter.remove(i16);
                            com.tencent.mm.plugin.finder.feed.or orVar = u70Var.f127987e;
                            RefreshLoadMoreLayout refreshLoadMoreLayoutG = orVar != null ? ((com.tencent.mm.plugin.finder.feed.gz) orVar).g() : null;
                            if (refreshLoadMoreLayoutG != null) {
                                refreshLoadMoreLayoutG.onItemRangeRemoved(i16, 1);
                            }
                        }
                    }
                }
            }
        } catch (Exception e16) {
            j42.c.a(e16, "Finder.FinderPopupUIC");
        }
        return oh5.f0.f319900a;
    }
}
