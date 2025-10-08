package com.tencent.mm.vending.base;

import java.util.HashMap;

/* loaded from: classes4.dex */
public class f extends z55.d {
    public f(Vending vending, f65.d dVar) {
        super(dVar);
    }

    @Override // z55.d
    public void y(Object obj, h65.j jVar) {
        Object objA = jVar.a(0);
        y55.b bVar = (y55.b) ((q) obj);
        bVar.getClass();
        Class cls = (Class) objA;
        y55.f fVar = bVar.f430107a;
        z55.d dVar = (z55.d) ((HashMap) fVar.f430115n).get(cls);
        if (dVar != null) {
            h65.a aVarB = h65.j.b(fVar.f430112h.get(cls));
            synchronized (dVar) {
                dVar.x(aVarB);
            }
        }
    }
}
