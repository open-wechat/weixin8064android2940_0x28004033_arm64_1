package i72;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class s3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f267931d;

    /* renamed from: e, reason: collision with root package name */
    public int f267932e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v3 f267933f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f267934g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(v3 v3Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f267933f = v3Var;
        this.f267934g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s3(this.f267933f, this.f267934g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b7  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f267932e
            r3 = 3
            r4 = 2
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L32
            if (r2 == r6) goto L2c
            if (r2 == r4) goto L23
            if (r2 != r3) goto L1b
            java.lang.Object r1 = r0.f267931d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r18)
            goto Ld1
        L1b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L23:
            java.lang.Object r2 = r0.f267931d
            m82.h r2 = (m82.h) r2
            kotlin.ResultKt.throwOnFailure(r18)
            goto Laf
        L2c:
            kotlin.ResultKt.throwOnFailure(r18)
            r2 = r18
            goto L8b
        L32:
            kotlin.ResultKt.throwOnFailure(r18)
            wq4.da2 r2 = new wq4.da2
            r2.<init>()
            wq4.mr1 r7 = new wq4.mr1
            r7.<init>()
            r8 = 0
            java.lang.String r9 = r0.f267934g
            r7.set(r8, r9)
            r2.set(r8, r7)
            wq4.ms0 r7 = new wq4.ms0
            r7.<init>()
            r9 = 21
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r7.set(r8, r9)
            byte[] r2 = r2.toByteArray()
            com.tencent.mm.protobuf.g r2 = com.tencent.mm.protobuf.g.b(r2)
            r7.set(r6, r2)
            rb2.f1 r2 = new rb2.f1
            i72.v3 r9 = r0.f267933f
            java.lang.Class<zd2.x0> r10 = zd2.x0.class
            androidx.lifecycle.c1 r11 = r9.business(r10)
            zd2.x0 r11 = (zd2.x0) r11
            wq4.jp1 r11 = r11.f444317q
            long r11 = r11.getLong(r8)
            androidx.lifecycle.c1 r8 = r9.business(r10)
            zd2.x0 r8 = (zd2.x0) r8
            long r13 = r8.f444313m
            r15 = 1
            r10 = r2
            r16 = r7
            r10.<init>(r11, r13, r15, r16)
            r0.f267932e = r6
            java.lang.Object r2 = m82.g.c(r2, r5, r0, r6, r5)
            if (r2 != r1) goto L8b
            return r1
        L8b:
            m82.h r2 = (m82.h) r2
            kotlinx.coroutines.o0 r6 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r6 = kotlinx.coroutines.internal.b0.f293133a
            boolean r7 = r2 instanceof m82.i
            if (r7 == 0) goto Laf
            if (r6 != 0) goto L9f
            th5.l r6 = r2.f303344a
            if (r6 != 0) goto L9f
            th5.l r6 = r17.getContext()
        L9f:
            i72.r3 r7 = new i72.r3
            r7.<init>(r2, r5)
            r0.f267931d = r2
            r0.f267932e = r4
            java.lang.Object r4 = kotlinx.coroutines.l.g(r6, r7, r0)
            if (r4 != r1) goto Laf
            return r1
        Laf:
            kotlinx.coroutines.o0 r4 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r4 = kotlinx.coroutines.internal.b0.f293133a
            boolean r6 = r2 instanceof m82.b
            if (r6 == 0) goto Ld1
            if (r4 != 0) goto Lc1
            th5.l r4 = r2.f303344a
            if (r4 != 0) goto Lc1
            th5.l r4 = r17.getContext()
        Lc1:
            i72.q3 r6 = new i72.q3
            r6.<init>(r2, r5)
            r0.f267931d = r2
            r0.f267932e = r3
            java.lang.Object r2 = kotlinx.coroutines.l.g(r4, r6, r0)
            if (r2 != r1) goto Ld1
            return r1
        Ld1:
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.s3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
