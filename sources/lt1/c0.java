package lt1;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f300313d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(g0 g0Var, Continuation continuation) {
        super(2, continuation);
        this.f300313d = g0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f300313d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0079  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Class<qt1.s> r8 = qt1.s.class
            bv4.m r8 = bv4.n0.c(r8)
            qt1.s r8 = (qt1.s) r8
            gz.g r8 = (gz.g) r8
            uo4.a r8 = r8.aa()
            cu1.h r8 = (cu1.h) r8
            mv0.g r8 = r8.K()
            java.util.LinkedList r8 = r8.f307228d
            java.lang.String r0 = "eggList"
            kotlin.jvm.internal.o.f(r8, r0)
            java.util.Iterator r8 = r8.iterator()
        L24:
            boolean r0 = r8.hasNext()
            r1 = 0
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r8.next()
            r2 = r0
            mv0.e r2 = (mv0.e) r2
            int r3 = r2.f307208n
            r4 = 5
            if (r3 < r4) goto L79
            java.lang.String r3 = r2.f307202e
            lt1.g0 r4 = r7.f300313d
            java.lang.String r5 = r4.f300326d
            boolean r3 = kotlin.jvm.internal.o.b(r3, r5)
            if (r3 == 0) goto L79
            mv0.d0 r3 = r2.f307209o
            if (r3 == 0) goto L79
            java.lang.String r3 = r3.f307182d
            java.lang.String r5 = r4.f300328f
            boolean r3 = kotlin.jvm.internal.o.b(r3, r5)
            if (r3 == 0) goto L79
            java.util.LinkedList r2 = r2.f307201d
            java.lang.String r3 = "keyWords"
            kotlin.jvm.internal.o.f(r2, r3)
            java.util.Iterator r2 = r2.iterator()
        L5d:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L75
            java.lang.Object r3 = r2.next()
            r5 = r3
            mv0.f r5 = (mv0.f) r5
            java.lang.String r5 = r5.f307221d
            java.lang.String r6 = r4.f300327e
            boolean r5 = kotlin.jvm.internal.o.b(r5, r6)
            if (r5 == 0) goto L5d
            r1 = r3
        L75:
            if (r1 == 0) goto L79
            r1 = 1
            goto L7a
        L79:
            r1 = 0
        L7a:
            if (r1 == 0) goto L24
            r1 = r0
        L7d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: lt1.c0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
