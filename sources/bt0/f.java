package bt0;

import com.tencent.mm.mj_template.test.TemplateTestUI;
import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes.dex */
public final class f extends l implements p {

    /* renamed from: d */
    public Object f17759d;

    /* renamed from: e */
    public int f17760e;

    /* renamed from: f */
    public final /* synthetic */ yr0.f f17761f;

    /* renamed from: g */
    public final /* synthetic */ TemplateTestUI f17762g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(yr0.f fVar, TemplateTestUI templateTestUI, Continuation continuation) {
        super(2, continuation);
        this.f17761f = fVar;
        this.f17762g = templateTestUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f17761f, this.f17762g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x006b  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f17760e
            oh5.f0 r2 = oh5.f0.f319900a
            com.tencent.mm.mj_template.test.TemplateTestUI r3 = r9.f17762g
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r1 == 0) goto L2c
            if (r1 == r6) goto L24
            if (r1 == r5) goto L20
            if (r1 != r4) goto L18
            kotlin.ResultKt.throwOnFailure(r10)
            goto L7f
        L18:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L20:
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L5a
            goto L55
        L24:
            java.lang.Object r1 = r9.f17759d
            com.tencent.mm.mj_template.test.TemplateTestUI r1 = (com.tencent.mm.mj_template.test.TemplateTestUI) r1
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Throwable -> L5a
            goto L3f
        L2c:
            kotlin.ResultKt.throwOnFailure(r10)
            yr0.f r10 = r9.f17761f
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L5a
            r9.f17759d = r3     // Catch: java.lang.Throwable -> L5a
            r9.f17760e = r6     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r10 = r10.c(r7, r9)     // Catch: java.lang.Throwable -> L5a
            if (r10 != r0) goto L3e
            return r0
        L3e:
            r1 = r3
        L3f:
            yr0.e r10 = (yr0.e) r10     // Catch: java.lang.Throwable -> L5a
            kotlinx.coroutines.o0 r6 = kotlinx.coroutines.p1.f293214a     // Catch: java.lang.Throwable -> L5a
            kotlinx.coroutines.f3 r6 = kotlinx.coroutines.internal.b0.f293133a     // Catch: java.lang.Throwable -> L5a
            bt0.d r8 = new bt0.d     // Catch: java.lang.Throwable -> L5a
            r8.<init>(r1, r10, r7)     // Catch: java.lang.Throwable -> L5a
            r9.f17759d = r7     // Catch: java.lang.Throwable -> L5a
            r9.f17760e = r5     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r10 = kotlinx.coroutines.l.g(r6, r8, r9)     // Catch: java.lang.Throwable -> L5a
            if (r10 != r0) goto L55
            return r0
        L55:
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r2)     // Catch: java.lang.Throwable -> L5a
            goto L65
        L5a:
            r10 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE
            java.lang.Object r10 = kotlin.ResultKt.createFailure(r10)
            java.lang.Object r10 = kotlin.Result.m311constructorimpl(r10)
        L65:
            java.lang.Throwable r1 = kotlin.Result.m314exceptionOrNullimpl(r10)
            if (r1 == 0) goto L7f
            kotlinx.coroutines.o0 r5 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r5 = kotlinx.coroutines.internal.b0.f293133a
            bt0.e r6 = new bt0.e
            r6.<init>(r3, r1, r7)
            r9.f17759d = r10
            r9.f17760e = r4
            java.lang.Object r10 = kotlinx.coroutines.l.g(r5, r6, r9)
            if (r10 != r0) goto L7f
            return r0
        L7f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: bt0.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
