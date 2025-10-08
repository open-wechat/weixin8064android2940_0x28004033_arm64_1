package nc2;

import di5.l;
import oh5.f0;
import wq4.kx1;

/* loaded from: classes.dex */
public final class c implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ f f309887a;

    /* renamed from: b */
    public final /* synthetic */ kx1 f309888b;

    /* renamed from: c */
    public final /* synthetic */ l f309889c;

    public c(f fVar, kx1 kx1Var, l lVar) {
        this.f309887a = fVar;
        this.f309888b = kx1Var;
        this.f309889c = lVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        l lVar = this.f309889c;
        f fVar2 = this.f309887a;
        if (i16 == 0 && fVar.f66521b == 0) {
            fVar2.f309897d.remove(this.f309888b);
            if (lVar == null) {
                fVar2.f309896c.postValue(new g(fVar.f66521b, 3, null, this.f309888b, null, null, 48, null));
            } else {
                lVar.invoke(Boolean.TRUE);
            }
            h.a(fVar2, null, 1, null);
        } else if (lVar == null) {
            fVar2.f309896c.postValue(new g(fVar.f66521b, 3, null, null, null, fVar.f66522c, 28, null));
        } else {
            lVar.invoke(Boolean.FALSE);
        }
        return f0.f319900a;
    }
}
