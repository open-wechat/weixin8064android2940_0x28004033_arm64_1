package com.tencent.mm.plugin.finder.ui.at;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.c0;
import r53.i3;
import rg0.j1;
import zk5.k0;

/* loaded from: classes.dex */
public final class t implements es2.x {

    /* renamed from: d, reason: collision with root package name */
    public final qb3.c f121243d;

    /* renamed from: e, reason: collision with root package name */
    public final k0 f121244e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderAtSomeoneSearchDataSource f121245f;

    public t(FinderAtSomeoneSearchDataSource finderAtSomeoneSearchDataSource, qb3.c request, k0 channel) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(channel, "channel");
        this.f121245f = finderAtSomeoneSearchDataSource;
        this.f121243d = request;
        this.f121244e = channel;
    }

    @Override // es2.x
    public void H0(fs2.u uVar) {
        int i16;
        if (uVar != null) {
            if ((kotlin.jvm.internal.o.b(uVar.f233127b, this.f121245f.f121209e) ? uVar : null) != null) {
                int i17 = uVar.f233128c;
                k0 k0Var = this.f121244e;
                if (i17 != 0) {
                    zk5.s.a(k0Var, null, 1, null);
                    return;
                }
                qb3.d dVar = new qb3.d(this.f121243d);
                ArrayList arrayList = new ArrayList();
                List resultList = uVar.f233130e;
                kotlin.jvm.internal.o.f(resultList, "resultList");
                Iterator it = resultList.iterator();
                while (true) {
                    i16 = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    fs2.w wVar = (fs2.w) it.next();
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
                        fs2.w wVar2 = (fs2.w) obj;
                        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(wVar2.f233145e, true);
                        kotlin.jvm.internal.o.d(d3VarN);
                        s sVar = new s(i16, d3VarN, 2);
                        sVar.f121236g = wVar2;
                        sVar.f121237h = uVar.f233129d;
                        arrayList2.add(sVar);
                        i16 = i18;
                    }
                } else {
                    s sVar2 = new s(0, new d3(), 4);
                    sVar2.f121236g = null;
                    sVar2.f121237h = uVar.f233129d;
                    arrayList2.add(sVar2);
                }
                k0Var.g(dVar);
            }
        }
    }
}
