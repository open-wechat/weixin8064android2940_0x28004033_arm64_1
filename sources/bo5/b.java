package bo5;

import java.util.ArrayList;
import rn5.i;
import un5.j;

/* loaded from: classes14.dex */
public final class b extends c {

    /* renamed from: e, reason: collision with root package name */
    public final g f17256e;

    public b(i iVar, g gVar) {
        super(iVar);
        this.f17256e = gVar;
    }

    @Override // rn5.m
    public void a(Object obj) {
        for (f fVar : ((e) this.f17256e.get()).f17263b) {
            fVar.a(obj);
        }
    }

    @Override // rn5.m
    public void d() {
        g gVar = this.f17256e;
        if (gVar.f17270e) {
            Object obj = j.f374471b;
            for (f fVar : gVar.b(obj)) {
                fVar.b(obj, gVar.f17274i);
            }
        }
    }

    @Override // rn5.m
    public void onError(Throwable th6) {
        g gVar = this.f17256e;
        if (gVar.f17270e) {
            un5.i iVar = new un5.i(th6);
            ArrayList arrayList = null;
            for (f fVar : gVar.b(iVar)) {
                try {
                    fVar.b(iVar, gVar.f17274i);
                } catch (Throwable th7) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th7);
                }
            }
            sn5.f.a(arrayList);
        }
    }
}
