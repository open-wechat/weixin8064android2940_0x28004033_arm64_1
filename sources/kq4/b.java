package kq4;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f293642d;

    /* renamed from: e, reason: collision with root package name */
    public Object f293643e;

    /* renamed from: f, reason: collision with root package name */
    public Object f293644f;

    /* renamed from: g, reason: collision with root package name */
    public int f293645g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f293646h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d f293647i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ p f293648m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, d dVar, p pVar, Continuation continuation) {
        super(2, continuation);
        this.f293646h = str;
        this.f293647i = dVar;
        this.f293648m = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f293646h, this.f293647i, this.f293648m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.security.NoSuchAlgorithmException {
        /*
            r12 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r12.f293645g
            java.lang.String r2 = "getService(...)"
            r3 = 0
            java.lang.String r4 = r12.f293646h
            r5 = 2
            java.lang.Class<rt.b0> r6 = rt.b0.class
            r7 = 1
            r8 = 0
            if (r1 == 0) goto L31
            if (r1 == r7) goto L2d
            if (r1 != r5) goto L25
            java.lang.Object r0 = r12.f293644f
            kotlin.jvm.internal.h0 r0 = (kotlin.jvm.internal.h0) r0
            java.lang.Object r1 = r12.f293643e
            kotlin.jvm.internal.h0 r1 = (kotlin.jvm.internal.h0) r1
            java.lang.Object r4 = r12.f293642d
            java.lang.String r4 = (java.lang.String) r4
            kotlin.ResultKt.throwOnFailure(r13)
            goto La1
        L25:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L2d:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L45
        L31:
            kotlin.ResultKt.throwOnFailure(r13)
            bv4.m r13 = bv4.n0.c(r6)
            rt.b0 r13 = (rt.b0) r13
            r12.f293645g = r7
            wf1.p r13 = (wf1.p) r13
            java.lang.Object r13 = r13.Ma(r4, r12)
            if (r13 != r0) goto L45
            return r0
        L45:
            java.lang.String r13 = (java.lang.String) r13
            kotlin.jvm.internal.h0 r1 = new kotlin.jvm.internal.h0
            r1.<init>()
            boolean r9 = com.tencent.mm.vfs.w6.k(r13)
            if (r9 == 0) goto L5a
            r9 = 1080(0x438, float:1.513E-42)
            android.graphics.Bitmap r9 = com.tencent.mm.sdk.platformtools.x.e0(r13, r9, r9, r3)
            r1.f292782d = r9
        L5a:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "loadHdBitmap "
            r9.<init>(r10)
            java.lang.Object r10 = r1.f292782d
            if (r10 == 0) goto L67
            r10 = r7
            goto L68
        L67:
            r10 = 0
        L68:
            r9.append(r10)
            java.lang.String r10 = " && "
            r9.append(r10)
            r9.append(r13)
            java.lang.String r9 = r9.toString()
            java.lang.String r10 = "MicroMsg.LoadHdHeadUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r10, r9, r8)
            java.lang.Object r9 = r1.f292782d
            if (r9 != 0) goto La4
            bv4.m r9 = bv4.n0.c(r6)
            kotlin.jvm.internal.o.f(r9, r2)
            rt.b0 r9 = (rt.b0) r9
            r12.f293642d = r13
            r12.f293643e = r1
            r12.f293644f = r1
            r12.f293645g = r5
            r5 = 1036831949(0x3dcccccd, float:0.1)
            wf1.p r9 = (wf1.p) r9
            java.lang.Object r4 = r9.Pa(r4, r8, r5, r12)
            if (r4 != r0) goto L9d
            return r0
        L9d:
            r0 = r1
            r11 = r4
            r4 = r13
            r13 = r11
        La1:
            r0.f292782d = r13
            r13 = r4
        La4:
            java.lang.Object r0 = r1.f292782d
            if (r0 != 0) goto Lb7
            bv4.m r0 = bv4.n0.c(r6)
            kotlin.jvm.internal.o.f(r0, r2)
            rt.b0 r0 = (rt.b0) r0
            android.graphics.Bitmap r0 = rt.b0.Z9(r0, r3, r7, r8)
            r1.f292782d = r0
        Lb7:
            kq4.d r0 = r12.f293647i
            oh5.g r0 = r0.f293650d
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            com.tencent.mm.sdk.coroutines.LifecycleScope r0 = (com.tencent.mm.sdk.coroutines.LifecycleScope) r0
            kq4.a r2 = new kq4.a
            di5.p r3 = r12.f293648m
            r2.<init>(r3, r1, r13, r8)
            us4.i.c(r0, r8, r2, r7, r8)
            oh5.f0 r13 = oh5.f0.f319900a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: kq4.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
