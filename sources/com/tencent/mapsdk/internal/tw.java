package com.tencent.mapsdk.internal;

import com.tencent.mapsdk.vector.VectorMap;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class tw implements fm {

    /* renamed from: a, reason: collision with root package name */
    private final tr f33673a;

    public tw(tr trVar) {
        this.f33673a = trVar;
    }

    @Override // com.tencent.mapsdk.internal.fm
    public final void b(int i16) {
        tr trVar = this.f33673a;
        if (trVar == null || i16 != gf.f31015c) {
            return;
        }
        int iS = ((VectorMap) trVar.e_).s();
        trVar.X = true;
        trVar.Y = true;
        if (iS <= trVar.W) {
            trVar.Y = false;
        } else if (iS >= trVar.V) {
            trVar.X = false;
        }
        if (!trVar.f33617p.isEmpty()) {
            ga gaVar = new ga();
            gaVar.f30991f = 0;
            gaVar.f30992g = trVar.X;
            gaVar.f30993h = trVar.Y;
            Iterator<fh> it = trVar.f33617p.iterator();
            while (it.hasNext()) {
                it.next().a(gaVar);
            }
        }
        tr trVar2 = this.f33673a;
        if (trVar2.f33617p.isEmpty()) {
            return;
        }
        ga gaVar2 = new ga();
        gaVar2.f30991f = 0;
        gaVar2.f30992g = trVar2.X;
        gaVar2.f30993h = trVar2.Y;
        Iterator<fh> it5 = trVar2.f33617p.iterator();
        while (it5.hasNext()) {
            it5.next().a(gaVar2);
        }
    }
}
