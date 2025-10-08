package com.tencent.mm.plugin.appbrand.appusage;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.pointers.PInt;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes8.dex */
public final class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v f72167d;

    /* renamed from: e */
    public final /* synthetic */ List f72168e;

    /* renamed from: f */
    public final /* synthetic */ boolean f72169f;

    /* renamed from: g */
    public final /* synthetic */ r f72170g;

    public u(v vVar, List list, boolean z16, r rVar) {
        this.f72167d = vVar;
        this.f72168e = list;
        this.f72169f = z16;
        this.f72170g = rVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        LinkedList linkedList;
        List listNg = this.f72167d.Ng(Integer.MAX_VALUE, x5.DESC);
        if (listNg == null) {
            listNg = ph5.p0.f327427d;
        }
        List list = this.f72168e;
        boolean z16 = this.f72169f;
        v vVar = this.f72167d;
        r rVar = this.f72170g;
        StringBuilder sb6 = new StringBuilder("[collection] reorderWithCallback, before calculateDiff oldList.size=");
        sb6.append(listNg.size());
        sb6.append(" reorderList.size= ");
        kotlin.jvm.internal.o.d(list);
        sb6.append(list.size());
        sb6.append(' ');
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCollectionStorageExport[collection]", sb6.toString(), null);
        if (z16 && listNg.size() != list.size()) {
            if (rVar != null) {
                rVar.c();
                return;
            }
            return;
        }
        androidx.recyclerview.widget.c0 c0VarA = androidx.recyclerview.widget.h0.a(new o3(listNg, list), true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCollectionStorageExport[collection]", "[collection] reorderWithCallback, after calculateDiff oldList.size=" + listNg.size() + " reorderList.size= " + list.size() + ' ', null);
        l lVar = (l) bv4.n0.c(l.class);
        List listQ0 = ph5.n0.Q0(listNg);
        List listQ02 = ph5.n0.Q0(list);
        lVar.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listQ0);
        PInt pInt = new PInt(0);
        lVar.requireAccountInitialized();
        LinkedList linkedList2 = lVar.f72092d;
        synchronized (linkedList2) {
            try {
                linkedList = linkedList2;
            } catch (Throwable th6) {
                th = th6;
                linkedList = linkedList2;
            }
            try {
                c0VarA.a(new h(pInt, listQ0, listQ02, rVar, lVar, arrayList));
                boolean z17 = pInt.value > 0;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCollectionStorageExport[collection]", "[collection] reorderWithCallback, changed = " + z17, null);
                if (z17) {
                    ((w2) h9.Ma(w2.class)).q0(LocalUsageInfo.class, list, null);
                }
                vVar.f72177d.set(false);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCollectionStorageExport[collection]", "[collection] reorderWithCallback, before run callback", null);
                if (rVar != null) {
                    rVar.c();
                }
            } catch (Throwable th7) {
                th = th7;
                throw th;
            }
        }
    }
}
