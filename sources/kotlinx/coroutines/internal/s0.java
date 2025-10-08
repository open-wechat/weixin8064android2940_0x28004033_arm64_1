package kotlinx.coroutines.internal;

import java.util.Arrays;
import kotlinx.coroutines.y1;

/* loaded from: classes12.dex */
public abstract class s0 {
    private volatile /* synthetic */ int _size = 0;

    /* renamed from: a, reason: collision with root package name */
    public t0[] f293173a;

    public final void a(t0 t0Var) {
        y1 y1Var = (y1) t0Var;
        y1Var.j(this);
        t0[] t0VarArr = this.f293173a;
        if (t0VarArr == null) {
            t0VarArr = new t0[4];
            this.f293173a = t0VarArr;
        } else if (this._size >= t0VarArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(t0VarArr, this._size * 2);
            kotlin.jvm.internal.o.f(objArrCopyOf, "copyOf(this, newSize)");
            t0VarArr = (t0[]) objArrCopyOf;
            this.f293173a = t0VarArr;
        }
        int i16 = this._size;
        this._size = i16 + 1;
        t0VarArr[i16] = y1Var;
        y1Var.f293356e = i16;
        e(i16);
    }

    public final boolean b() {
        return this._size == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlinx.coroutines.internal.t0 c(int r8) {
        /*
            r7 = this;
            kotlinx.coroutines.internal.t0[] r0 = r7.f293173a
            kotlin.jvm.internal.o.d(r0)
            int r1 = r7._size
            r2 = -1
            int r1 = r1 + r2
            r7._size = r1
            int r1 = r7._size
            if (r8 >= r1) goto L72
            int r1 = r7._size
            r7.f(r8, r1)
            int r1 = r8 + (-1)
            int r1 = r1 / 2
            if (r8 <= 0) goto L33
            r3 = r0[r8]
            kotlin.jvm.internal.o.d(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = r0[r1]
            kotlin.jvm.internal.o.d(r4)
            int r3 = r3.compareTo(r4)
            if (r3 >= 0) goto L33
            r7.f(r8, r1)
            r7.e(r1)
            goto L72
        L33:
            int r1 = r8 * 2
            int r1 = r1 + 1
            int r3 = r7._size
            if (r1 < r3) goto L3c
            goto L72
        L3c:
            kotlinx.coroutines.internal.t0[] r3 = r7.f293173a
            kotlin.jvm.internal.o.d(r3)
            int r4 = r1 + 1
            int r5 = r7._size
            if (r4 >= r5) goto L5a
            r5 = r3[r4]
            kotlin.jvm.internal.o.d(r5)
            java.lang.Comparable r5 = (java.lang.Comparable) r5
            r6 = r3[r1]
            kotlin.jvm.internal.o.d(r6)
            int r5 = r5.compareTo(r6)
            if (r5 >= 0) goto L5a
            r1 = r4
        L5a:
            r4 = r3[r8]
            kotlin.jvm.internal.o.d(r4)
            java.lang.Comparable r4 = (java.lang.Comparable) r4
            r3 = r3[r1]
            kotlin.jvm.internal.o.d(r3)
            int r3 = r4.compareTo(r3)
            if (r3 > 0) goto L6d
            goto L72
        L6d:
            r7.f(r8, r1)
            r8 = r1
            goto L33
        L72:
            int r8 = r7._size
            r8 = r0[r8]
            kotlin.jvm.internal.o.d(r8)
            r1 = r8
            kotlinx.coroutines.y1 r1 = (kotlinx.coroutines.y1) r1
            r3 = 0
            r1.j(r3)
            r1.f293356e = r2
            int r1 = r7._size
            r0[r1] = r3
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.s0.c(int):kotlinx.coroutines.internal.t0");
    }

    public final t0 d() {
        t0 t0VarC;
        synchronized (this) {
            t0VarC = this._size > 0 ? c(0) : null;
        }
        return t0VarC;
    }

    public final void e(int i16) {
        while (i16 > 0) {
            t0[] t0VarArr = this.f293173a;
            kotlin.jvm.internal.o.d(t0VarArr);
            int i17 = (i16 - 1) / 2;
            t0 t0Var = t0VarArr[i17];
            kotlin.jvm.internal.o.d(t0Var);
            t0 t0Var2 = t0VarArr[i16];
            kotlin.jvm.internal.o.d(t0Var2);
            if (((Comparable) t0Var).compareTo(t0Var2) <= 0) {
                return;
            }
            f(i16, i17);
            i16 = i17;
        }
    }

    public final void f(int i16, int i17) {
        t0[] t0VarArr = this.f293173a;
        kotlin.jvm.internal.o.d(t0VarArr);
        t0 t0Var = t0VarArr[i17];
        kotlin.jvm.internal.o.d(t0Var);
        t0 t0Var2 = t0VarArr[i16];
        kotlin.jvm.internal.o.d(t0Var2);
        t0VarArr[i16] = t0Var;
        t0VarArr[i17] = t0Var2;
        ((y1) t0Var).f293356e = i16;
        ((y1) t0Var2).f293356e = i17;
    }
}
