package x0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class f1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f418709d;

    /* renamed from: e, reason: collision with root package name */
    public int f418710e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f418711f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f418712g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ zk5.w f418713h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(kotlin.jvm.internal.h0 h0Var, zk5.w wVar, Continuation continuation) {
        super(2, continuation);
        this.f418712g = h0Var;
        this.f418713h = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f1 f1Var = new f1(this.f418712g, this.f418713h, continuation);
        f1Var.f418711f = obj;
        return f1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f1) create((d2) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0056 -> B:23:0x005c). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f418710e
            r2 = 1
            if (r1 == 0) goto L21
            if (r1 != r2) goto L19
            java.lang.Object r1 = r9.f418709d
            kotlin.jvm.internal.h0 r1 = (kotlin.jvm.internal.h0) r1
            java.lang.Object r3 = r9.f418711f
            x0.d2 r3 = (x0.d2) r3
            kotlin.ResultKt.throwOnFailure(r10)
            r4 = r3
            r3 = r1
            r1 = r0
            r0 = r9
            goto L5c
        L19:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L21:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.f418711f
            x0.d2 r10 = (x0.d2) r10
            r3 = r10
            r10 = r9
        L2a:
            kotlin.jvm.internal.h0 r1 = r10.f418712g
            java.lang.Object r4 = r1.f292782d
            boolean r5 = r4 instanceof x0.v
            if (r5 != 0) goto L62
            boolean r5 = r4 instanceof x0.s
            if (r5 != 0) goto L62
            boolean r5 = r4 instanceof x0.t
            if (r5 == 0) goto L3d
            x0.t r4 = (x0.t) r4
            goto L3e
        L3d:
            r4 = 0
        L3e:
            if (r4 == 0) goto L47
            float r5 = r4.f418957a
            long r6 = r4.f418958b
            r3.a(r5, r6)
        L47:
            r10.f418711f = r3
            r10.f418709d = r1
            r10.f418710e = r2
            zk5.w r4 = r10.f418713h
            java.lang.Object r4 = r4.n(r10)
            if (r4 != r0) goto L56
            return r0
        L56:
            r8 = r0
            r0 = r10
            r10 = r4
            r4 = r3
            r3 = r1
            r1 = r8
        L5c:
            r3.f292782d = r10
            r10 = r0
            r0 = r1
            r3 = r4
            goto L2a
        L62:
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.f1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
