package com.tencent.mm.plugin.wallet_index.ui;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import rg0.j1;

/* loaded from: classes10.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f171096a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f171097b;

    public a(b bVar, boolean z16) {
        this.f171097b = bVar;
        this.f171096a = z16;
    }

    public void a(eg4.f fVar, dg4.d dVar) {
        if (fVar.c() || dVar == null) {
            m2.s("MicroMsg.GoogleWallet", "Failed to query inventory: " + fVar, null);
            return;
        }
        b bVar = this.f171097b;
        c cVar = bVar.f171099a;
        cVar.f171108f = dVar;
        e eVar = cVar.f171105c;
        Map map = dVar.f211208a;
        ArrayList arrayList = new ArrayList(((HashMap) map).keySet());
        ArrayList arrayList2 = (ArrayList) eVar.f171125k;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        ArrayList arrayList3 = new ArrayList(((HashMap) map).values());
        if (arrayList3.size() <= 0) {
            eg4.f fVarA = !this.f171096a ? eg4.f.a(5) : eg4.f.a(0);
            f fVar2 = bVar.f171099a.f171106d;
            if (fVar2 != null) {
                fVar2.a(fVarA, null);
                return;
            }
            return;
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            dg4.e eVar2 = (dg4.e) it.next();
            m2.j("MicroMsg.GoogleWallet", "do NetSceneVerifyPurchase. productId:" + eVar2.f211211c + ",billNo:" + eVar2.f211212d, null);
            j1.i();
            j1.n().f345592b.g(bVar.f171099a.f171105c.a(eVar2, true));
        }
    }
}
