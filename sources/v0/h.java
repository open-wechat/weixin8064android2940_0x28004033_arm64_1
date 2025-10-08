package v0;

import j1.d5;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f377460d;

    /* renamed from: e, reason: collision with root package name */
    public int f377461e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f377462f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ zk5.w f377463g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d f377464h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d5 f377465i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d5 f377466m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(zk5.w wVar, d dVar, d5 d5Var, d5 d5Var2, Continuation continuation) {
        super(2, continuation);
        this.f377463g = wVar;
        this.f377464h = dVar;
        this.f377465i = d5Var;
        this.f377466m = d5Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h hVar = new h(this.f377463g, this.f377464h, this.f377465i, this.f377466m, continuation);
        hVar.f377462f = obj;
        return hVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x003f -> B:13:0x0044). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
        /*
            r17 = this;
            r0 = r17
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f377461e
            r3 = 1
            if (r2 == 0) goto L22
            if (r2 != r3) goto L1a
            java.lang.Object r2 = r0.f377460d
            zk5.y r2 = (zk5.y) r2
            java.lang.Object r4 = r0.f377462f
            kotlinx.coroutines.x0 r4 = (kotlinx.coroutines.x0) r4
            kotlin.ResultKt.throwOnFailure(r18)
            r6 = r18
            r5 = r0
            goto L44
        L1a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L22:
            kotlin.ResultKt.throwOnFailure(r18)
            java.lang.Object r2 = r0.f377462f
            kotlinx.coroutines.x0 r2 = (kotlinx.coroutines.x0) r2
            zk5.w r4 = r0.f377463g
            zk5.y r4 = r4.iterator()
            r5 = r0
        L30:
            r5.f377462f = r2
            r5.f377460d = r4
            r5.f377461e = r3
            zk5.a r4 = (zk5.a) r4
            java.lang.Object r6 = r4.a(r5)
            if (r6 != r1) goto L3f
            return r1
        L3f:
            r16 = r4
            r4 = r2
            r2 = r16
        L44:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L7f
            zk5.a r2 = (zk5.a) r2
            java.lang.Object r6 = r2.b()
            zk5.w r7 = r5.f377463g
            java.lang.Object r7 = r7.i()
            java.lang.Object r7 = zk5.c0.b(r7)
            if (r7 != 0) goto L60
            r9 = r6
            goto L61
        L60:
            r9 = r7
        L61:
            r6 = 0
            r14 = 0
            v0.g r15 = new v0.g
            v0.d r10 = r5.f377464h
            j1.d5 r11 = r5.f377465i
            j1.d5 r12 = r5.f377466m
            r13 = 0
            r8 = r15
            r8.<init>(r9, r10, r11, r12, r13)
            r11 = 3
            r12 = 0
            r7 = r4
            r8 = r6
            r9 = r14
            r10 = r15
            kotlinx.coroutines.l.d(r7, r8, r9, r10, r11, r12)
            r16 = r4
            r4 = r2
            r2 = r16
            goto L30
        L7f:
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
