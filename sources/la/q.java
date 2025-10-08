package la;

import java.lang.ref.ReferenceQueue;

/* loaded from: classes14.dex */
public final class q implements i {

    /* renamed from: a, reason: collision with root package name */
    public static final q f296955a = new q();

    @Override // la.i
    public h a(m mVar, Object obj, int i16, h hVar) {
        return new r(obj, i16, (r) hVar);
    }

    @Override // la.i
    public p b() {
        return p.f296953d;
    }

    @Override // la.i
    public m c(z zVar, int i16, int i17) {
        return new s(zVar, i16, i17);
    }

    @Override // la.i
    public void d(m mVar, h hVar, Object obj) {
        r rVar = (r) hVar;
        ReferenceQueue referenceQueue = ((s) mVar).f296957n;
        w wVar = rVar.f296956d;
        rVar.f296956d = new x(referenceQueue, obj, rVar);
        wVar.clear();
    }

    @Override // la.i
    public h e(m mVar, h hVar, h hVar2) {
        s sVar = (s) mVar;
        r rVar = (r) hVar;
        r rVar2 = (r) hVar2;
        int i16 = m.f296946m;
        if (rVar.getValue() == null) {
            return null;
        }
        ReferenceQueue referenceQueue = sVar.f296957n;
        r rVar3 = new r(rVar.f296933a, rVar.f296934b, rVar2);
        rVar3.f296956d = rVar.f296956d.a(referenceQueue, rVar3);
        return rVar3;
    }
}
