package er0;

import di5.l;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final x0 f223269a;

    /* renamed from: b, reason: collision with root package name */
    public volatile q2 f223270b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f223271c;

    /* renamed from: d, reason: collision with root package name */
    public volatile Result f223272d;

    /* renamed from: e, reason: collision with root package name */
    public volatile l f223273e;

    /* renamed from: f, reason: collision with root package name */
    public final c f223274f;

    public k(x0 scope) {
        o.g(scope, "scope");
        this.f223269a = scope;
        this.f223274f = new c(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(er0.k r4, double r5, double r7, kotlin.coroutines.Continuation r9) {
        /*
            r4.getClass()
            boolean r0 = r9 instanceof er0.h
            if (r0 == 0) goto L16
            r0 = r9
            er0.h r0 = (er0.h) r0
            int r1 = r0.f223264f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f223264f = r1
            goto L1b
        L16:
            er0.h r0 = new er0.h
            r0.<init>(r4, r9)
        L1b:
            java.lang.Object r4 = r0.f223262d
            uh5.a r9 = uh5.a.f373049d
            int r1 = r0.f223264f
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            kotlin.ResultKt.throwOnFailure(r4)
            goto L7e
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r4)
            r0.f223264f = r2
            kotlinx.coroutines.r r4 = new kotlinx.coroutines.r
            kotlin.coroutines.Continuation r0 = uh5.f.b(r0)
            r4.<init>(r0, r2)
            r4.j()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            kotlin.jvm.internal.c0 r1 = new kotlin.jvm.internal.c0
            r1.<init>()
            er0.j r3 = new er0.j
            r3.<init>(r0, r1, r4)
            er0.i r0 = new er0.i
            r0.<init>(r3)
            r4.l(r0)
            java.lang.Class<o20.g> r0 = o20.g.class
            bv4.m r0 = bv4.n0.c(r0)
            o20.g r0 = (o20.g) r0
            n20.e r0 = (n20.e) r0
            o20.f r0 = r0.aa()
            o20.h r1 = new o20.h
            r1.<init>(r5, r7)
            r1.f316081g = r2
            r5 = 6
            r1.f316077c = r5
            ru0.g r0 = (ru0.g) r0
            r0.b(r1, r3)
            java.lang.Object r4 = r4.i()
            if (r4 != r9) goto L7e
            goto L84
        L7e:
            kotlin.Result r4 = (kotlin.Result) r4
            java.lang.Object r9 = r4.getValue()
        L84:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: er0.k.a(er0.k, double, double, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b() {
        try {
            Result.Companion companion = Result.INSTANCE;
            q2 q2Var = this.f223270b;
            f0 f0Var = null;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
                f0Var = f0.f319900a;
            }
            Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        this.f223271c = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007a A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:16:0x003d, B:37:0x0076, B:39:0x007a, B:41:0x007e, B:42:0x0083, B:44:0x0093), top: B:61:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0093 A[Catch: all -> 0x0041, TRY_LEAVE, TryCatch #0 {all -> 0x0041, blocks: (B:16:0x003d, B:37:0x0076, B:39:0x007a, B:41:0x007e, B:42:0x0083, B:44:0x0093), top: B:61:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: er0.k.c(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
