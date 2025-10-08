package f1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class v2 extends vh5.k implements di5.p {

    /* renamed from: e */
    public Object f225337e;

    /* renamed from: f */
    public int f225338f;

    /* renamed from: g */
    public /* synthetic */ Object f225339g;

    /* renamed from: h */
    public final /* synthetic */ l3 f225340h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(l3 l3Var, Continuation continuation) {
        super(2, continuation);
        this.f225340h = l3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        v2 v2Var = new v2(this.f225340h, continuation);
        v2Var.f225339g = obj;
        return v2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v2) create((l2.c) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x008c A[EDGE_INSN: B:64:0x008c->B:61:0x008c BREAK  A[LOOP:0: B:51:0x006c->B:60:0x0089], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x005f -> B:50:0x0062). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f225338f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L2f
            if (r2 == r4) goto L25
            if (r2 != r3) goto L1d
            java.lang.Object r2 = r0.f225337e
            l2.s r2 = (l2.s) r2
            java.lang.Object r5 = r0.f225339g
            l2.c r5 = (l2.c) r5
            kotlin.ResultKt.throwOnFailure(r18)
            r7 = r18
            r6 = r0
            goto L62
        L1d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L25:
            java.lang.Object r2 = r0.f225339g
            l2.c r2 = (l2.c) r2
            kotlin.ResultKt.throwOnFailure(r18)
            r5 = r18
            goto L45
        L2f:
            kotlin.ResultKt.throwOnFailure(r18)
            java.lang.Object r2 = r0.f225339g
            l2.c r2 = (l2.c) r2
            r0.f225339g = r2
            r0.f225338f = r4
            di5.q r5 = x0.d4.f418702a
            l2.n r5 = l2.n.Main
            java.lang.Object r5 = x0.d4.b(r2, r5, r4, r0)
            if (r5 != r1) goto L45
            return r1
        L45:
            l2.s r5 = (l2.s) r5
            long r6 = r5.f295239c
            f1.l3 r8 = r0.f225340h
            r8.a(r6)
            r6 = r0
            r16 = r5
            r5 = r2
            r2 = r16
        L54:
            r6.f225339g = r5
            r6.f225337e = r2
            r6.f225338f = r3
            r7 = 0
            java.lang.Object r7 = l2.b.a(r5, r7, r6, r4, r7)
            if (r7 != r1) goto L62
            return r1
        L62:
            l2.l r7 = (l2.l) r7
            java.util.List r7 = r7.f295200a
            int r8 = r7.size()
            r9 = 0
            r10 = r9
        L6c:
            if (r10 >= r8) goto L8c
            java.lang.Object r11 = r7.get(r10)
            l2.s r11 = (l2.s) r11
            long r12 = r11.f295237a
            long r14 = r2.f295237a
            boolean r12 = l2.r.a(r12, r14)
            if (r12 == 0) goto L84
            boolean r11 = r11.f295240d
            if (r11 == 0) goto L84
            r11 = r4
            goto L85
        L84:
            r11 = r9
        L85:
            if (r11 == 0) goto L89
            r9 = r4
            goto L8c
        L89:
            int r10 = r10 + 1
            goto L6c
        L8c:
            if (r9 != 0) goto L54
            f1.l3 r1 = r6.f225340h
            r1.d()
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: f1.v2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
