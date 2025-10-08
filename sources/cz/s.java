package cz;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.i5;
import gf5.j5;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final e f206973a;

    /* renamed from: b, reason: collision with root package name */
    public l f206974b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f206975c;

    /* renamed from: d, reason: collision with root package name */
    public de5.c f206976d;

    public s(e db6) {
        kotlin.jvm.internal.o.g(db6, "db");
        this.f206973a = db6;
        this.f206975c = new LinkedHashMap();
    }

    public final List a() {
        Collection collectionValues = ((LinkedHashMap) this.f206975c).values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((k) obj).f206957c == j.f206949d) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void b() {
        List listA = a();
        ArrayList arrayList = (ArrayList) listA;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(listA, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((k) it.next()).f206955a);
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        c(j.f206950e, listA);
        i5 i5Var = new i5();
        i5Var.f240886d = new LinkedList(arrayList2);
        i5Var.f240887e[2] = true;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = i5Var;
        lVar.f66575b = new j5();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/mmec_getusershopinfo";
        lVar.f66577d = 28957;
        m2.j("EcsWeShopInfoUpdater", "EcsGetUserShopInfoReq shopAppIds count: " + arrayList2.size(), null);
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new p(this, listA));
    }

    public final void c(j newStatus, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            kVar.getClass();
            kotlin.jvm.internal.o.g(newStatus, "newStatus");
            kVar.f206957c = newStatus;
            kVar.f206956b = SystemClock.elapsedRealtime();
        }
    }
}
