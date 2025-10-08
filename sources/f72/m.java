package f72;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f226299d;

    /* renamed from: e */
    public int f226300e;

    /* renamed from: f */
    public final /* synthetic */ n f226301f;

    /* renamed from: g */
    public final /* synthetic */ long f226302g;

    /* renamed from: h */
    public final /* synthetic */ int f226303h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, long j16, int i16, Continuation continuation) {
        super(2, continuation);
        this.f226301f = nVar;
        this.f226302g = j16;
        this.f226303h = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f226301f, this.f226302g, this.f226303h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0090  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f226300e
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L30
            if (r2 == r5) goto L2a
            if (r2 == r4) goto L22
            if (r2 != r3) goto L1a
            java.lang.Object r1 = r0.f226299d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r21)
            goto Lac
        L1a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L22:
            java.lang.Object r2 = r0.f226299d
            m82.h r2 = (m82.h) r2
            kotlin.ResultKt.throwOnFailure(r21)
            goto L86
        L2a:
            kotlin.ResultKt.throwOnFailure(r21)
            r2 = r21
            goto L5e
        L30:
            kotlin.ResultKt.throwOnFailure(r21)
            g32.w0 r2 = new g32.w0
            r7 = 0
            r8 = 0
            android.content.Context r6 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r9 = "getContext(...)"
            kotlin.jvm.internal.o.f(r6, r9)
            java.lang.String r9 = np2.c.e(r6)
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 2043(0x7fb, float:2.863E-42)
            r19 = 0
            r6 = r2
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r0.f226300e = r5
            r6 = 0
            java.lang.Object r2 = m82.g.c(r2, r6, r0, r5, r6)
            if (r2 != r1) goto L5e
            return r1
        L5e:
            m82.h r2 = (m82.h) r2
            f72.n r8 = r0.f226301f
            long r9 = r0.f226302g
            int r11 = r0.f226303h
            boolean r5 = r2 instanceof m82.i
            if (r5 == 0) goto L86
            th5.l r5 = r2.f303344a
            if (r5 != 0) goto L72
            th5.l r5 = r20.getContext()
        L72:
            r12 = r5
            f72.l r13 = new f72.l
            r7 = 0
            r5 = r13
            r6 = r2
            r5.<init>(r6, r7, r8, r9, r11)
            r0.f226299d = r2
            r0.f226300e = r4
            java.lang.Object r4 = kotlinx.coroutines.l.g(r12, r13, r0)
            if (r4 != r1) goto L86
            return r1
        L86:
            f72.n r7 = r0.f226301f
            long r8 = r0.f226302g
            int r10 = r0.f226303h
            boolean r4 = r2 instanceof m82.b
            if (r4 == 0) goto Lac
            th5.l r4 = r2.f303344a
            if (r4 != 0) goto L98
            th5.l r4 = r20.getContext()
        L98:
            r11 = r4
            f72.k r12 = new f72.k
            r6 = 0
            r4 = r12
            r5 = r2
            r4.<init>(r5, r6, r7, r8, r10)
            r0.f226299d = r2
            r0.f226300e = r3
            java.lang.Object r2 = kotlinx.coroutines.l.g(r11, r12, r0)
            if (r2 != r1) goto Lac
            return r1
        Lac:
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: f72.m.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
