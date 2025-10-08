package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlinx.coroutines.internal.i0;

/* loaded from: classes12.dex */
public final class q extends i0 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f293322e;

    public q(long j16, q qVar, int i16) {
        super(j16, qVar, i16);
        this.f293322e = new AtomicReferenceArray(p.f293321f);
    }

    @Override // kotlinx.coroutines.internal.i0
    public int f() {
        return p.f293321f;
    }

    public String toString() {
        return "SemaphoreSegment[id=" + this.f293150c + ", hashCode=" + hashCode() + ']';
    }
}
