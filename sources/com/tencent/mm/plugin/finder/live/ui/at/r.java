package com.tencent.mm.plugin.finder.live.ui.at;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import es2.x;
import fs2.u;
import fs2.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.c0;
import r53.i3;
import rg0.j1;
import zk5.k0;

/* loaded from: classes.dex */
public final class r implements x {

    /* renamed from: d, reason: collision with root package name */
    public final qb3.c f109365d;

    /* renamed from: e, reason: collision with root package name */
    public final k0 f109366e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderLiveAtSomeoneSearchDataSource f109367f;

    public r(FinderLiveAtSomeoneSearchDataSource finderLiveAtSomeoneSearchDataSource, qb3.c request, k0 channel) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(channel, "channel");
        this.f109367f = finderLiveAtSomeoneSearchDataSource;
        this.f109365d = request;
        this.f109366e = channel;
    }

    @Override // es2.x
    public void H0(u uVar) {
        int i16;
        if (uVar != null) {
            if ((kotlin.jvm.internal.o.b(uVar.f233127b, this.f109367f.f109346e) ? uVar : null) != null) {
                int i17 = uVar.f233128c;
                k0 k0Var = this.f109366e;
                if (i17 != 0) {
                    zk5.s.a(k0Var, null, 1, null);
                    return;
                }
                qb3.d dVar = new qb3.d(this.f109365d);
                ArrayList arrayList = new ArrayList();
                List resultList = uVar.f233130e;
                kotlin.jvm.internal.o.f(resultList, "resultList");
                Iterator it = resultList.iterator();
                while (true) {
                    i16 = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    w wVar = (w) it.next();
                    if (c0.i(1, 15).contains(Integer.valueOf(wVar.f233143c))) {
                        arrayList.add(wVar);
                    }
                }
                if (!(!arrayList.isEmpty())) {
                    arrayList = null;
                }
                ArrayList arrayList2 = dVar.f335204c;
                if (arrayList != null) {
                    for (Object obj : arrayList) {
                        int i18 = i16 + 1;
                        if (i16 < 0) {
                            c0.p();
                            throw null;
                        }
                        w wVar2 = (w) obj;
                        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(wVar2.f233145e, true);
                        kotlin.jvm.internal.o.d(d3VarN);
                        com.tencent.mm.plugin.finder.ui.at.s sVar = new com.tencent.mm.plugin.finder.ui.at.s(i16, d3VarN, 2);
                        sVar.f121236g = wVar2;
                        sVar.f121237h = uVar.f233129d;
                        arrayList2.add(sVar);
                        i16 = i18;
                    }
                } else {
                    com.tencent.mm.plugin.finder.ui.at.s sVar2 = new com.tencent.mm.plugin.finder.ui.at.s(0, new d3(), 4);
                    sVar2.f121236g = null;
                    sVar2.f121237h = uVar.f233129d;
                    arrayList2.add(sVar2);
                }
                k0Var.g(dVar);
            }
        }
    }
}
