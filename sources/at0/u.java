package at0;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f9099d;

    /* renamed from: e, reason: collision with root package name */
    public int f9100e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f9101f;

    public u(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        u uVar = new u(continuation);
        uVar.f9101f = obj;
        return uVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f9100e
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L28
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            java.lang.Object r1 = r13.f9099d
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r4 = r13.f9101f
            java.util.LinkedList r4 = (java.util.LinkedList) r4
            kotlin.ResultKt.throwOnFailure(r14)
            goto L7a
        L18:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L20:
            java.lang.Object r1 = r13.f9101f
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r14)
            goto L3d
        L28:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r14 = r13.f9101f
            r1 = r14
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            ys0.d r14 = ys0.d.f439102a
            r13.f9101f = r1
            r13.f9100e = r3
            java.lang.Object r14 = r14.b(r13)
            if (r14 != r0) goto L3d
            return r0
        L3d:
            wq4.nf3 r14 = (wq4.nf3) r14
            r10 = 0
            if (r14 == 0) goto L45
            java.util.LinkedList r14 = r14.f405626d
            goto L46
        L45:
            r14 = r10
        L46:
            if (r14 == 0) goto L95
            java.util.ArrayList r11 = new java.util.ArrayList
            r4 = 10
            int r4 = ph5.d0.q(r14, r4)
            r11.<init>(r4)
            java.util.Iterator r12 = r14.iterator()
        L57:
            boolean r4 = r12.hasNext()
            if (r4 == 0) goto L75
            java.lang.Object r4 = r12.next()
            wq4.t76 r4 = (wq4.t76) r4
            r5 = 0
            r6 = 0
            at0.t r7 = new at0.t
            r7.<init>(r4, r10)
            r8 = 3
            r9 = 0
            r4 = r1
            kotlinx.coroutines.e1 r4 = kotlinx.coroutines.l.b(r4, r5, r6, r7, r8, r9)
            r11.add(r4)
            goto L57
        L75:
            java.util.Iterator r1 = r11.iterator()
            r4 = r14
        L7a:
            r14 = r13
        L7b:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L94
            java.lang.Object r5 = r1.next()
            kotlinx.coroutines.e1 r5 = (kotlinx.coroutines.e1) r5
            r14.f9101f = r4
            r14.f9099d = r1
            r14.f9100e = r2
            java.lang.Object r5 = r5.f(r14)
            if (r5 != r0) goto L7b
            return r0
        L94:
            r14 = r4
        L95:
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            if (r14 == 0) goto Lca
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r14 = r14.iterator()
        La5:
            boolean r2 = r14.hasNext()
            if (r2 == 0) goto Lc7
            java.lang.Object r2 = r14.next()
            r4 = r2
            wq4.t76 r4 = (wq4.t76) r4
            java.lang.String r4 = r4.f410547e
            if (r4 == 0) goto Lbf
            int r4 = r4.length()
            if (r4 != 0) goto Lbd
            goto Lbf
        Lbd:
            r4 = 0
            goto Lc0
        Lbf:
            r4 = r3
        Lc0:
            r4 = r4 ^ r3
            if (r4 == 0) goto La5
            r1.add(r2)
            goto La5
        Lc7:
            r0.addAll(r1)
        Lca:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: at0.u.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
