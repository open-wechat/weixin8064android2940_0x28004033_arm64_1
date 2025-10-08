package kotlinx.coroutines;

import java.lang.reflect.InvocationTargetException;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public abstract class m1 extends kotlinx.coroutines.scheduling.j {
    public int resumeMode;

    public m1(int i16) {
        super(0L, kotlinx.coroutines.scheduling.n.f293265f);
        this.resumeMode = i16;
    }

    public abstract void cancelCompletedResult$kotlinx_coroutines_core(Object obj, Throwable th6);

    public abstract Continuation getDelegate$kotlinx_coroutines_core();

    public Throwable getExceptionalResult$kotlinx_coroutines_core(Object obj) {
        d0 d0Var = obj instanceof d0 ? (d0) obj : null;
        if (d0Var != null) {
            return d0Var.f292820a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T getSuccessfulResult$kotlinx_coroutines_core(Object obj) {
        return obj;
    }

    public final void handleFatalException(Throwable th6, Throwable th7) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (th6 == null && th7 == null) {
            return;
        }
        if (th6 != null && th7 != null) {
            oh5.a.a(th6, th7);
        }
        if (th6 == null) {
            th6 = th7;
        }
        kotlin.jvm.internal.o.d(th6);
        t0.a(getDelegate$kotlinx_coroutines_core().getContext(), new a1("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th6));
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0089 A[Catch: all -> 0x00b4, DONT_GENERATE, TRY_LEAVE, TryCatch #1 {all -> 0x00b4, blocks: (B:58:0x0004, B:60:0x001b, B:82:0x0083, B:84:0x0089, B:92:0x00aa, B:95:0x00b3, B:94:0x00b0, B:63:0x0021, B:65:0x002f, B:72:0x003b, B:75:0x0047, B:77:0x004d, B:79:0x0066, B:80:0x0074), top: B:105:0x0004, inners: #2 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r13 = this;
            oh5.f0 r0 = oh5.f0.f319900a
            kotlinx.coroutines.scheduling.k r1 = r13.taskContext
            kotlin.coroutines.Continuation r2 = r13.getDelegate$kotlinx_coroutines_core()     // Catch: java.lang.Throwable -> Lb4
            kotlinx.coroutines.internal.DispatchedContinuation r2 = (kotlinx.coroutines.internal.DispatchedContinuation) r2     // Catch: java.lang.Throwable -> Lb4
            kotlin.coroutines.Continuation<T> r3 = r2.continuation     // Catch: java.lang.Throwable -> Lb4
            java.lang.Object r2 = r2.countOrElement     // Catch: java.lang.Throwable -> Lb4
            th5.l r4 = r3.getContext()     // Catch: java.lang.Throwable -> Lb4
            java.lang.Object r2 = kotlinx.coroutines.internal.r0.c(r4, r2)     // Catch: java.lang.Throwable -> Lb4
            kotlinx.coroutines.internal.l0 r5 = kotlinx.coroutines.internal.r0.f293172a     // Catch: java.lang.Throwable -> Lb4
            r6 = 0
            if (r2 == r5) goto L20
            kotlinx.coroutines.a4 r5 = kotlinx.coroutines.l0.c(r3, r4, r2)     // Catch: java.lang.Throwable -> Lb4
            goto L21
        L20:
            r5 = r6
        L21:
            th5.l r7 = r3.getContext()     // Catch: java.lang.Throwable -> La7
            java.lang.Object r8 = r13.takeState$kotlinx_coroutines_core()     // Catch: java.lang.Throwable -> La7
            java.lang.Throwable r9 = r13.getExceptionalResult$kotlinx_coroutines_core(r8)     // Catch: java.lang.Throwable -> La7
            if (r9 != 0) goto L44
            int r10 = r13.resumeMode     // Catch: java.lang.Throwable -> La7
            r11 = 1
            if (r10 == r11) goto L39
            r12 = 2
            if (r10 != r12) goto L38
            goto L39
        L38:
            r11 = 0
        L39:
            if (r11 == 0) goto L44
            kotlinx.coroutines.p2 r10 = kotlinx.coroutines.p2.f293217d     // Catch: java.lang.Throwable -> La7
            th5.i r7 = r7.get(r10)     // Catch: java.lang.Throwable -> La7
            kotlinx.coroutines.q2 r7 = (kotlinx.coroutines.q2) r7     // Catch: java.lang.Throwable -> La7
            goto L45
        L44:
            r7 = r6
        L45:
            if (r7 == 0) goto L64
            boolean r10 = r7.a()     // Catch: java.lang.Throwable -> La7
            if (r10 != 0) goto L64
            kotlinx.coroutines.b3 r7 = (kotlinx.coroutines.b3) r7     // Catch: java.lang.Throwable -> La7
            java.util.concurrent.CancellationException r7 = r7.C()     // Catch: java.lang.Throwable -> La7
            r13.cancelCompletedResult$kotlinx_coroutines_core(r8, r7)     // Catch: java.lang.Throwable -> La7
            kotlin.Result$Companion r8 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> La7
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r7)     // Catch: java.lang.Throwable -> La7
            java.lang.Object r7 = kotlin.Result.m311constructorimpl(r7)     // Catch: java.lang.Throwable -> La7
            r3.resumeWith(r7)     // Catch: java.lang.Throwable -> La7
            goto L81
        L64:
            if (r9 == 0) goto L74
            kotlin.Result$Companion r7 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> La7
            java.lang.Object r7 = kotlin.ResultKt.createFailure(r9)     // Catch: java.lang.Throwable -> La7
            java.lang.Object r7 = kotlin.Result.m311constructorimpl(r7)     // Catch: java.lang.Throwable -> La7
            r3.resumeWith(r7)     // Catch: java.lang.Throwable -> La7
            goto L81
        L74:
            kotlin.Result$Companion r7 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> La7
            java.lang.Object r7 = r13.getSuccessfulResult$kotlinx_coroutines_core(r8)     // Catch: java.lang.Throwable -> La7
            java.lang.Object r7 = kotlin.Result.m311constructorimpl(r7)     // Catch: java.lang.Throwable -> La7
            r3.resumeWith(r7)     // Catch: java.lang.Throwable -> La7
        L81:
            if (r5 == 0) goto L89
            boolean r3 = r5.k0()     // Catch: java.lang.Throwable -> Lb4
            if (r3 == 0) goto L8c
        L89:
            kotlinx.coroutines.internal.r0.a(r4, r2)     // Catch: java.lang.Throwable -> Lb4
        L8c:
            r1.getClass()     // Catch: java.lang.Throwable -> L94
            java.lang.Object r0 = kotlin.Result.m311constructorimpl(r0)     // Catch: java.lang.Throwable -> L94
            goto L9f
        L94:
            r0 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m311constructorimpl(r0)
        L9f:
            java.lang.Throwable r0 = kotlin.Result.m314exceptionOrNullimpl(r0)
            r13.handleFatalException(r6, r0)
            goto Ld1
        La7:
            r3 = move-exception
            if (r5 == 0) goto Lb0
            boolean r5 = r5.k0()     // Catch: java.lang.Throwable -> Lb4
            if (r5 == 0) goto Lb3
        Lb0:
            kotlinx.coroutines.internal.r0.a(r4, r2)     // Catch: java.lang.Throwable -> Lb4
        Lb3:
            throw r3     // Catch: java.lang.Throwable -> Lb4
        Lb4:
            r2 = move-exception
            kotlin.Result$Companion r3 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> Lbf
            r1.getClass()     // Catch: java.lang.Throwable -> Lbf
            java.lang.Object r0 = kotlin.Result.m311constructorimpl(r0)     // Catch: java.lang.Throwable -> Lbf
            goto Lca
        Lbf:
            r0 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m311constructorimpl(r0)
        Lca:
            java.lang.Throwable r0 = kotlin.Result.m314exceptionOrNullimpl(r0)
            r13.handleFatalException(r2, r0)
        Ld1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.m1.run():void");
    }

    public abstract Object takeState$kotlinx_coroutines_core();
}
