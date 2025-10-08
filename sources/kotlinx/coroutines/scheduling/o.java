package kotlinx.coroutines.scheduling;

import kotlinx.coroutines.o0;

/* loaded from: classes12.dex */
public final class o extends o0 {

    /* renamed from: e, reason: collision with root package name */
    public static final o f293267e = new o();

    @Override // kotlinx.coroutines.o0
    public void t(th5.l lVar, Runnable runnable) {
        e eVar = e.f293255f;
        eVar.f293257e.b(runnable, n.f293266g, false);
    }

    @Override // kotlinx.coroutines.o0
    public void u(th5.l lVar, Runnable runnable) {
        e eVar = e.f293255f;
        eVar.f293257e.b(runnable, n.f293266g, true);
    }
}
