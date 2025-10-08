package kotlinx.coroutines.selects;

import kotlinx.coroutines.s2;
import oh5.f0;

/* loaded from: classes12.dex */
public final class d extends s2 {

    /* renamed from: h */
    public final /* synthetic */ f f293278h;

    public d(f fVar) {
        this.f293278h = fVar;
    }

    @Override // di5.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        u((Throwable) obj);
        return f0.f319900a;
    }

    @Override // kotlinx.coroutines.f0
    public void u(Throwable th6) {
        f fVar = this.f293278h;
        if (fVar.B()) {
            fVar.A(w().C());
        }
    }
}
