package kotlinx.coroutines.internal;

import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class h implements x0 {

    /* renamed from: d, reason: collision with root package name */
    public final th5.l f293145d;

    public h(th5.l lVar) {
        this.f293145d = lVar;
    }

    @Override // kotlinx.coroutines.x0
    public th5.l getCoroutineContext() {
        return this.f293145d;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + this.f293145d + ')';
    }
}
