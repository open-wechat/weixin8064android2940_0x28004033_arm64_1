package u75;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class h1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f370981d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f370982e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f370983f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f370984g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f370985h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(List list, boolean z16, String str, boolean z17, Continuation continuation) {
        super(2, continuation);
        this.f370982e = list;
        this.f370983f = z16;
        this.f370984g = str;
        this.f370985h = z17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h1(this.f370982e, this.f370983f, this.f370984g, this.f370985h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r5.f370981d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3f
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L18:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L34
        L1c:
            kotlin.ResultKt.throwOnFailure(r6)
            u75.t2 r6 = u75.t2.f371180d
            u75.t2.f371194u = r3
            kotlinx.coroutines.o0 r6 = kotlinx.coroutines.p1.f293216c
            u75.e1 r1 = new u75.e1
            r4 = 0
            r1.<init>(r4)
            r5.f370981d = r3
            java.lang.Object r6 = kotlinx.coroutines.l.g(r6, r1, r5)
            if (r6 != r0) goto L34
            return r0
        L34:
            u75.t2 r6 = u75.t2.f371180d
            r5.f370981d = r2
            java.lang.Object r6 = u75.t2.l(r6, r5)
            if (r6 != r0) goto L3f
            return r0
        L3f:
            u75.o6 r6 = u75.t2.f371185i
            if (r6 == 0) goto L44
            goto L45
        L44:
            r3 = 0
        L45:
            if (r3 == 0) goto L5c
            if (r6 == 0) goto L59
            u75.g1 r0 = new u75.g1
            java.util.List r1 = r5.f370982e
            boolean r2 = r5.f370983f
            java.lang.String r3 = r5.f370984g
            boolean r4 = r5.f370985h
            r0.<init>(r1, r2, r3, r4)
            r6.c(r0)
        L59:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        L5c:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "flutter plugin is null"
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: u75.h1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
