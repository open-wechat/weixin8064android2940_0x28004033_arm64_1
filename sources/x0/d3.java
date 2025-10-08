package x0;

/* loaded from: classes12.dex */
public abstract class d3 {

    /* renamed from: a */
    public static final p2 f418700a = new r2();

    /* renamed from: b */
    public static final p2.f f418701b = p2.c.a(q2.f418917d);

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x003f -> B:44:0x0042). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(l2.c r5, kotlin.coroutines.Continuation r6) {
        /*
            boolean r0 = r6 instanceof x0.s2
            if (r0 == 0) goto L13
            r0 = r6
            x0.s2 r0 = (x0.s2) r0
            int r1 = r0.f418950f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f418950f = r1
            goto L18
        L13:
            x0.s2 r0 = new x0.s2
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f418949e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f418950f
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r5 = r0.f418948d
            l2.c r5 = (l2.c) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L42
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
        L36:
            r0.f418948d = r5
            r0.f418950f = r3
            r6 = 0
            java.lang.Object r6 = l2.b.a(r5, r6, r0, r3, r6)
            if (r6 != r1) goto L42
            goto L4f
        L42:
            l2.l r6 = (l2.l) r6
            int r2 = r6.f295202c
            r4 = 6
            if (r2 != r4) goto L4b
            r2 = r3
            goto L4c
        L4b:
            r2 = 0
        L4c:
            if (r2 == 0) goto L36
            r1 = r6
        L4f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.d3.a(l2.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final v1.t b(v1.t tVar, f3 state, y1 orientation, c2 c2Var, boolean z16, boolean z17, q1 q1Var, y0.o oVar) {
        kotlin.jvm.internal.o.g(tVar, "<this>");
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(orientation, "orientation");
        boolean z18 = androidx.compose.ui.platform.f3.f6243a;
        return v1.m.a(tVar, androidx.compose.ui.platform.e3.f6234d, new a3(c2Var, orientation, state, z17, oVar, q1Var, z16));
    }
}
