package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ki extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f431114d;

    /* renamed from: e, reason: collision with root package name */
    public int f431115e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ti f431116f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f431117g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ki(ti tiVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f431116f = tiVar;
        this.f431117g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ki(this.f431116f, this.f431117g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ki) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bb  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f431115e
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r0 = r13.f431114d
            y62.ti r0 = (y62.ti) r0
            kotlin.ResultKt.throwOnFailure(r14)
            goto L4a
        L11:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L19:
            kotlin.ResultKt.throwOnFailure(r14)
            y62.ti r14 = r13.f431116f
            z52.h r5 = r14.f431806n
            r1 = 0
            if (r5 == 0) goto L29
            wq4.s56 r3 = r5.S0()
            r6 = r3
            goto L2a
        L29:
            r6 = r1
        L2a:
            java.lang.String r7 = r13.f431117g
            if (r5 == 0) goto Ld1
            if (r6 == 0) goto Ld1
            qb2.dd r3 = r14.C3()
            if (r3 == 0) goto L4e
            android.content.Context r4 = r14.B3()
            r13.f431114d = r14
            r13.f431115e = r2
            qb2.e4 r3 = (qb2.e4) r3
            r8 = r13
            java.lang.Object r1 = r3.o0(r4, r5, r6, r7, r8)
            if (r1 != r0) goto L48
            return r0
        L48:
            r0 = r14
            r14 = r1
        L4a:
            r1 = r14
            wq4.o32 r1 = (wq4.o32) r1
            r14 = r0
        L4e:
            if (r1 == 0) goto Lbb
            android.view.View r0 = r14.f431809q
            if (r0 == 0) goto L57
            r0.performClick()
        L57:
            qb2.nc r0 = qb2.nc.f334681a
            tb2.e r0 = qb2.nc.E
            if (r0 == 0) goto Ld1
            rb2.r r12 = new rb2.r
            java.lang.Class<zd2.x0> r1 = zd2.x0.class
            androidx.lifecycle.c1 r2 = r0.a(r1)
            zd2.x0 r2 = (zd2.x0) r2
            wq4.jp1 r2 = r2.f444317q
            r3 = 0
            long r2 = r2.getLong(r3)
            androidx.lifecycle.c1 r4 = r0.a(r1)
            zd2.x0 r4 = (zd2.x0) r4
            long r4 = r4.f444313m
            androidx.lifecycle.c1 r6 = r0.a(r1)
            zd2.x0 r6 = (zd2.x0) r6
            java.lang.String r6 = r6.f444321u
            android.content.Context r7 = r14.B3()
            java.lang.String r7 = np2.c.e(r7)
            r8 = 0
            androidx.lifecycle.c1 r1 = r0.a(r1)
            zd2.x0 r1 = (zd2.x0) r1
            byte[] r9 = r1.f444314n
            md2.k4 r1 = md2.k4.f304092a
            int r10 = r1.e0(r0)
            r11 = 1
            r1 = r12
            r1.<init>(r2, r4, r6, r7, r8, r9, r10, r11)
            ma5.g r0 = r12.j()
            y62.ji r1 = new y62.ji
            r1.<init>(r14)
            r0.K(r1)
            r14.B3()
            android.content.Context r1 = r14.B3()
            boolean r1 = r1 instanceof com.tencent.mm.ui.MMActivity
            if (r1 == 0) goto Ld1
            android.content.Context r14 = r14.B3()
            com.tencent.mm.ui.MMActivity r14 = (com.tencent.mm.ui.MMActivity) r14
            r0.m(r14)
            goto Ld1
        Lbb:
            android.content.Context r0 = r14.B3()
            android.content.Context r14 = r14.B3()
            android.content.res.Resources r14 = r14.getResources()
            r1 = 2131763842(0x7f102282, float:1.91588E38)
            java.lang.String r14 = r14.getString(r1)
            tw4.u7.g(r0, r14)
        Ld1:
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.ki.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
