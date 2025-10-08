package u75;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class q2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f371128d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f371129e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f371130f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ byte[] f371131g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f371132h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(boolean z16, boolean z17, byte[] bArr, int i16, Continuation continuation) {
        super(2, continuation);
        this.f371129e = z16;
        this.f371130f = z17;
        this.f371131g = bArr;
        this.f371132h = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q2(this.f371129e, this.f371130f, this.f371131g, this.f371132h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f371128d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.ResultKt.throwOnFailure(r6)
            goto L51
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L18:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L46
        L1c:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = r5.f371129e
            if (r6 != 0) goto L31
            boolean r6 = r5.f371130f
            if (r6 != 0) goto L31
            gf5.gd0 r6 = new gf5.gd0
            r6.<init>()
            byte[] r1 = r5.f371131g
            r6.parseFrom(r1)
        L31:
            u75.t2 r6 = u75.t2.f371180d
            u75.t2.f371194u = r3
            kotlinx.coroutines.o0 r6 = kotlinx.coroutines.p1.f293216c
            u75.l2 r1 = new u75.l2
            r4 = 0
            r1.<init>(r4)
            r5.f371128d = r3
            java.lang.Object r6 = kotlinx.coroutines.l.g(r6, r1, r5)
            if (r6 != r0) goto L46
            return r0
        L46:
            u75.t2 r6 = u75.t2.f371180d
            r5.f371128d = r2
            java.lang.Object r6 = u75.t2.l(r6, r5)
            if (r6 != r0) goto L51
            return r0
        L51:
            u75.o6 r6 = u75.t2.f371185i
            if (r6 == 0) goto L56
            goto L57
        L56:
            r3 = 0
        L57:
            if (r3 == 0) goto L6e
            if (r6 == 0) goto L6b
            u75.p2 r0 = new u75.p2
            byte[] r1 = r5.f371131g
            boolean r2 = r5.f371129e
            int r3 = r5.f371132h
            boolean r4 = r5.f371130f
            r0.<init>(r1, r2, r3, r4)
            r6.c(r0)
        L6b:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        L6e:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "flutter plugin is null"
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: u75.q2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
