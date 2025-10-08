package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class r2 extends al5.d {

    /* renamed from: a */
    public long f293031a = -1;

    /* renamed from: b */
    public Continuation f293032b;

    @Override // al5.d
    public boolean a(Object obj) {
        p2 p2Var = (p2) obj;
        if (this.f293031a >= 0) {
            return false;
        }
        long j16 = p2Var.f293017o;
        if (j16 < p2Var.f293018p) {
            p2Var.f293018p = j16;
        }
        this.f293031a = j16;
        return true;
    }

    @Override // al5.d
    public Continuation[] b(Object obj) {
        long j16 = this.f293031a;
        this.f293031a = -1L;
        this.f293032b = null;
        return ((p2) obj).u(j16);
    }
}
