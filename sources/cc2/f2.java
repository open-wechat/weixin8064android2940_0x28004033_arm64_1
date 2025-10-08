package cc2;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class f2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f22234d;

    /* renamed from: e, reason: collision with root package name */
    public int f22235e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g2 f22236f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p8 f22237g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(g2 g2Var, p8 p8Var, Continuation continuation) {
        super(2, continuation);
        this.f22236f = g2Var;
        this.f22237g = p8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f2(this.f22236f, this.f22237g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f22235e
            cc2.p8 r2 = r8.f22237g
            cc2.d2 r3 = cc2.g2.f22260l
            r4 = 2
            r5 = 0
            r6 = 1
            cc2.g2 r7 = r8.f22236f
            if (r1 == 0) goto L27
            if (r1 == r6) goto L23
            if (r1 != r4) goto L1b
            java.lang.Object r0 = r8.f22234d
            cc2.g2 r0 = (cc2.g2) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L61
        L1b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L23:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L47
        L27:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.q2 r9 = r7.f22263i
            r1 = 0
            if (r9 == 0) goto L36
            boolean r9 = r9.a()
            if (r9 != r6) goto L36
            r1 = r6
        L36:
            if (r1 == 0) goto L49
            kotlinx.coroutines.q2 r9 = r7.f22263i
            if (r9 == 0) goto L47
            r8.f22235e = r6
            kotlinx.coroutines.b3 r9 = (kotlinx.coroutines.b3) r9
            java.lang.Object r9 = r9.S(r8)
            if (r9 != r0) goto L47
            return r0
        L47:
            r7.f22263i = r5
        L49:
            wq4.k21 r9 = r7.f22262h
            if (r9 != 0) goto L65
            com.tencent.mm.ui.MMActivity r9 = r2.f22521d
            java.lang.String r1 = np2.c.e(r9)
            r8.f22234d = r7
            r8.f22235e = r4
            java.lang.String r4 = "onItemClicked"
            java.lang.Object r9 = r3.b(r9, r4, r1, r8)
            if (r9 != r0) goto L60
            return r0
        L60:
            r0 = r7
        L61:
            wq4.k21 r9 = (wq4.k21) r9
            r0.f22262h = r9
        L65:
            com.tencent.mm.ui.MMActivity r9 = r2.f22521d
            wq4.k21 r0 = r7.f22262h
            if (r0 == 0) goto L73
            r1 = 4
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r1)
            wq4.sv1 r0 = (wq4.sv1) r0
            goto L74
        L73:
            r0 = r5
        L74:
            boolean r1 = r7.k()
            r3.e(r9, r0, r5, r1)
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: cc2.f2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
