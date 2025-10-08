package kotlinx.coroutines.sync;

import kotlinx.coroutines.r;
import oh5.f0;

/* loaded from: classes12.dex */
public final class f extends g {

    /* renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.q f293295i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ k f293296m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k kVar, Object obj, kotlinx.coroutines.q qVar) {
        super(kVar, obj);
        this.f293296m = kVar;
        this.f293295i = qVar;
    }

    @Override // kotlinx.coroutines.internal.t
    public String toString() {
        return "LockCont[" + this.f293298g + ", " + this.f293295i + "] for " + this.f293296m;
    }

    @Override // kotlinx.coroutines.sync.g
    public void u() {
        r rVar = (r) this.f293295i;
        rVar.g(rVar.resumeMode);
    }

    @Override // kotlinx.coroutines.sync.g
    public boolean w() {
        if (g.f293297h.compareAndSet(this, 0, 1)) {
            return ((r) this.f293295i).v(f0.f319900a, null, new e(this.f293296m, this)) != null;
        }
        return false;
    }
}
