package kotlinx.coroutines.flow;

import java.util.Arrays;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public class p2 extends al5.b implements h2, j, al5.h0 {

    /* renamed from: h, reason: collision with root package name */
    public final int f293013h;

    /* renamed from: i, reason: collision with root package name */
    public final int f293014i;

    /* renamed from: m, reason: collision with root package name */
    public final zk5.u f293015m;

    /* renamed from: n, reason: collision with root package name */
    public Object[] f293016n;

    /* renamed from: o, reason: collision with root package name */
    public long f293017o;

    /* renamed from: p, reason: collision with root package name */
    public long f293018p;

    /* renamed from: q, reason: collision with root package name */
    public int f293019q;

    /* renamed from: r, reason: collision with root package name */
    public int f293020r;

    public p2(int i16, int i17, zk5.u uVar) {
        this.f293013h = i16;
        this.f293014i = i17;
        this.f293015m = uVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a A[Catch: all -> 0x005c, TryCatch #2 {all -> 0x005c, blocks: (B:15:0x0039, B:32:0x0092, B:34:0x009a, B:38:0x00ad, B:39:0x00b0, B:20:0x0058), top: B:50:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v1, types: [al5.b] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object, kotlinx.coroutines.flow.p2] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlinx.coroutines.flow.k] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2, types: [al5.d] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, kotlinx.coroutines.flow.r2] */
    /* JADX WARN: Type inference failed for: r9v9, types: [kotlinx.coroutines.flow.r2] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00be -> B:16:0x003c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object k(kotlinx.coroutines.flow.p2 r8, kotlinx.coroutines.flow.k r9, kotlin.coroutines.Continuation r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 200
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.p2.k(kotlinx.coroutines.flow.p2, kotlinx.coroutines.flow.k, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.flow.j
    public Object a(k kVar, Continuation continuation) {
        return k(this, kVar, continuation);
    }

    @Override // al5.h0
    public j b(th5.l lVar, int i16, zk5.u uVar) {
        return ((i16 == 0 || i16 == -3) && uVar == zk5.u.SUSPEND) ? this : new al5.o(this, lVar, i16, uVar);
    }

    @Override // kotlinx.coroutines.flow.h2
    public void d() {
        synchronized (this) {
            t(o() + this.f293019q, this.f293018p, o() + this.f293019q, o() + this.f293019q + this.f293020r);
        }
    }

    @Override // kotlinx.coroutines.flow.h2
    public boolean e(Object obj) {
        int i16;
        boolean z16;
        Continuation[] continuationArrN = al5.c.f4185a;
        synchronized (this) {
            if (q(obj)) {
                continuationArrN = n(continuationArrN);
                z16 = true;
            } else {
                z16 = false;
            }
        }
        for (Continuation continuation : continuationArrN) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
            }
        }
        return z16;
    }

    @Override // kotlinx.coroutines.flow.h2, kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        Continuation[] continuationArrN;
        n2 n2Var;
        if (e(obj)) {
            return oh5.f0.f319900a;
        }
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        Continuation[] continuationArrN2 = al5.c.f4185a;
        synchronized (this) {
            if (q(obj)) {
                Result.Companion companion = Result.INSTANCE;
                rVar.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
                continuationArrN = n(continuationArrN2);
                n2Var = null;
            } else {
                n2 n2Var2 = new n2(this, this.f293019q + this.f293020r + o(), obj, rVar);
                m(n2Var2);
                this.f293020r++;
                if (this.f293014i == 0) {
                    continuationArrN2 = n(continuationArrN2);
                }
                continuationArrN = continuationArrN2;
                n2Var = n2Var2;
            }
        }
        if (n2Var != null) {
            rVar.l(new kotlinx.coroutines.s1(n2Var));
        }
        for (Continuation continuation2 : continuationArrN) {
            if (continuation2 != null) {
                Result.Companion companion2 = Result.INSTANCE;
                continuation2.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
            }
        }
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        if (objI != aVar) {
            objI = oh5.f0.f319900a;
        }
        return objI == aVar ? objI : oh5.f0.f319900a;
    }

    @Override // al5.b
    public al5.d f() {
        return new r2();
    }

    @Override // al5.b
    public al5.d[] g(int i16) {
        return new r2[i16];
    }

    public final Object i(r2 r2Var, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        synchronized (this) {
            if (r(r2Var) < 0) {
                r2Var.f293032b = rVar;
            } else {
                Result.Companion companion = Result.INSTANCE;
                rVar.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
            }
        }
        Object objI = rVar.i();
        return objI == uh5.a.f373049d ? objI : oh5.f0.f319900a;
    }

    public final void j() {
        if (this.f293014i != 0 || this.f293020r > 1) {
            Object[] objArr = this.f293016n;
            kotlin.jvm.internal.o.d(objArr);
            while (this.f293020r > 0) {
                long jO = o();
                int i16 = this.f293019q;
                int i17 = this.f293020r;
                if (objArr[((int) ((jO + (i16 + i17)) - 1)) & (objArr.length - 1)] != q2.f293025a) {
                    return;
                }
                this.f293020r = i17 - 1;
                objArr[((int) (o() + this.f293019q + this.f293020r)) & (objArr.length - 1)] = null;
            }
        }
    }

    public final void l() {
        al5.d[] dVarArr;
        Object[] objArr = this.f293016n;
        kotlin.jvm.internal.o.d(objArr);
        objArr[((int) o()) & (objArr.length - 1)] = null;
        this.f293019q--;
        long jO = o() + 1;
        if (this.f293017o < jO) {
            this.f293017o = jO;
        }
        if (this.f293018p < jO) {
            if (this.f4182e != 0 && (dVarArr = this.f4181d) != null) {
                for (al5.d dVar : dVarArr) {
                    if (dVar != null) {
                        r2 r2Var = (r2) dVar;
                        long j16 = r2Var.f293031a;
                        if (j16 >= 0 && j16 < jO) {
                            r2Var.f293031a = jO;
                        }
                    }
                }
            }
            this.f293018p = jO;
        }
    }

    public final void m(Object obj) {
        int i16 = this.f293019q + this.f293020r;
        Object[] objArrP = this.f293016n;
        if (objArrP == null) {
            objArrP = p(null, 0, 2);
        } else if (i16 >= objArrP.length) {
            objArrP = p(objArrP, i16, objArrP.length * 2);
        }
        objArrP[((int) (o() + i16)) & (objArrP.length - 1)] = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.lang.Object[]] */
    public final Continuation[] n(Continuation[] continuationArr) {
        al5.d[] dVarArr;
        r2 r2Var;
        Continuation continuation;
        int length = continuationArr.length;
        if (this.f4182e != 0 && (dVarArr = this.f4181d) != null) {
            int length2 = dVarArr.length;
            int i16 = 0;
            continuationArr = continuationArr;
            while (i16 < length2) {
                al5.d dVar = dVarArr[i16];
                if (dVar != null && (continuation = (r2Var = (r2) dVar).f293032b) != null && r(r2Var) >= 0) {
                    int length3 = continuationArr.length;
                    continuationArr = continuationArr;
                    if (length >= length3) {
                        ?? CopyOf = Arrays.copyOf(continuationArr, Math.max(2, continuationArr.length * 2));
                        kotlin.jvm.internal.o.f(CopyOf, "copyOf(this, newSize)");
                        continuationArr = CopyOf;
                    }
                    continuationArr[length] = continuation;
                    r2Var.f293032b = null;
                    length++;
                }
                i16++;
                continuationArr = continuationArr;
            }
        }
        return continuationArr;
    }

    public final long o() {
        return Math.min(this.f293018p, this.f293017o);
    }

    public final Object[] p(Object[] objArr, int i16, int i17) {
        if (!(i17 > 0)) {
            throw new IllegalStateException("Buffer size overflow".toString());
        }
        Object[] objArr2 = new Object[i17];
        this.f293016n = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long jO = o();
        for (int i18 = 0; i18 < i16; i18++) {
            int i19 = (int) (i18 + jO);
            objArr2[i19 & (i17 - 1)] = objArr[(objArr.length - 1) & i19];
        }
        return objArr2;
    }

    public final boolean q(Object obj) {
        int i16 = this.f4182e;
        int i17 = this.f293013h;
        if (i16 == 0) {
            if (i17 != 0) {
                m(obj);
                int i18 = this.f293019q + 1;
                this.f293019q = i18;
                if (i18 > i17) {
                    l();
                }
                this.f293018p = o() + this.f293019q;
            }
            return true;
        }
        int i19 = this.f293019q;
        int i26 = this.f293014i;
        if (i19 >= i26 && this.f293018p <= this.f293017o) {
            int iOrdinal = this.f293015m.ordinal();
            if (iOrdinal == 0) {
                return false;
            }
            if (iOrdinal == 2) {
                return true;
            }
        }
        m(obj);
        int i27 = this.f293019q + 1;
        this.f293019q = i27;
        if (i27 > i26) {
            l();
        }
        long jO = o() + this.f293019q;
        long j16 = this.f293017o;
        if (((int) (jO - j16)) > i17) {
            t(j16 + 1, this.f293018p, o() + this.f293019q, o() + this.f293019q + this.f293020r);
        }
        return true;
    }

    public final long r(r2 r2Var) {
        long j16 = r2Var.f293031a;
        if (j16 < o() + this.f293019q) {
            return j16;
        }
        if (this.f293014i <= 0 && j16 <= o() && this.f293020r != 0) {
            return j16;
        }
        return -1L;
    }

    public final Object s(r2 r2Var) {
        Object obj;
        Continuation[] continuationArrU = al5.c.f4185a;
        synchronized (this) {
            long jR = r(r2Var);
            if (jR < 0) {
                obj = q2.f293025a;
            } else {
                long j16 = r2Var.f293031a;
                Object[] objArr = this.f293016n;
                kotlin.jvm.internal.o.d(objArr);
                Object obj2 = objArr[((int) jR) & (objArr.length - 1)];
                if (obj2 instanceof n2) {
                    obj2 = ((n2) obj2).f292982f;
                }
                r2Var.f293031a = jR + 1;
                Object obj3 = obj2;
                continuationArrU = u(j16);
                obj = obj3;
            }
        }
        for (Continuation continuation : continuationArrU) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
            }
        }
        return obj;
    }

    public final void t(long j16, long j17, long j18, long j19) {
        long jMin = Math.min(j17, j16);
        for (long jO = o(); jO < jMin; jO++) {
            Object[] objArr = this.f293016n;
            kotlin.jvm.internal.o.d(objArr);
            objArr[((int) jO) & (objArr.length - 1)] = null;
        }
        this.f293017o = j16;
        this.f293018p = j17;
        this.f293019q = (int) (j18 - jMin);
        this.f293020r = (int) (j19 - j18);
    }

    public final Continuation[] u(long j16) {
        long j17;
        long j18;
        long j19;
        al5.d[] dVarArr;
        long j26 = this.f293018p;
        Continuation[] continuationArr = al5.c.f4185a;
        if (j16 > j26) {
            return continuationArr;
        }
        long jO = o();
        long j27 = this.f293019q + jO;
        int i16 = this.f293014i;
        if (i16 == 0 && this.f293020r > 0) {
            j27++;
        }
        if (this.f4182e != 0 && (dVarArr = this.f4181d) != null) {
            for (al5.d dVar : dVarArr) {
                if (dVar != null) {
                    long j28 = ((r2) dVar).f293031a;
                    if (j28 >= 0 && j28 < j27) {
                        j27 = j28;
                    }
                }
            }
        }
        if (j27 <= this.f293018p) {
            return continuationArr;
        }
        long jO2 = o() + this.f293019q;
        int iMin = this.f4182e > 0 ? Math.min(this.f293020r, i16 - ((int) (jO2 - j27))) : this.f293020r;
        long j29 = this.f293020r + jO2;
        kotlinx.coroutines.internal.l0 l0Var = q2.f293025a;
        if (iMin > 0) {
            continuationArr = new Continuation[iMin];
            Object[] objArr = this.f293016n;
            kotlin.jvm.internal.o.d(objArr);
            long j36 = jO2;
            int i17 = 0;
            while (true) {
                if (jO2 >= j29) {
                    j17 = j27;
                    j18 = j29;
                    break;
                }
                j17 = j27;
                int i18 = (int) jO2;
                Object obj = objArr[(objArr.length - 1) & i18];
                if (obj == l0Var) {
                    j18 = j29;
                    j19 = 1;
                } else {
                    if (obj == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    }
                    n2 n2Var = (n2) obj;
                    j18 = j29;
                    int i19 = i17 + 1;
                    continuationArr[i17] = n2Var.f292983g;
                    objArr[i18 & (objArr.length - 1)] = l0Var;
                    objArr[((int) j36) & (objArr.length - 1)] = n2Var.f292982f;
                    j19 = 1;
                    j36++;
                    if (i19 >= iMin) {
                        break;
                    }
                    i17 = i19;
                }
                jO2 += j19;
                j27 = j17;
                j29 = j18;
            }
            jO2 = j36;
        } else {
            j17 = j27;
            j18 = j29;
        }
        Continuation[] continuationArr2 = continuationArr;
        int i26 = (int) (jO2 - jO);
        long j37 = this.f4182e == 0 ? jO2 : j17;
        long jMax = Math.max(this.f293017o, jO2 - Math.min(this.f293013h, i26));
        if (i16 == 0 && jMax < j18) {
            Object[] objArr2 = this.f293016n;
            kotlin.jvm.internal.o.d(objArr2);
            if (kotlin.jvm.internal.o.b(objArr2[((int) jMax) & (objArr2.length - 1)], l0Var)) {
                jO2++;
                jMax++;
            }
        }
        t(jMax, j37, jO2, j18);
        j();
        return (continuationArr2.length == 0) ^ true ? n(continuationArr2) : continuationArr2;
    }
}
