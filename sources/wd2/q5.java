package wd2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class q5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f391044d;

    /* renamed from: e */
    public int f391045e;

    /* renamed from: f */
    public /* synthetic */ Object f391046f;

    /* renamed from: g */
    public final /* synthetic */ kotlinx.coroutines.e1 f391047g;

    /* renamed from: h */
    public final /* synthetic */ t5 f391048h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(kotlinx.coroutines.e1 e1Var, t5 t5Var, Continuation continuation) {
        super(2, continuation);
        this.f391047g = e1Var;
        this.f391048h = t5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        q5 q5Var = new q5(this.f391047g, this.f391048h, continuation);
        q5Var.f391046f = obj;
        return q5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0099  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws org.json.JSONException {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f391045e
            r2 = 2
            r3 = 1
            wd2.t5 r4 = r13.f391048h
            r5 = 0
            if (r1 == 0) goto L2f
            if (r1 == r3) goto L23
            if (r1 != r2) goto L1b
            java.lang.Object r0 = r13.f391044d
            wq4.a21 r0 = (wq4.a21) r0
            java.lang.Object r1 = r13.f391046f
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r14)
            goto L68
        L1b:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L23:
            java.lang.Object r1 = r13.f391044d
            kotlinx.coroutines.e1 r1 = (kotlinx.coroutines.e1) r1
            java.lang.Object r3 = r13.f391046f
            kotlinx.coroutines.x0 r3 = (kotlinx.coroutines.x0) r3
            kotlin.ResultKt.throwOnFailure(r14)
            goto L56
        L2f:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r14 = r13.f391046f
            kotlinx.coroutines.x0 r14 = (kotlinx.coroutines.x0) r14
            r7 = 0
            r8 = 0
            wd2.p5 r9 = new wd2.p5
            r9.<init>(r4, r5)
            r10 = 3
            r11 = 0
            r6 = r14
            kotlinx.coroutines.e1 r1 = kotlinx.coroutines.l.b(r6, r7, r8, r9, r10, r11)
            r13.f391046f = r14
            r13.f391044d = r1
            r13.f391045e = r3
            kotlinx.coroutines.e1 r3 = r13.f391047g
            java.lang.Object r3 = r3.f(r13)
            if (r3 != r0) goto L53
            return r0
        L53:
            r12 = r3
            r3 = r14
            r14 = r12
        L56:
            wq4.a21 r14 = (wq4.a21) r14
            r13.f391046f = r3
            r13.f391044d = r14
            r13.f391045e = r2
            java.lang.Object r1 = r1.f(r13)
            if (r1 != r0) goto L65
            return r0
        L65:
            r0 = r14
            r14 = r1
            r1 = r3
        L68:
            wq4.l51 r14 = (wq4.l51) r14
            boolean r1 = kotlinx.coroutines.y0.h(r1)
            oh5.f0 r2 = oh5.f0.f319900a
            if (r1 == 0) goto Lbd
            boolean r1 = r4.E
            if (r1 == 0) goto L77
            goto Lbd
        L77:
            if (r0 == 0) goto L8e
            r1 = 21
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r1)
            wq4.nx3 r0 = (wq4.nx3) r0
            if (r0 == 0) goto L8e
            r1 = 0
            long r0 = r0.getLong(r1)
            java.lang.Long r3 = new java.lang.Long
            r3.<init>(r0)
            goto L8f
        L8e:
            r3 = r5
        L8f:
            java.lang.String r0 = "FinderLiveVisitorAfterPagePlugin"
            if (r3 != 0) goto L99
            java.lang.String r14 = "display flag is null!!"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r14, r5)
            return r2
        L99:
            long r6 = r3.longValue()
            int r1 = (int) r6
            r3 = 8
            boolean r1 = ah0.v.y(r1, r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "can show shop window = "
            r3.<init>(r6)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r3, r5)
            if (r1 != 0) goto Lb8
            return r2
        Lb8:
            com.tencent.mm.plugin.finder.live.widget.f3 r0 = r4.f391111y
            r0.b(r14)
        Lbd:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.q5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
