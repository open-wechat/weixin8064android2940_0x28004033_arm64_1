package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.storage.q40;
import com.tencent.mm.plugin.finder.storage.v30;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.dc2;

/* loaded from: classes2.dex */
public final class b3 implements h32.v {

    /* renamed from: a */
    public final /* synthetic */ e3 f101851a;

    /* renamed from: b */
    public final /* synthetic */ FinderLbsLoader f101852b;

    /* renamed from: c */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f101853c;

    /* renamed from: d */
    public final /* synthetic */ pj0.r f101854d;

    public b3(e3 e3Var, FinderLbsLoader finderLbsLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var, pj0.r rVar) {
        this.f101851a = e3Var;
        this.f101852b = finderLbsLoader;
        this.f101853c = n0Var;
        this.f101854d = rVar;
    }

    public void a(z2 response) {
        dc2 dc2Var;
        kotlin.jvm.internal.o.g(response, "response");
        e3 e3Var = this.f101851a;
        com.tencent.mm.sdk.platformtools.m2.j(e3Var.getTAG(), "[call] onFetchDone... pullType=" + response.getPullType(), null);
        if (response.getPullType() != 2) {
            LinkedList linkedList = new LinkedList();
            List incrementList = response.getIncrementList();
            if (incrementList != null) {
                Iterator it = incrementList.iterator();
                while (it.hasNext()) {
                    q40 q40Var = ((sf2.i) it.next()).f355402d;
                    v30 v30Var = q40Var.f120263b;
                    if ((v30Var != null ? v30Var.f120537a : null) != null) {
                        long j16 = q40Var.f120268g;
                        if (v30Var == null || (dc2Var = v30Var.f120537a) == null) {
                            dc2Var = new dc2();
                        }
                        linkedList.add(new cl2.m0(0, j16, 1, dc2Var));
                    }
                }
            }
            if (linkedList.size() > 0) {
                cl2.e0.f24667a.a(9, np2.c.f(this.f101852b.getContextObj()), linkedList);
                com.tencent.mm.protobuf.g lastBuffer = response.getLastBuffer();
                String strL = com.tencent.mm.sdk.platformtools.x8.l(lastBuffer != null ? lastBuffer.g() : null);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_TIMELINE_LBS_SECTION_LASTBUF_STRING_SYNC, strL);
                com.tencent.mm.sdk.platformtools.m2.j(e3Var.getTAG(), "save firstPage and lastBuffer, size:" + linkedList.size() + ", lastBuffer:" + strL, null);
            }
            com.tencent.mm.sdk.platformtools.m2.j(e3Var.getTAG(), "lxl FinderLbsLoader FinderPage size: " + linkedList.size(), null);
        }
        this.f101853c.onFetchDone(response);
        this.f101854d.b(pj0.u.f327774f);
    }
}
