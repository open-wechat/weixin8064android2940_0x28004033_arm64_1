package x72;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import qb2.cd;

/* loaded from: classes3.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f421192d;

    /* renamed from: e */
    public final /* synthetic */ h f421193e;

    /* renamed from: f */
    public final /* synthetic */ cd f421194f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h hVar, cd cdVar, Continuation continuation) {
        super(2, continuation);
        this.f421193e = hVar;
        this.f421194f = cdVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f421193e, this.f421194f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0082 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f421192d
            oh5.f0 r2 = oh5.f0.f319900a
            qb2.cd r3 = r9.f421194f
            r4 = 1
            x72.h r5 = r9.f421193e
            if (r1 == 0) goto L1b
            if (r1 != r4) goto L13
            kotlin.ResultKt.throwOnFailure(r10)
            goto L83
        L13:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1b:
            kotlin.ResultKt.throwOnFailure(r10)
            com.tencent.mm.sdk.platformtools.e4 r10 = r5.f421210q
            r10.d()
            android.widget.ImageView r10 = r5.f421208o
            wq4.wj1 r1 = r3.f334246d
            if (r1 == 0) goto L2f
            java.lang.String r1 = r1.getString(r4)
            if (r1 != 0) goto L31
        L2f:
            java.lang.String r1 = ""
        L31:
            r9.f421192d = r4
            r5.getClass()
            if (r10 != 0) goto L39
            goto L7f
        L39:
            th5.n r4 = new th5.n
            kotlin.coroutines.Continuation r6 = uh5.f.b(r9)
            r4.<init>(r6)
            d05.u r6 = d05.u.f207372a
            java.lang.Class<pp2.f5> r7 = pp2.f5.class
            d05.v r6 = r6.e(r7)
            java.lang.Class<oe2.r4> r7 = oe2.r4.class
            d05.c r6 = r6.c(r7)
            oe2.r4 r6 = (oe2.r4) r6
            oe2.p3 r6 = (oe2.p3) r6
            oh5.g r6 = r6.H
            oh5.n r6 = (oh5.n) r6
            java.lang.Object r6 = r6.getValue()
            ij0.e r6 = (ij0.e) r6
            oe2.m1 r7 = new oe2.m1
            r7.<init>(r6)
            oe2.z3 r6 = new oe2.z3
            com.tencent.mm.plugin.finder.storage.f40 r8 = com.tencent.mm.plugin.finder.storage.f40.f119622f
            r6.<init>(r1, r8)
            gj0.c r6 = r7.a(r6)
            x72.f r7 = new x72.f
            r7.<init>(r10, r5, r1, r4)
            r6.f247285d = r7
            r6.f()
            java.lang.Object r10 = r4.a()
            if (r10 != r0) goto L7f
            goto L80
        L7f:
            r10 = r2
        L80:
            if (r10 != r0) goto L83
            return r0
        L83:
            int r10 = r3.f334244b
            r5.getClass()
            int r0 = nt0.kc.e()
            r1 = 0
            if (r0 <= r10) goto L91
            r3 = r1
            goto L93
        L91:
            int r3 = r10 - r0
        L93:
            r5.f421209p = r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "server time = "
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = ", expire time = "
            r3.append(r0)
            r3.append(r10)
            java.lang.String r10 = ", set remaining time to "
            r3.append(r10)
            int r10 = r5.f421209p
            r3.append(r10)
            java.lang.String r10 = r3.toString()
            r0 = 0
            java.lang.String r3 = r5.f421206m
            com.tencent.mm.sdk.platformtools.m2.j(r3, r10, r0)
            android.view.ViewGroup r10 = r5.f421207n
            if (r10 != 0) goto Lc0
            goto Lc3
        Lc0:
            r10.setVisibility(r1)
        Lc3:
            com.tencent.mm.sdk.platformtools.e4 r10 = r5.f421210q
            r0 = 1000(0x3e8, double:4.94E-321)
            r10.c(r0, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: x72.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
