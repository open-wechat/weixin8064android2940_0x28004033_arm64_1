package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class n2 implements kotlinx.coroutines.r1 {

    /* renamed from: d */
    public final p2 f292980d;

    /* renamed from: e */
    public final long f292981e;

    /* renamed from: f */
    public final Object f292982f;

    /* renamed from: g */
    public final Continuation f292983g;

    public n2(p2 p2Var, long j16, Object obj, Continuation continuation) {
        this.f292980d = p2Var;
        this.f292981e = j16;
        this.f292982f = obj;
        this.f292983g = continuation;
    }

    @Override // kotlinx.coroutines.r1
    public void dispose() {
        p2 p2Var = this.f292980d;
        synchronized (p2Var) {
            if (this.f292981e < p2Var.o()) {
                return;
            }
            Object[] objArr = p2Var.f293016n;
            kotlin.jvm.internal.o.d(objArr);
            int i16 = (int) this.f292981e;
            if (objArr[(objArr.length - 1) & i16] != this) {
                return;
            }
            objArr[i16 & (objArr.length - 1)] = q2.f293025a;
            p2Var.j();
        }
    }
}
