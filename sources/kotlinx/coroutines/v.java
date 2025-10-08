package kotlinx.coroutines;

import kotlinx.coroutines.internal.DispatchedContinuation;

/* loaded from: classes12.dex */
public final class v extends s2 {

    /* renamed from: h, reason: collision with root package name */
    public final r f293332h;

    public v(r rVar) {
        this.f293332h = rVar;
    }

    @Override // di5.l
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        u((Throwable) obj);
        return oh5.f0.f319900a;
    }

    @Override // kotlinx.coroutines.f0
    public void u(Throwable th6) {
        b3 b3VarW = w();
        r rVar = this.f293332h;
        Throwable thH = rVar.h(b3VarW);
        if (!rVar.isReusable() ? false : ((DispatchedContinuation) rVar.f293221d).postponeCancellation(thH)) {
            return;
        }
        rVar.d(thH);
        rVar.f();
    }
}
