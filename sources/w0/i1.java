package w0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class i1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f387927d;

    /* renamed from: e */
    public int f387928e;

    /* renamed from: f */
    public /* synthetic */ Object f387929f;

    /* renamed from: g */
    public final /* synthetic */ y0.o f387930g;

    /* renamed from: h */
    public final /* synthetic */ j1.u2 f387931h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(y0.o oVar, j1.u2 u2Var, Continuation continuation) {
        super(2, continuation);
        this.f387930g = oVar;
        this.f387931h = u2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        i1 i1Var = new i1(this.f387930g, this.f387931h, continuation);
        i1Var.f387929f = obj;
        return i1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i1) create((l2.a0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0091  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x008e -> B:53:0x003e). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r12.f387928e
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L32
            if (r1 == r4) goto L25
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            goto L18
        L10:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L18:
            java.lang.Object r1 = r12.f387927d
            th5.l r1 = (th5.l) r1
            java.lang.Object r5 = r12.f387929f
            l2.a0 r5 = (l2.a0) r5
            kotlin.ResultKt.throwOnFailure(r13)
            r13 = r5
            goto L3d
        L25:
            java.lang.Object r1 = r12.f387927d
            th5.l r1 = (th5.l) r1
            java.lang.Object r5 = r12.f387929f
            l2.a0 r5 = (l2.a0) r5
            kotlin.ResultKt.throwOnFailure(r13)
            r6 = r12
            goto L5d
        L32:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r12.f387929f
            l2.a0 r13 = (l2.a0) r13
            th5.l r1 = r12.getContext()
        L3d:
            r5 = r12
        L3e:
            boolean r6 = kotlinx.coroutines.u2.i(r1)
            if (r6 == 0) goto L91
            w0.h1 r6 = new w0.h1
            r7 = 0
            r6.<init>(r7)
            r5.f387929f = r13
            r5.f387927d = r1
            r5.f387928e = r4
            l2.q0 r13 = (l2.q0) r13
            java.lang.Object r6 = r13.v(r6, r5)
            if (r6 != r0) goto L59
            return r0
        L59:
            r11 = r5
            r5 = r13
            r13 = r6
            r6 = r11
        L5d:
            l2.l r13 = (l2.l) r13
            int r13 = r13.f295202c
            r7 = 0
            r8 = 4
            if (r13 != r8) goto L67
            r8 = r4
            goto L68
        L67:
            r8 = r7
        L68:
            j1.u2 r9 = r6.f387931h
            y0.o r10 = r6.f387930g
            if (r8 == 0) goto L7b
            r6.f387929f = r5
            r6.f387927d = r1
            r6.f387928e = r3
            java.lang.Object r13 = w0.l1.a(r10, r9, r6)
            if (r13 != r0) goto L8e
            return r0
        L7b:
            r8 = 5
            if (r13 != r8) goto L7f
            r7 = r4
        L7f:
            if (r7 == 0) goto L8e
            r6.f387929f = r5
            r6.f387927d = r1
            r6.f387928e = r2
            java.lang.Object r13 = w0.l1.d(r9, r10, r6)
            if (r13 != r0) goto L8e
            return r0
        L8e:
            r13 = r5
            r5 = r6
            goto L3e
        L91:
            oh5.f0 r13 = oh5.f0.f319900a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: w0.i1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
