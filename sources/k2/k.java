package k2;

import di5.p;
import j1.p4;
import j1.r4;
import j1.u2;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import v1.q;
import v1.r;
import v1.t;

/* loaded from: classes12.dex */
public final class k implements p2.b, p2.d, a {

    /* renamed from: d, reason: collision with root package name */
    public final e f285740d;

    /* renamed from: e, reason: collision with root package name */
    public final a f285741e;

    /* renamed from: f, reason: collision with root package name */
    public final u2 f285742f;

    public k(e dispatcher, a connection) {
        o.g(dispatcher, "dispatcher");
        o.g(connection, "connection");
        this.f285740d = dispatcher;
        this.f285741e = connection;
        dispatcher.f285723a = new h(this);
        this.f285742f = r4.c(null, null, 2, null);
    }

    @Override // p2.b
    public void N(p2.e scope) {
        o.g(scope, "scope");
        ((p4) this.f285742f).setValue((k) scope.a(m.f285744a));
        this.f285740d.f285725c = i();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    @Override // k2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(long r16, long r18, kotlin.coroutines.Continuation r20) {
        /*
            r15 = this;
            r0 = r15
            r1 = r20
            boolean r2 = r1 instanceof k2.i
            if (r2 == 0) goto L16
            r2 = r1
            k2.i r2 = (k2.i) r2
            int r3 = r2.f285734i
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r2.f285734i = r3
            goto L1b
        L16:
            k2.i r2 = new k2.i
            r2.<init>(r15, r1)
        L1b:
            java.lang.Object r1 = r2.f285732g
            uh5.a r9 = uh5.a.f373049d
            int r3 = r2.f285734i
            r10 = 2
            r4 = 1
            if (r3 == 0) goto L45
            if (r3 == r4) goto L37
            if (r3 != r10) goto L2f
            long r2 = r2.f285730e
            kotlin.ResultKt.throwOnFailure(r1)
            goto L88
        L2f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L37:
            long r3 = r2.f285731f
            long r5 = r2.f285730e
            java.lang.Object r7 = r2.f285729d
            k2.k r7 = (k2.k) r7
            kotlin.ResultKt.throwOnFailure(r1)
            r13 = r3
            r11 = r5
            goto L63
        L45:
            kotlin.ResultKt.throwOnFailure(r1)
            k2.a r3 = r0.f285741e
            r2.f285729d = r0
            r11 = r16
            r2.f285730e = r11
            r13 = r18
            r2.f285731f = r13
            r2.f285734i = r4
            r4 = r16
            r6 = r18
            r8 = r2
            java.lang.Object r1 = r3.a(r4, r6, r8)
            if (r1 != r9) goto L62
            return r9
        L62:
            r7 = r0
        L63:
            i3.w r1 = (i3.w) r1
            long r4 = r1.f266522a
            k2.k r3 = r7.i()
            if (r3 == 0) goto L8e
            long r6 = i3.w.e(r11, r4)
            long r11 = i3.w.d(r13, r4)
            r1 = 0
            r2.f285729d = r1
            r2.f285730e = r4
            r2.f285734i = r10
            r13 = r4
            r4 = r6
            r6 = r11
            r8 = r2
            java.lang.Object r1 = r3.a(r4, r6, r8)
            if (r1 != r9) goto L87
            return r9
        L87:
            r2 = r13
        L88:
            i3.w r1 = (i3.w) r1
            long r4 = r1.f266522a
            r13 = r2
            goto L93
        L8e:
            r13 = r4
            int r1 = i3.w.f266521c
            long r4 = i3.w.f266520b
        L93:
            long r1 = i3.w.e(r13, r4)
            i3.w r3 = new i3.w
            r3.<init>(r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.k.a(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // k2.a
    public long b(long j16, long j17, int i16) {
        long jB;
        long jB2 = this.f285741e.b(j16, j17, i16);
        k kVarI = i();
        if (kVarI != null) {
            jB = kVarI.b(z1.e.f(j16, jB2), z1.e.e(j17, jB2), i16);
        } else {
            int i17 = z1.e.f441010e;
            jB = z1.e.f441007b;
        }
        return z1.e.f(jB2, jB);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0075 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // k2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object c(long r9, kotlin.coroutines.Continuation r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof k2.j
            if (r0 == 0) goto L13
            r0 = r11
            k2.j r0 = (k2.j) r0
            int r1 = r0.f285739h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f285739h = r1
            goto L18
        L13:
            k2.j r0 = new k2.j
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.f285737f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f285739h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            long r9 = r0.f285736e
            kotlin.ResultKt.throwOnFailure(r11)
            goto L76
        L2c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L34:
            long r9 = r0.f285736e
            java.lang.Object r2 = r0.f285735d
            k2.k r2 = (k2.k) r2
            kotlin.ResultKt.throwOnFailure(r11)
            goto L55
        L3e:
            kotlin.ResultKt.throwOnFailure(r11)
            k2.k r11 = r8.i()
            if (r11 == 0) goto L5a
            r0.f285735d = r8
            r0.f285736e = r9
            r0.f285739h = r4
            java.lang.Object r11 = r11.c(r9, r0)
            if (r11 != r1) goto L54
            return r1
        L54:
            r2 = r8
        L55:
            i3.w r11 = (i3.w) r11
            long r4 = r11.f266522a
            goto L5f
        L5a:
            int r11 = i3.w.f266521c
            long r4 = i3.w.f266520b
            r2 = r8
        L5f:
            r6 = r9
            r9 = r4
            r4 = r6
            k2.a r11 = r2.f285741e
            long r4 = i3.w.d(r4, r9)
            r2 = 0
            r0.f285735d = r2
            r0.f285736e = r9
            r0.f285739h = r3
            java.lang.Object r11 = r11.c(r4, r0)
            if (r11 != r1) goto L76
            return r1
        L76:
            i3.w r11 = (i3.w) r11
            long r0 = r11.f266522a
            long r9 = i3.w.e(r9, r0)
            i3.w r11 = new i3.w
            r11.<init>(r9)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.k.c(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // k2.a
    public long d(long j16, int i16) {
        long jD;
        k kVarI = i();
        if (kVarI != null) {
            jD = kVarI.d(j16, i16);
        } else {
            int i17 = z1.e.f441010e;
            jD = z1.e.f441007b;
        }
        return z1.e.f(jD, this.f285741e.d(z1.e.e(j16, jD), i16));
    }

    public final x0 f() {
        x0 x0VarF;
        k kVarI = i();
        if ((kVarI == null || (x0VarF = kVarI.f()) == null) && (x0VarF = this.f285740d.f285724b) == null) {
            throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        }
        return x0VarF;
    }

    @Override // p2.d
    public p2.f getKey() {
        return m.f285744a;
    }

    @Override // p2.d
    public Object getValue() {
        return this;
    }

    public final k i() {
        return (k) this.f285742f.getValue();
    }

    @Override // v1.t
    public boolean m(di5.l predicate) {
        o.g(predicate, "predicate");
        return r.a(this, predicate);
    }

    @Override // v1.t
    public t p(t other) {
        o.g(other, "other");
        return q.a(this, other);
    }

    @Override // v1.t
    public Object w(Object obj, p operation) {
        o.g(operation, "operation");
        return operation.invoke(this, obj);
    }

    @Override // v1.t
    public Object x(Object obj, p operation) {
        o.g(operation, "operation");
        return operation.invoke(obj, this);
    }
}
