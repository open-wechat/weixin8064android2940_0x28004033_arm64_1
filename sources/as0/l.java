package as0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class l extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public int f8868d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f8869e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f8870f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f8871g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(y yVar, String str, Continuation continuation) {
        super(3, continuation);
        this.f8870f = yVar;
        this.f8871g = str;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        l lVar = new l(this.f8870f, this.f8871g, (Continuation) obj3);
        lVar.f8869e = (Throwable) obj2;
        return lVar.invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r4.f8868d
            r2 = 1
            as0.y r3 = r4.f8870f
            if (r1 == 0) goto L1b
            if (r1 != r2) goto L13
            java.lang.Object r0 = r4.f8869e
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L34
        L13:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L1b:
            kotlin.ResultKt.throwOnFailure(r5)
            java.lang.Object r5 = r4.f8869e
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            kotlinx.coroutines.q2 r1 = r3.f8907i
            if (r1 == 0) goto L35
            r4.f8869e = r5
            r4.f8868d = r2
            kotlinx.coroutines.b3 r1 = (kotlinx.coroutines.b3) r1
            java.lang.Object r1 = r1.S(r4)
            if (r1 != r0) goto L33
            return r0
        L33:
            r0 = r5
        L34:
            r5 = r0
        L35:
            as0.f0 r0 = r3.C3()
            r0.dismiss()
            java.lang.String r0 = "MaasBaseUILogicUIC"
            if (r5 != 0) goto L6d
            r5 = 3
            r3.F3(r5)
            java.lang.Class<zj0.h0> r5 = zj0.h0.class
            bv4.m r5 = bv4.n0.c(r5)
            zj0.h0 r5 = (zj0.h0) r5
            js0.m0 r5 = (js0.m0) r5
            java.lang.String r1 = r4.f8871g
            java.lang.String r5 = r5.da(r1)
            r3.E3(r1, r5)
            android.app.Activity r5 = r3.getContext()
            r1 = -1
            r5.setResult(r1)
            android.app.Activity r5 = r3.getContext()
            r5.finish()
            r5 = 0
            java.lang.String r1 = "export successful"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r5)
            goto L79
        L6d:
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "maas error"
            com.tencent.mm.sdk.platformtools.m2.n(r0, r5, r2, r1)
            r5 = 4
            r3.F3(r5)
        L79:
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: as0.l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
