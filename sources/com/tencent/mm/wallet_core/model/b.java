package com.tencent.mm.wallet_core.model;

import java.util.ArrayList;
import wq4.yf5;

/* loaded from: classes10.dex */
public class b implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ e f200498a;

    public b(e eVar) {
        this.f200498a = eVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        e eVar = this.f200498a;
        eVar.f200527b = false;
        ArrayList arrayList = (ArrayList) eVar.f200526a;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                eVar.f200530e.setValue((yf5) fVar.f66523d);
                return null;
            }
            d dVar = (d) arrayList.get(size);
            dVar.b((yf5) fVar.f66523d, fVar.f66521b, fVar.f66520a);
            arrayList.remove(dVar);
        }
    }
}
