package al5;

import java.util.Arrays;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class b {

    /* renamed from: d */
    public d[] f4181d;

    /* renamed from: e */
    public int f4182e;

    /* renamed from: f */
    public int f4183f;

    /* renamed from: g */
    public s0 f4184g;

    public final d c() {
        d dVarF;
        s0 s0Var;
        synchronized (this) {
            d[] dVarArrG = this.f4181d;
            if (dVarArrG == null) {
                dVarArrG = g(2);
                this.f4181d = dVarArrG;
            } else if (this.f4182e >= dVarArrG.length) {
                Object[] objArrCopyOf = Arrays.copyOf(dVarArrG, dVarArrG.length * 2);
                kotlin.jvm.internal.o.f(objArrCopyOf, "copyOf(this, newSize)");
                this.f4181d = (d[]) objArrCopyOf;
                dVarArrG = (d[]) objArrCopyOf;
            }
            int i16 = this.f4183f;
            do {
                dVarF = dVarArrG[i16];
                if (dVarF == null) {
                    dVarF = f();
                    dVarArrG[i16] = dVarF;
                }
                i16++;
                if (i16 >= dVarArrG.length) {
                    i16 = 0;
                }
            } while (!dVarF.a(this));
            this.f4183f = i16;
            this.f4182e++;
            s0Var = this.f4184g;
        }
        if (s0Var != null) {
            synchronized (s0Var) {
                Object[] objArr = s0Var.f293016n;
                kotlin.jvm.internal.o.d(objArr);
                s0Var.e(Integer.valueOf(((Number) objArr[((int) ((s0Var.f293017o + ((int) ((s0Var.o() + s0Var.f293019q) - s0Var.f293017o))) - 1)) & (objArr.length - 1)]).intValue() + 1));
            }
        }
        return dVarF;
    }

    public abstract d f();

    public abstract d[] g(int i16);

    public final void h(d dVar) {
        s0 s0Var;
        int i16;
        Continuation[] continuationArrB;
        synchronized (this) {
            int i17 = this.f4182e - 1;
            this.f4182e = i17;
            s0Var = this.f4184g;
            if (i17 == 0) {
                this.f4183f = 0;
            }
            continuationArrB = dVar.b(this);
        }
        for (Continuation continuation : continuationArrB) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
            }
        }
        if (s0Var != null) {
            synchronized (s0Var) {
                kotlin.jvm.internal.o.d(s0Var.f293016n);
                s0Var.e(Integer.valueOf(((Number) r9[((int) ((s0Var.f293017o + ((int) ((s0Var.o() + s0Var.f293019q) - s0Var.f293017o))) - 1)) & (r9.length - 1)]).intValue() - 1));
            }
        }
    }
}
