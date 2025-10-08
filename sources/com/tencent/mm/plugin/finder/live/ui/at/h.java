package com.tencent.mm.plugin.finder.live.ui.at;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import es2.x;
import fs2.u;
import fs2.w;
import java.util.ArrayList;
import java.util.List;
import ph5.c0;
import ph5.n0;
import r53.i3;
import rg0.j1;
import zk5.k0;

/* loaded from: classes.dex */
public final class h implements x {

    /* renamed from: d, reason: collision with root package name */
    public final qb3.c f109355d;

    /* renamed from: e, reason: collision with root package name */
    public final k0 f109356e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderLiveAtGroupSearchDataSource f109357f;

    public h(FinderLiveAtGroupSearchDataSource finderLiveAtGroupSearchDataSource, qb3.c request, k0 channel) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(channel, "channel");
        this.f109357f = finderLiveAtGroupSearchDataSource;
        this.f109355d = request;
        this.f109356e = channel;
    }

    @Override // es2.x
    public void H0(u uVar) {
        List list;
        if (uVar != null) {
            if ((kotlin.jvm.internal.o.b(uVar.f233127b, this.f109357f.f109344f) ? uVar : null) != null) {
                int i16 = uVar.f233128c;
                k0 k0Var = this.f109356e;
                if (i16 != 0) {
                    zk5.s.a(k0Var, null, 1, null);
                    return;
                }
                qb3.d dVar = new qb3.d(this.f109355d);
                List resultList = uVar.f233130e;
                kotlin.jvm.internal.o.f(resultList, "resultList");
                int i17 = 0;
                w wVar = (w) n0.Y(resultList, 0);
                if (wVar != null) {
                    wVar.f233162v = uVar.f233129d;
                } else {
                    wVar = null;
                }
                if (wVar != null && (list = wVar.f233154n) != null) {
                    for (Object obj : list) {
                        int i18 = i17 + 1;
                        if (i17 < 0) {
                            c0.p();
                            throw null;
                        }
                        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(((fs2.k) obj).f233084e, true);
                        ArrayList arrayList = dVar.f335204c;
                        kotlin.jvm.internal.o.d(d3VarN);
                        com.tencent.mm.plugin.finder.ui.at.s sVar = new com.tencent.mm.plugin.finder.ui.at.s(i17, d3VarN, 2);
                        sVar.f121237h = uVar.f233129d;
                        arrayList.add(sVar);
                        i17 = i18;
                    }
                }
                k0Var.g(dVar);
            }
        }
    }
}
