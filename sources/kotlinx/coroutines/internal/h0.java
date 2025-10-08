package kotlinx.coroutines.internal;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public class h0 extends kotlinx.coroutines.a implements vh5.e {

    /* renamed from: f */
    public final Continuation f293146f;

    public h0(th5.l lVar, Continuation continuation) {
        super(lVar, true, true);
        this.f293146f = continuation;
    }

    @Override // kotlinx.coroutines.b3
    public final boolean R() {
        return true;
    }

    @Override // vh5.e
    public final vh5.e getCallerFrame() {
        Continuation continuation = this.f293146f;
        if (continuation instanceof vh5.e) {
            return (vh5.e) continuation;
        }
        return null;
    }

    @Override // kotlinx.coroutines.b3
    public void r(Object obj) {
        Continuation continuation = this.f293146f;
        i.a(uh5.f.b(continuation), kotlinx.coroutines.h0.a(obj, continuation), null);
    }

    @Override // kotlinx.coroutines.b3
    public void s(Object obj) {
        Continuation continuation = this.f293146f;
        continuation.resumeWith(kotlinx.coroutines.h0.a(obj, continuation));
    }
}
