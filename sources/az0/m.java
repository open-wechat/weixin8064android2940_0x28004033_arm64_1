package az0;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f10408d;

    /* renamed from: e */
    public final /* synthetic */ p f10409e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar, Continuation continuation) {
        super(2, continuation);
        this.f10409e = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f10409e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00aa A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f10408d
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            az0.p r6 = r8.f10409e
            if (r1 == 0) goto L28
            if (r1 == r4) goto L24
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            kotlin.ResultKt.throwOnFailure(r9)
            goto Lab
        L17:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1f:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L99
        L24:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L62
        L28:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Class<az0.c> r9 = az0.c.class
            az0.x r9 = r6.a(r9)
            az0.c r9 = (az0.c) r9
            kotlinx.coroutines.q2 r9 = r9.f10389g
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r7 = "first play to check parse job: "
            r1.<init>(r7)
            if (r9 == 0) goto L4a
            r7 = r9
            kotlinx.coroutines.a r7 = (kotlinx.coroutines.a) r7
            boolean r7 = r7.a()
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            goto L4b
        L4a:
            r7 = r5
        L4b:
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            r6.f(r1)
            if (r9 == 0) goto L62
            r8.f10408d = r4
            kotlinx.coroutines.b3 r9 = (kotlinx.coroutines.b3) r9
            java.lang.Object r9 = r9.S(r8)
            if (r9 != r0) goto L62
            return r0
        L62:
            java.lang.Class<az0.w> r9 = az0.w.class
            az0.x r9 = r6.a(r9)
            az0.w r9 = (az0.w) r9
            kotlinx.coroutines.q2 r9 = r9.f10442g
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "first play to check loadBitmapJob: "
            r1.<init>(r4)
            if (r9 == 0) goto L81
            r4 = r9
            kotlinx.coroutines.a r4 = (kotlinx.coroutines.a) r4
            boolean r4 = r4.a()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            goto L82
        L81:
            r4 = r5
        L82:
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            r6.f(r1)
            if (r9 == 0) goto L99
            r8.f10408d = r3
            kotlinx.coroutines.b3 r9 = (kotlinx.coroutines.b3) r9
            java.lang.Object r9 = r9.S(r8)
            if (r9 != r0) goto L99
            return r0
        L99:
            kotlinx.coroutines.o0 r9 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r9 = kotlinx.coroutines.internal.b0.f293133a
            az0.l r1 = new az0.l
            r1.<init>(r6, r5)
            r8.f10408d = r2
            java.lang.Object r9 = kotlinx.coroutines.l.g(r9, r1, r8)
            if (r9 != r0) goto Lab
            return r0
        Lab:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: az0.m.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
