package p62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class w7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f325199d;

    /* renamed from: e, reason: collision with root package name */
    public int f325200e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l8 f325201f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f325202g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7(l8 l8Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f325201f = l8Var;
        this.f325202g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w7(this.f325201f, this.f325202g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b7  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws android.content.res.Resources.NotFoundException {
        /*
            r16 = this;
            r0 = r16
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f325200e
            r3 = 0
            boolean r4 = r0.f325202g
            r5 = 2
            r6 = 1
            r7 = 0
            p62.l8 r8 = r0.f325201f
            if (r2 == 0) goto L2d
            if (r2 == r6) goto L22
            if (r2 != r5) goto L1a
            kotlin.ResultKt.throwOnFailure(r17)
            r2 = r17
            goto L73
        L1a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L22:
            java.lang.Object r2 = r0.f325199d
            p62.l8 r2 = (p62.l8) r2
            kotlin.ResultKt.throwOnFailure(r17)
            r9 = r2
            r2 = r17
            goto L48
        L2d:
            kotlin.ResultKt.throwOnFailure(r17)
            java.lang.String r2 = r8.f324932q1
            boolean r2 = com.tencent.mm.vfs.w6.k(r2)
            if (r2 == 0) goto L4b
            md2.j0 r2 = md2.j0.f304071a
            java.lang.String r9 = r8.f324932q1
            r0.f325199d = r8
            r0.f325200e = r6
            java.lang.Object r2 = r2.b(r9, r0)
            if (r2 != r1) goto L47
            return r1
        L47:
            r9 = r8
        L48:
            java.lang.String r2 = (java.lang.String) r2
            goto L4e
        L4b:
            java.lang.String r2 = r8.f324932q1
            r9 = r8
        L4e:
            r9.h4(r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r9 = "REQUEST_CODE_CROP_IMAGE uploadImage result: "
            r2.<init>(r9)
            java.lang.String r9 = r8.f324932q1
            r2.append(r9)
            java.lang.String r2 = r2.toString()
            java.lang.String r9 = "FinderLiveNoticeQRCodeUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r9, r2, r7)
            if (r4 != 0) goto L80
            r0.f325199d = r7
            r0.f325200e = r5
            java.lang.Object r2 = p62.l8.G3(r8, r3, r0, r6, r7)
            if (r2 != r1) goto L73
            return r1
        L73:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r1 = r2.booleanValue()
            if (r1 == 0) goto L7c
            goto L80
        L7c:
            r8.M3()
            goto Lbf
        L80:
            java.lang.String r1 = r8.f324949y0
            java.lang.String r2 = r8.f324932q1
            boolean r1 = kotlin.jvm.internal.o.b(r1, r2)
            if (r1 != 0) goto La9
            java.lang.Class<pp2.qa> r1 = pp2.qa.class
            bv4.m r1 = bv4.n0.c(r1)
            java.lang.String r2 = "getService(...)"
            kotlin.jvm.internal.o.f(r1, r2)
            r9 = r1
            pp2.qa r9 = (pp2.qa) r9
            yc2.t2 r10 = yc2.t2.f434541p
            java.lang.String r11 = ""
            p62.ob r1 = r8.f324936s1
            java.lang.String r12 = r1.b()
            r13 = 0
            r14 = 8
            r15 = 0
            pp2.qa.fb(r9, r10, r11, r12, r13, r14, r15)
        La9:
            java.lang.String r1 = r8.f324932q1
            r8.f324949y0 = r1
            int r1 = r8.f324929p0
            r8.f324946x0 = r1
            if (r4 == 0) goto Lb7
            r1 = 3
            r8.f324944w1 = r1
            goto Lb9
        Lb7:
            r8.f324944w1 = r5
        Lb9:
            r8.f4(r6)
            r8.d4()
        Lbf:
            p62.l8.l4(r8, r3, r7, r5, r7)
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p62.w7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
