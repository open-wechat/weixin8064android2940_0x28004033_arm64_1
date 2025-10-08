package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class y2 implements k {

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.c0 f293108d;

    /* renamed from: e */
    public final /* synthetic */ k f293109e;

    public y2(kotlin.jvm.internal.c0 c0Var, k kVar) {
        this.f293108d = c0Var;
        this.f293109e = kVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(int r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.x2
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.flow.x2 r0 = (kotlinx.coroutines.flow.x2) r0
            int r1 = r0.f293100f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f293100f = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.x2 r0 = new kotlinx.coroutines.flow.x2
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f293098d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f293100f
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L31
            if (r2 != r4) goto L29
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4b
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.ResultKt.throwOnFailure(r7)
            if (r6 <= 0) goto L4b
            kotlin.jvm.internal.c0 r6 = r5.f293108d
            boolean r7 = r6.f292771d
            if (r7 != 0) goto L4b
            r6.f292771d = r4
            kotlinx.coroutines.flow.s2 r6 = kotlinx.coroutines.flow.s2.START
            r0.f293100f = r4
            kotlinx.coroutines.flow.k r7 = r5.f293109e
            java.lang.Object r6 = r7.emit(r6, r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.y2.a(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.flow.k
    public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
        return a(((Number) obj).intValue(), continuation);
    }
}
