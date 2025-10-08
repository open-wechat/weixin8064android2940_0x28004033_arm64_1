package hu0;

import java.lang.ref.WeakReference;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class p0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f265044d;

    /* renamed from: e, reason: collision with root package name */
    public Object f265045e;

    /* renamed from: f, reason: collision with root package name */
    public Object f265046f;

    /* renamed from: g, reason: collision with root package name */
    public Object f265047g;

    /* renamed from: h, reason: collision with root package name */
    public int f265048h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c1 f265049i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f265050m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ WeakReference f265051n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(c1 c1Var, String str, WeakReference weakReference, Continuation continuation) {
        super(2, continuation);
        this.f265049i = c1Var;
        this.f265050m = str;
        this.f265051n = weakReference;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p0(this.f265049i, this.f265050m, this.f265051n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006a A[Catch: all -> 0x0095, TryCatch #0 {all -> 0x0095, blocks: (B:17:0x005c, B:18:0x0064, B:20:0x006a, B:22:0x0078), top: B:29:0x005c }] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f265048h
            r2 = 0
            java.lang.String r3 = r7.f265050m
            hu0.c1 r4 = r7.f265049i
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L33
            if (r1 == r6) goto L2f
            if (r1 != r5) goto L27
            java.lang.Object r0 = r7.f265047g
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            java.lang.Object r1 = r7.f265046f
            r3 = r1
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r1 = r7.f265045e
            r4 = r1
            hu0.c1 r4 = (hu0.c1) r4
            java.lang.Object r1 = r7.f265044d
            kotlinx.coroutines.sync.d r1 = (kotlinx.coroutines.sync.d) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5c
        L27:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L2f:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L43
        L33:
            kotlin.ResultKt.throwOnFailure(r8)
            us4.h r8 = r4.L3()
            r7.f265048h = r6
            java.lang.Object r8 = r8.d(r3, r7)
            if (r8 != r0) goto L43
            return r0
        L43:
            kotlinx.coroutines.sync.d r8 = r4.f264876m
            r7.f265044d = r8
            r7.f265045e = r4
            r7.f265046f = r3
            java.lang.ref.WeakReference r1 = r7.f265051n
            r7.f265047g = r1
            r7.f265048h = r5
            kotlinx.coroutines.sync.k r8 = (kotlinx.coroutines.sync.k) r8
            java.lang.Object r5 = r8.b(r2, r7)
            if (r5 != r0) goto L5a
            return r0
        L5a:
            r0 = r1
            r1 = r8
        L5c:
            java.util.concurrent.ConcurrentLinkedQueue r8 = r4.N3()     // Catch: java.lang.Throwable -> L95
            java.util.Iterator r8 = r8.iterator()     // Catch: java.lang.Throwable -> L95
        L64:
            boolean r5 = r8.hasNext()     // Catch: java.lang.Throwable -> L95
            if (r5 == 0) goto L8d
            java.lang.Object r5 = r8.next()     // Catch: java.lang.Throwable -> L95
            hu0.n0 r5 = (hu0.n0) r5     // Catch: java.lang.Throwable -> L95
            java.lang.String r6 = r5.f265026a     // Catch: java.lang.Throwable -> L95
            boolean r6 = kotlin.jvm.internal.o.b(r6, r3)     // Catch: java.lang.Throwable -> L95
            if (r6 == 0) goto L64
            java.lang.Class<xv.x> r6 = xv.x.class
            bv4.m r6 = bv4.n0.c(r6)     // Catch: java.lang.Throwable -> L95
            xv.x r6 = (xv.x) r6     // Catch: java.lang.Throwable -> L95
            wv.f r6 = (wv.f) r6     // Catch: java.lang.Throwable -> L95
            r6.aa(r3, r0)     // Catch: java.lang.Throwable -> L95
            java.util.concurrent.ConcurrentLinkedQueue r6 = r4.N3()     // Catch: java.lang.Throwable -> L95
            r6.remove(r5)     // Catch: java.lang.Throwable -> L95
            goto L64
        L8d:
            kotlinx.coroutines.sync.k r1 = (kotlinx.coroutines.sync.k) r1
            r1.d(r2)
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        L95:
            r8 = move-exception
            kotlinx.coroutines.sync.k r1 = (kotlinx.coroutines.sync.k) r1
            r1.d(r2)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: hu0.p0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
