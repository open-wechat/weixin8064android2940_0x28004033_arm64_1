package la;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public final class x extends WeakReference implements w {

    /* renamed from: a, reason: collision with root package name */
    public final h f296959a;

    public x(ReferenceQueue referenceQueue, Object obj, h hVar) {
        super(obj, referenceQueue);
        this.f296959a = hVar;
    }

    @Override // la.w
    public w a(ReferenceQueue referenceQueue, h hVar) {
        return new x(referenceQueue, get(), hVar);
    }

    @Override // la.w
    public h b() {
        return this.f296959a;
    }
}
