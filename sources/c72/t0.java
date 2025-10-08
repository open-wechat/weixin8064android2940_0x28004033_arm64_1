package c72;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f20160d;

    /* renamed from: e, reason: collision with root package name */
    public int f20161e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f20162f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(y0 y0Var, Continuation continuation) {
        super(2, continuation);
        this.f20162f = y0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t0(this.f20162f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bb A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws org.json.JSONException {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f20161e
            java.lang.String r2 = "maas_confirm"
            java.lang.String r3 = ""
            r4 = 3
            r5 = 2
            r6 = 1
            c72.y0 r7 = r10.f20162f
            if (r1 == 0) goto L32
            if (r1 == r6) goto L2a
            if (r1 == r5) goto L22
            if (r1 != r4) goto L1a
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lbc
        L1a:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L22:
            java.lang.Object r1 = r10.f20160d
            java.lang.String r1 = (java.lang.String) r1
            kotlin.ResultKt.throwOnFailure(r11)
            goto L61
        L2a:
            java.lang.Object r1 = r10.f20160d
            java.lang.String r1 = (java.lang.String) r1
            kotlin.ResultKt.throwOnFailure(r11)
            goto L52
        L32:
            kotlin.ResultKt.throwOnFailure(r11)
            android.widget.EditText r11 = r7.f20198f
            if (r11 == 0) goto L45
            android.text.Editable r11 = r11.getText()
            if (r11 == 0) goto L45
            java.lang.String r11 = r11.toString()
            if (r11 != 0) goto L46
        L45:
            r11 = r3
        L46:
            r10.f20160d = r11
            r10.f20161e = r6
            java.lang.Object r1 = r7.d(r2, r10)
            if (r1 != r0) goto L51
            return r0
        L51:
            r1 = r11
        L52:
            c72.x r11 = r7.f20193a
            wq4.ux3 r11 = r11.f20179r
            r10.f20160d = r1
            r10.f20161e = r5
            java.lang.Object r11 = r7.a(r11, r1, r10)
            if (r11 != r0) goto L61
            return r0
        L61:
            android.graphics.Bitmap r11 = (android.graphics.Bitmap) r11
            r5 = 0
            if (r11 == 0) goto L98
            c72.x r8 = r7.f20193a
            r8.getClass()
            java.lang.String r9 = "text"
            kotlin.jvm.internal.o.g(r1, r9)
            java.lang.String r9 = "replaceRestoreDataText_"
            java.lang.String r9 = r9.concat(r1)
            r8.O3(r9, r3)
            wq4.qe0 r3 = r8.f20178q
            if (r3 == 0) goto L89
            java.util.LinkedList r3 = r3.f408220d
            if (r3 == 0) goto L89
            java.lang.Object r3 = ph5.n0.X(r3)
            wq4.ve0 r3 = (wq4.ve0) r3
            goto L8a
        L89:
            r3 = r5
        L8a:
            if (r3 != 0) goto L8d
            goto L8f
        L8d:
            r3.f412439n = r1
        L8f:
            c72.x r3 = r7.f20193a
            c72.h0 r3 = r3.T3()
            r3.c(r2, r11)
        L98:
            c72.x r11 = r7.f20193a
            c72.l2 r11 = r11.Y3()
            int r1 = r1.length()
            if (r1 <= 0) goto La5
            goto La6
        La5:
            r6 = 0
        La6:
            java.lang.String r1 = "MaasInputConfirm"
            r11.b(r1, r6)
            c72.x r11 = r7.f20193a
            c72.b2 r11 = r11.V3()
            r10.f20160d = r5
            r10.f20161e = r4
            java.lang.Object r11 = r11.g(r1, r10)
            if (r11 != r0) goto Lbc
            return r0
        Lbc:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: c72.t0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
