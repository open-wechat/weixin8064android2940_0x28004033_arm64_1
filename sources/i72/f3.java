package i72;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class f3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f267734d;

    /* renamed from: e */
    public final /* synthetic */ m82.h f267735e;

    /* renamed from: f */
    public final /* synthetic */ m3 f267736f;

    /* renamed from: g */
    public final /* synthetic */ String f267737g;

    /* renamed from: h */
    public final /* synthetic */ z92.a f267738h;

    /* renamed from: i */
    public Object f267739i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(m82.h hVar, Continuation continuation, m3 m3Var, String str, z92.a aVar) {
        super(2, continuation);
        this.f267735e = hVar;
        this.f267736f = m3Var;
        this.f267737g = str;
        this.f267738h = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f3(this.f267735e, continuation, this.f267736f, this.f267737g, this.f267738h);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d3 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f267734d
            r2 = 2
            r3 = 0
            i72.m3 r4 = r9.f267736f
            r5 = 1
            if (r1 == 0) goto L24
            if (r1 == r5) goto L1c
            if (r1 != r2) goto L14
            kotlin.ResultKt.throwOnFailure(r10)
            goto Ld4
        L14:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1c:
            java.lang.Object r1 = r9.f267739i
            wq4.xx1 r1 = (wq4.xx1) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto L89
        L24:
            kotlin.ResultKt.throwOnFailure(r10)
            m82.h r10 = r9.f267735e
            m82.i r10 = (m82.i) r10
            java.lang.Object r10 = r10.f303345b
            r1 = r10
            wq4.xx1 r1 = (wq4.xx1) r1
            com.tencent.mm.protobuf.g r10 = r1.getByteString(r5)
            r6 = 0
            if (r10 != 0) goto L5e
            r10 = 4
            com.tencent.mm.protobuf.f r7 = r1.getCustom(r10)
            wq4.aj1 r7 = (wq4.aj1) r7
            if (r7 == 0) goto L5e
            com.tencent.mm.protobuf.f r10 = r1.getCustom(r10)
            wq4.aj1 r10 = (wq4.aj1) r10
            if (r10 == 0) goto L59
            java.lang.String r10 = r10.getString(r5)
            if (r10 == 0) goto L59
            android.content.Context r0 = r4.B3()
            android.widget.Toast r10 = tw4.u7.makeText(r0, r10, r6)
            r10.show()
        L59:
            r4.P3()
            goto Ld4
        L5e:
            java.lang.Class<pp2.f5> r10 = pp2.f5.class
            bv4.m r10 = bv4.n0.c(r10)
            pp2.f5 r10 = (pp2.f5) r10
            android.content.Context r7 = r4.B3()
            com.tencent.mm.protobuf.g r8 = r1.getByteString(r5)
            if (r8 == 0) goto L75
            byte[] r8 = r8.g()
            goto L76
        L75:
            r8 = r3
        L76:
            if (r8 != 0) goto L7a
            byte[] r8 = new byte[r6]
        L7a:
            r9.f267739i = r1
            r9.f267734d = r5
            dz0.w6 r10 = (dz0.w6) r10
            java.lang.String r5 = r9.f267737g
            java.lang.Object r10 = r10.mf(r7, r8, r5, r9)
            if (r10 != r0) goto L89
            return r0
        L89:
            oh5.l r10 = (oh5.l) r10
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "applyPayMicRequest success, pay result: "
            r5.<init>(r6)
            r5.append(r10)
            java.lang.String r6 = " session_id: "
            r5.append(r6)
            r6 = 3
            java.lang.String r7 = r1.getString(r6)
            r5.append(r7)
            java.lang.String r5 = r5.toString()
            java.lang.String r7 = "FinderLivePayMicControl"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r5, r3)
            java.lang.Class<zd2.d4> r5 = zd2.d4.class
            androidx.lifecycle.c1 r5 = r4.business(r5)
            zd2.d4 r5 = (zd2.d4) r5
            java.lang.String r1 = r1.getString(r6)
            if (r1 != 0) goto Lbb
            java.lang.String r1 = ""
        Lbb:
            r5.B4(r1)
            kotlinx.coroutines.o0 r1 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r1 = kotlinx.coroutines.internal.b0.f293133a
            i72.d3 r5 = new i72.d3
            z92.a r6 = r9.f267738h
            r5.<init>(r10, r4, r6, r3)
            r9.f267739i = r3
            r9.f267734d = r2
            java.lang.Object r10 = kotlinx.coroutines.l.g(r1, r5, r9)
            if (r10 != r0) goto Ld4
            return r0
        Ld4:
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.f3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
