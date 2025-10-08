package al5;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class r0 implements Continuation, vh5.e {

    /* renamed from: d, reason: collision with root package name */
    public final Continuation f4251d;

    /* renamed from: e, reason: collision with root package name */
    public final th5.l f4252e;

    public r0(Continuation continuation, th5.l lVar) {
        this.f4251d = continuation;
        this.f4252e = lVar;
    }

    @Override // vh5.e
    public vh5.e getCallerFrame() {
        Continuation continuation = this.f4251d;
        if (continuation instanceof vh5.e) {
            return (vh5.e) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public th5.l getContext() {
        return this.f4252e;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        this.f4251d.resumeWith(obj);
    }
}
