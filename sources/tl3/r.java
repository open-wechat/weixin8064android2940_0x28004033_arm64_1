package tl3;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f365567d;

    /* renamed from: e, reason: collision with root package name */
    public Object f365568e;

    /* renamed from: f, reason: collision with root package name */
    public int f365569f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f365570g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Continuation f365571h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Continuation continuation, Continuation continuation2) {
        super(2, continuation2);
        this.f365571h = continuation;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        r rVar = new r(this.f365571h, continuation);
        rVar.f365570g = obj;
        return rVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f365569f
            kotlin.coroutines.Continuation r2 = r10.f365571h
            r3 = 1
            if (r1 == 0) goto L23
            if (r1 != r3) goto L1b
            java.lang.Object r0 = r10.f365568e
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            java.lang.Object r1 = r10.f365567d
            cm3.i r1 = (cm3.i) r1
            java.lang.Object r3 = r10.f365570g
            kotlinx.coroutines.x0 r3 = (kotlinx.coroutines.x0) r3
            kotlin.ResultKt.throwOnFailure(r11)
            goto L56
        L1b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L23:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r11 = r10.f365570g
            kotlinx.coroutines.x0 r11 = (kotlinx.coroutines.x0) r11
            tl3.f0 r1 = tl3.f0.f365501a
            androidx.lifecycle.j0 r1 = tl3.f0.f365504d
            java.lang.Object r1 = r1.getValue()
            cm3.i r1 = (cm3.i) r1
            if (r1 == 0) goto L68
            tl3.s r4 = tl3.u.f365573f
            r10.f365570g = r11
            r10.f365567d = r1
            r10.f365568e = r2
            r10.f365569f = r3
            java.lang.String r6 = nt0.w1.s()
            java.lang.String r11 = "getUsernameFromUserInfo(...)"
            kotlin.jvm.internal.o.f(r6, r11)
            r7 = 0
            java.lang.String r8 = ""
            r5 = r1
            r9 = r10
            java.lang.Object r11 = r4.e(r5, r6, r7, r8, r9)
            if (r11 != r0) goto L55
            return r0
        L55:
            r0 = r2
        L56:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r11)
            java.lang.Object r11 = kotlin.Result.m311constructorimpl(r11)
            r0.resumeWith(r11)
            goto L69
        L68:
            r1 = 0
        L69:
            if (r1 != 0) goto L76
            kotlin.Result$Companion r11 = kotlin.Result.INSTANCE
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            java.lang.Object r11 = kotlin.Result.m311constructorimpl(r11)
            r2.resumeWith(r11)
        L76:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: tl3.r.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
