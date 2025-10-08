package qb2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class m6 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f334635d;

    /* renamed from: e */
    public /* synthetic */ Object f334636e;

    /* renamed from: f */
    public final /* synthetic */ z52.h f334637f;

    /* renamed from: g */
    public final /* synthetic */ String f334638g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6(z52.h hVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f334637f = hVar;
        this.f334638g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        m6 m6Var = new m6(this.f334637f, this.f334638g, continuation);
        m6Var.f334636e = obj;
        return m6Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x006d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r11.f334635d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L21
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            kotlin.ResultKt.throwOnFailure(r12)
            goto Laa
        L11:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L19:
            java.lang.Object r1 = r11.f334636e
            java.util.Iterator r1 = (java.util.Iterator) r1
            kotlin.ResultKt.throwOnFailure(r12)
            goto L67
        L21:
            kotlin.ResultKt.throwOnFailure(r12)
            java.lang.Object r12 = r11.f334636e
            kotlinx.coroutines.x0 r12 = (kotlinx.coroutines.x0) r12
            z52.h r1 = r11.f334637f
            boolean r4 = r1.Z0()
            r10 = 0
            r5 = 0
            if (r4 == 0) goto L7e
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            wq4.sf4 r1 = r1.field_multiAnimationList
            if (r1 == 0) goto L63
            java.util.LinkedList r1 = r1.getList(r5)
            if (r1 == 0) goto L63
            java.util.Iterator r1 = r1.iterator()
        L45:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L63
            java.lang.Object r4 = r1.next()
            wq4.rf4 r4 = (wq4.rf4) r4
            r5 = 0
            r6 = 0
            qb2.l6 r7 = new qb2.l6
            r7.<init>(r4, r10)
            r8 = 3
            r9 = 0
            r4 = r12
            kotlinx.coroutines.e1 r4 = kotlinx.coroutines.l.b(r4, r5, r6, r7, r8, r9)
            r2.add(r4)
            goto L45
        L63:
            java.util.Iterator r1 = r2.iterator()
        L67:
            boolean r12 = r1.hasNext()
            if (r12 == 0) goto Lb0
            java.lang.Object r12 = r1.next()
            kotlinx.coroutines.e1 r12 = (kotlinx.coroutines.e1) r12
            r11.f334636e = r1
            r11.f334635d = r3
            java.lang.Object r12 = r12.f(r11)
            if (r12 != r0) goto L67
            return r0
        L7e:
            wq4.sf4 r12 = r1.field_multiAnimationList
            if (r12 == 0) goto L87
            java.util.LinkedList r12 = r12.getList(r5)
            goto L88
        L87:
            r12 = r10
        L88:
            if (r12 == 0) goto Lb0
            boolean r4 = r12.isEmpty()
            r4 = r4 ^ r3
            if (r4 == 0) goto L93
            r4 = r12
            goto L94
        L93:
            r4 = r10
        L94:
            if (r4 == 0) goto Lb0
            qb2.w6 r3 = qb2.w6.f335063a
            r11.f334635d = r2
            kotlinx.coroutines.o0 r2 = kotlinx.coroutines.p1.f293216c
            qb2.u6 r3 = new qb2.u6
            java.lang.String r4 = r11.f334638g
            r3.<init>(r12, r4, r1, r10)
            java.lang.Object r12 = kotlinx.coroutines.l.g(r2, r3, r11)
            if (r12 != r0) goto Laa
            return r0
        Laa:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r3 = r12.booleanValue()
        Lb0:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r3)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.m6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
