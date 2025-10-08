package wd2;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class z0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f391201d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x3 f391202e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f391203f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f391204g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(x3 x3Var, int i16, String str, Continuation continuation) {
        super(2, continuation);
        this.f391202e = x3Var;
        this.f391203f = i16;
        this.f391204g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z0(this.f391202e, this.f391203f, this.f391204g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0088  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws android.content.res.Resources.NotFoundException {
        /*
            r11 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r11.f391201d
            wd2.x3 r2 = r11.f391202e
            int r3 = r11.f391203f
            r4 = 1
            if (r1 == 0) goto L19
            if (r1 != r4) goto L11
            kotlin.ResultKt.throwOnFailure(r12)
            goto L77
        L11:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L19:
            kotlin.ResultKt.throwOnFailure(r12)
            android.app.Activity r12 = r2.getContext()
            java.lang.String r1 = "context"
            kotlin.jvm.internal.o.g(r12, r1)
            d05.z r1 = d05.z.f207384a
            boolean r5 = r12 instanceof androidx.appcompat.app.AppCompatActivity
            if (r5 == 0) goto L90
            androidx.appcompat.app.AppCompatActivity r12 = (androidx.appcompat.app.AppCompatActivity) r12
            d05.v r12 = r1.a(r12)
            java.lang.Class<p62.o8> r1 = p62.o8.class
            androidx.lifecycle.c1 r12 = r12.a(r1)
            java.lang.String r1 = "get(...)"
            kotlin.jvm.internal.o.f(r12, r1)
            p62.l8 r12 = (p62.l8) r12
            int r1 = r12.f324944w1
            if (r1 != r4) goto L64
            p62.pb r0 = p62.pb.f325059a
            wq4.ey1 r0 = r0.b(r3)
            if (r0 != 0) goto L4f
            wq4.ey1 r0 = new wq4.ey1
            r0.<init>()
        L4f:
            r12.j4(r0)
            kotlinx.coroutines.x0 r5 = kotlinx.coroutines.y0.b()
            r6 = 0
            r7 = 0
            p62.x7 r8 = new p62.x7
            r0 = 0
            r8.<init>(r12, r4, r0)
            r9 = 3
            r10 = 0
            kotlinx.coroutines.l.d(r5, r6, r7, r8, r9, r10)
            goto L8d
        L64:
            java.lang.String r12 = r11.f391204g
            boolean r1 = com.tencent.mm.vfs.w6.k(r12)
            if (r1 == 0) goto L7c
            md2.j0 r1 = md2.j0.f304071a
            r11.f391201d = r4
            java.lang.Object r12 = r1.b(r12, r11)
            if (r12 != r0) goto L77
            return r0
        L77:
            java.lang.String r12 = (java.lang.String) r12
            if (r12 != 0) goto L80
            goto L7e
        L7c:
            if (r12 != 0) goto L80
        L7e:
            java.lang.String r12 = ""
        L80:
            boolean r0 = r2.W1
            if (r0 == 0) goto L88
            r2.G3(r12, r3)
            goto L8d
        L88:
            int r0 = r2.I1
            r2.F3(r0, r12, r3)
        L8d:
            oh5.f0 r12 = oh5.f0.f319900a
            return r12
        L90:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r12.<init>(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.z0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
