package x0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class d4 {

    /* renamed from: a, reason: collision with root package name */
    public static final di5.q f418702a = new n3(null);

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e A[LOOP:0: B:19:0x004c->B:20:0x004e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0072 A[EDGE_INSN: B:31:0x0072->B:27:0x0072 BREAK  A[LOOP:1: B:22:0x0061->B:26:0x006f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003f -> B:18:0x0042). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(l2.c r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof x0.q3
            if (r0 == 0) goto L13
            r0 = r9
            x0.q3 r0 = (x0.q3) r0
            int r1 = r0.f418920f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f418920f = r1
            goto L18
        L13:
            x0.q3 r0 = new x0.q3
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f418919e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f418920f
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r8 = r0.f418918d
            l2.c r8 = (l2.c) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L42
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.ResultKt.throwOnFailure(r9)
        L36:
            r0.f418918d = r8
            r0.f418920f = r3
            r9 = 0
            java.lang.Object r9 = l2.b.a(r8, r9, r0, r3, r9)
            if (r9 != r1) goto L42
            goto L76
        L42:
            l2.l r9 = (l2.l) r9
            java.util.List r2 = r9.f295200a
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L4c:
            if (r6 >= r4) goto L5a
            java.lang.Object r7 = r2.get(r6)
            l2.s r7 = (l2.s) r7
            r7.a()
            int r6 = r6 + 1
            goto L4c
        L5a:
            java.util.List r9 = r9.f295200a
            int r2 = r9.size()
            r4 = r5
        L61:
            if (r4 >= r2) goto L72
            java.lang.Object r6 = r9.get(r4)
            l2.s r6 = (l2.s) r6
            boolean r6 = r6.f295240d
            if (r6 == 0) goto L6f
            r5 = r3
            goto L72
        L6f:
            int r4 = r4 + 1
            goto L61
        L72:
            if (r5 != 0) goto L36
            oh5.f0 r1 = oh5.f0.f319900a
        L76:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.d4.a(l2.c, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004d -> B:18:0x0050). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(l2.c r10, l2.n r11, boolean r12, kotlin.coroutines.Continuation r13) {
        /*
            boolean r0 = r13 instanceof x0.o3
            if (r0 == 0) goto L13
            r0 = r13
            x0.o3 r0 = (x0.o3) r0
            int r1 = r0.f418900h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f418900h = r1
            goto L18
        L13:
            x0.o3 r0 = new x0.o3
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f418899g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f418900h
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            boolean r10 = r0.f418898f
            java.lang.Object r11 = r0.f418897e
            l2.n r11 = (l2.n) r11
            java.lang.Object r12 = r0.f418896d
            l2.c r12 = (l2.c) r12
            kotlin.ResultKt.throwOnFailure(r13)
            r9 = r12
            r12 = r10
            r10 = r9
            goto L50
        L34:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3c:
            kotlin.ResultKt.throwOnFailure(r13)
        L3f:
            r0.f418896d = r10
            r0.f418897e = r11
            r0.f418898f = r12
            r0.f418900h = r3
            l2.o0 r10 = (l2.o0) r10
            java.lang.Object r13 = r10.b(r11, r0)
            if (r13 != r1) goto L50
            return r1
        L50:
            l2.l r13 = (l2.l) r13
            java.util.List r2 = r13.f295200a
            int r4 = r2.size()
            r5 = 0
            r6 = r5
        L5a:
            if (r6 >= r4) goto L86
            java.lang.Object r7 = r2.get(r6)
            l2.s r7 = (l2.s) r7
            if (r12 == 0) goto L7b
            java.lang.String r8 = "<this>"
            kotlin.jvm.internal.o.g(r7, r8)
            boolean r8 = r7.b()
            if (r8 != 0) goto L79
            boolean r8 = r7.f295243g
            if (r8 != 0) goto L79
            boolean r7 = r7.f295240d
            if (r7 == 0) goto L79
            r7 = r3
            goto L7f
        L79:
            r7 = r5
            goto L7f
        L7b:
            boolean r7 = l2.m.a(r7)
        L7f:
            if (r7 != 0) goto L83
            r2 = r5
            goto L87
        L83:
            int r6 = r6 + 1
            goto L5a
        L86:
            r2 = r3
        L87:
            if (r2 == 0) goto L3f
            java.util.List r10 = r13.f295200a
            java.lang.Object r10 = r10.get(r5)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.d4.b(l2.c, l2.n, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object c(l2.a0 a0Var, di5.q qVar, di5.l lVar, Continuation continuation) {
        Object objB = u1.b(a0Var, new u3(new h2(a0Var), qVar, lVar, null), continuation);
        return objB == uh5.a.f373049d ? objB : oh5.f0.f319900a;
    }

    public static Object d(l2.a0 a0Var, di5.l lVar, di5.l lVar2, di5.q qVar, di5.l lVar3, Continuation continuation, int i16, Object obj) {
        di5.l lVar4 = (i16 & 1) != 0 ? null : lVar;
        di5.l lVar5 = (i16 & 2) != 0 ? null : lVar2;
        if ((i16 & 4) != 0) {
            qVar = f418702a;
        }
        Object objF = kotlinx.coroutines.y0.f(new b4(a0Var, qVar, lVar5, lVar4, (i16 & 8) != 0 ? null : lVar3, null), continuation);
        return objF == uh5.a.f373049d ? objF : oh5.f0.f319900a;
    }

    /* JADX WARN: Path cross not found for [B:42:0x009e, B:46:0x00b2], limit reached: 70 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b7 A[LOOP:2: B:39:0x0090->B:49:0x00b7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ec A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x00ca -> B:56:0x00cd). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object e(l2.c r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.d4.e(l2.c, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
