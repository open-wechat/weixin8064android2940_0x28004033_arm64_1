package c72;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f20134d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f20135e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f20136f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f20137g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(x xVar, int i16, String str, Continuation continuation) {
        super(2, continuation);
        this.f20135e = xVar;
        this.f20136f = i16;
        this.f20137g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f20135e, this.f20136f, this.f20137g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0099  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f20134d
            r2 = 0
            r3 = 2
            r4 = 0
            java.lang.String r5 = "showStickerEdit"
            r6 = 1
            c72.x r7 = r13.f20135e
            if (r1 == 0) goto L23
            if (r1 == r6) goto L1f
            if (r1 != r3) goto L17
            kotlin.ResultKt.throwOnFailure(r14)
            goto L73
        L17:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1f:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L33
        L23:
            kotlin.ResultKt.throwOnFailure(r14)
            c72.b2 r14 = r7.V3()
            r13.f20134d = r6
            java.lang.Object r14 = r14.g(r5, r13)
            if (r14 != r0) goto L33
            return r0
        L33:
            c72.h0 r14 = r7.T3()
            int r1 = r13.f20136f
            java.lang.String r8 = r13.f20137g
            r14.b(r1, r4, r8)
            c72.l2 r14 = r7.Y3()
            wq4.qe0 r1 = r7.f20178q
            if (r1 == 0) goto L55
            java.util.LinkedList r1 = r1.f408220d
            if (r1 == 0) goto L55
            java.lang.Object r1 = ph5.n0.X(r1)
            wq4.ve0 r1 = (wq4.ve0) r1
            if (r1 == 0) goto L55
            java.lang.String r1 = r1.f412439n
            goto L56
        L55:
            r1 = r2
        L56:
            if (r1 == 0) goto L61
            int r1 = r1.length()
            if (r1 != 0) goto L5f
            goto L61
        L5f:
            r1 = r4
            goto L62
        L61:
            r1 = r6
        L62:
            r1 = r1 ^ r6
            r14.b(r5, r1)
            c72.y0 r14 = r7.U3()
            r13.f20134d = r3
            java.lang.Object r14 = r14.d(r5, r13)
            if (r14 != r0) goto L73
            return r0
        L73:
            java.lang.Class<h62.g> r14 = h62.g.class
            androidx.lifecycle.c1 r0 = r7.business(r14)
            h62.g r0 = (h62.g) r0
            android.graphics.Bitmap r0 = r0.f259261h
            java.lang.String r1 = "setTextBitmap"
            if (r0 == 0) goto L99
            c72.b2 r2 = r7.V3()
            androidx.lifecycle.c1 r14 = r7.business(r14)
            h62.g r14 = (h62.g) r14
            float r14 = r14.f259262i
            r2.d(r1, r0, r14)
            c72.h0 r14 = r7.T3()
            r14.c(r1, r0)
            goto Lce
        L99:
            wq4.qe0 r14 = r7.f20178q
            if (r14 == 0) goto Lac
            java.util.LinkedList r14 = r14.f408220d
            if (r14 == 0) goto Lac
            java.lang.Object r14 = ph5.n0.X(r14)
            wq4.ve0 r14 = (wq4.ve0) r14
            if (r14 == 0) goto Lac
            java.lang.String r14 = r14.f412439n
            goto Lad
        Lac:
            r14 = r2
        Lad:
            if (r14 == 0) goto Lb7
            int r14 = r14.length()
            if (r14 != 0) goto Lb6
            goto Lb7
        Lb6:
            r6 = r4
        Lb7:
            if (r6 == 0) goto Lc1
            c72.b2 r14 = r7.V3()
            r14.f(r1, r4)
            goto Lce
        Lc1:
            kotlinx.coroutines.o0 r8 = kotlinx.coroutines.p1.f293216c
            r9 = 0
            c72.p r10 = new c72.p
            r10.<init>(r7, r2)
            r11 = 2
            r12 = 0
            ld2.u.p(r7, r8, r9, r10, r11, r12)
        Lce:
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: c72.q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
