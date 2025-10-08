package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class wh extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f432069d;

    /* renamed from: e */
    public int f432070e;

    /* renamed from: f */
    public final /* synthetic */ ti f432071f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wh(ti tiVar, Continuation continuation) {
        super(2, continuation);
        this.f432071f = tiVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new wh(this.f432071f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((wh) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00cd  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f432070e
            r2 = 1
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            java.lang.Object r0 = r13.f432069d
            y62.ti r0 = (y62.ti) r0
            kotlin.ResultKt.throwOnFailure(r14)
            goto L46
        L11:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L19:
            kotlin.ResultKt.throwOnFailure(r14)
            y62.ti r14 = r13.f432071f
            z52.h r1 = r14.f431806n
            r3 = 0
            if (r1 == 0) goto L28
            wq4.s56 r4 = r1.S0()
            goto L29
        L28:
            r4 = r3
        L29:
            if (r1 == 0) goto Le3
            if (r4 == 0) goto Le3
            qb2.dd r5 = r14.C3()
            if (r5 == 0) goto L4a
            android.content.Context r3 = r14.B3()
            r13.f432069d = r14
            r13.f432070e = r2
            qb2.e4 r5 = (qb2.e4) r5
            java.lang.Object r1 = r5.n(r3, r1, r4, r13)
            if (r1 != r0) goto L44
            return r0
        L44:
            r0 = r14
            r14 = r1
        L46:
            r3 = r14
            wq4.o32 r3 = (wq4.o32) r3
            r14 = r0
        L4a:
            if (r3 == 0) goto Lcd
            android.view.View r0 = r14.f431809q
            if (r0 == 0) goto L53
            r0.performClick()
        L53:
            android.content.Context r0 = r14.B3()
            android.content.Context r1 = r14.B3()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131763846(0x7f102286, float:1.9158809E38)
            java.lang.String r1 = r1.getString(r2)
            tw4.u7.h(r0, r1)
            qb2.nc r0 = qb2.nc.f334681a
            tb2.e r0 = qb2.nc.E
            if (r0 == 0) goto Le3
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
            y62.vh r1 = new y62.vh
            r1.<init>(r14)
            r0.K(r1)
            r14.B3()
            android.content.Context r1 = r14.B3()
            boolean r1 = r1 instanceof com.tencent.mm.ui.MMActivity
            if (r1 == 0) goto Le3
            android.content.Context r14 = r14.B3()
            com.tencent.mm.ui.MMActivity r14 = (com.tencent.mm.ui.MMActivity) r14
            r0.m(r14)
            goto Le3
        Lcd:
            android.content.Context r0 = r14.B3()
            android.content.Context r14 = r14.B3()
            android.content.res.Resources r14 = r14.getResources()
            r1 = 2131763845(0x7f102285, float:1.9158807E38)
            java.lang.String r14 = r14.getString(r1)
            tw4.u7.g(r0, r14)
        Le3:
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.wh.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
