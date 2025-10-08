package s85;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class b2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f353866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f353867e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f353868f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(String str, long j16, Continuation continuation) {
        super(2, continuation);
        this.f353867e = str;
        this.f353868f = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b2(this.f353867e, this.f353868f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r3.f353866d
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            kotlin.ResultKt.throwOnFailure(r4)
            goto L27
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L15:
            kotlin.ResultKt.throwOnFailure(r4)
            s85.a r4 = s85.i2.f353906c
            if (r4 == 0) goto L2a
            r3.f353866d = r2
            java.lang.String r1 = r3.f353867e
            java.lang.Object r4 = r4.w(r1, r3)
            if (r4 != r0) goto L27
            return r0
        L27:
            de4.r r4 = (de4.r) r4
            goto L2b
        L2a:
            r4 = 0
        L2b:
            com.tencent.mm.plugin.voipmp.platform.k r0 = s85.i2.f353905b
            if (r0 == 0) goto L34
            long r1 = r3.f353868f
            r0.q(r1, r4)
        L34:
            oh5.f0 r4 = oh5.f0.f319900a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: s85.b2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
