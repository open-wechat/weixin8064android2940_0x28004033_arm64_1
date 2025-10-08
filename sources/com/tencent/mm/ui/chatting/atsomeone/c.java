package com.tencent.mm.ui.chatting.atsomeone;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import es2.x;
import fs2.k;
import fs2.u;
import fs2.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.n0;
import r53.i3;
import rg0.j1;
import zk5.k0;
import zk5.s;

/* loaded from: classes.dex */
public final class c implements x {

    /* renamed from: d, reason: collision with root package name */
    public final qb3.c f186838d;

    /* renamed from: e, reason: collision with root package name */
    public final k0 f186839e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtSomeoneSearchDataSource f186840f;

    public c(AtSomeoneSearchDataSource atSomeoneSearchDataSource, qb3.c request, k0 channel) {
        o.g(request, "request");
        o.g(channel, "channel");
        this.f186840f = atSomeoneSearchDataSource;
        this.f186838d = request;
        this.f186839e = channel;
    }

    @Override // es2.x
    public void H0(u uVar) {
        List list;
        if (uVar != null) {
            if ((o.b(uVar.f233127b, this.f186840f.f186829f) ? uVar : null) != null) {
                int i16 = uVar.f233128c;
                boolean z16 = true;
                k0 k0Var = this.f186839e;
                if (i16 != 0) {
                    s.a(k0Var, null, 1, null);
                    return;
                }
                qb3.d dVar = new qb3.d(this.f186838d);
                List resultList = uVar.f233130e;
                o.f(resultList, "resultList");
                w wVar = (w) n0.Y(resultList, 0);
                if (wVar != null) {
                    wVar.f233162v = uVar.f233129d;
                } else {
                    wVar = null;
                }
                if (wVar != null && (list = wVar.f233154n) != null) {
                    Iterator it = ((ArrayList) list).iterator();
                    int i17 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i18 = i17 + 1;
                        if (i17 < 0) {
                            c0.p();
                            throw null;
                        }
                        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(((k) next).f233084e, z16);
                        ArrayList arrayList = dVar.f335204c;
                        o.d(d3VarN);
                        b bVar = new b(i17, d3VarN, 1, null, 8, null);
                        bVar.f186833g = uVar.f233129d;
                        arrayList.add(bVar);
                        i17 = i18;
                        z16 = true;
                    }
                }
                k0Var.g(dVar);
            }
        }
    }
}
