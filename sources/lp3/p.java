package lp3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f299137d;

    public p(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new p((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00b4 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f299137d
            oh5.f0 r2 = oh5.f0.f319900a
            r3 = 1
            if (r1 == 0) goto L18
            if (r1 != r3) goto L10
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lb5
        L10:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L18:
            kotlin.ResultKt.throwOnFailure(r11)
            lp3.t r11 = lp3.t.f299149a
            r10.f299137d = r3
            java.lang.Class<com.tencent.mm.udr.e0> r1 = com.tencent.mm.udr.e0.class
            bv4.m r4 = bv4.n0.c(r1)
            com.tencent.mm.udr.e0 r4 = (com.tencent.mm.udr.e0) r4
            up3.a0 r5 = r11.c()
            r5.getClass()
            com.tencent.mm.udr.r0 r4 = (com.tencent.mm.udr.r0) r4
            java.lang.String r5 = "ilinkres_902ac54f"
            java.lang.String r6 = "hearing_aid_audio_zip"
            com.tencent.mm.udr.api.WxUdrResource r4 = r4.ma(r5, r6)
            r7 = 0
            r8 = 0
            if (r4 == 0) goto L70
            java.lang.String r4 = "MicroMsg.SettingsHearingAidInitUI"
            java.lang.String r9 = "downloadResources local success"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r9, r8)
            java.util.concurrent.atomic.AtomicBoolean r4 = lp3.t.f299151c
            r4.set(r3)
            bv4.m r1 = bv4.n0.c(r1)
            com.tencent.mm.udr.e0 r1 = (com.tencent.mm.udr.e0) r1
            com.tencent.mm.udr.api.CheckParameterModel r3 = new com.tencent.mm.udr.api.CheckParameterModel
            up3.a0 r4 = r11.c()
            r4.getClass()
            java.util.ArrayList r4 = new java.util.ArrayList
            java.util.List r6 = ph5.b0.c(r6)
            r4.<init>(r6)
            up3.a0 r11 = r11.c()
            r11.getClass()
            r3.<init>(r5, r4, r7, r8)
            com.tencent.mm.udr.r0 r1 = (com.tencent.mm.udr.r0) r1
            r1.da(r3, r8)
            goto Lb1
        L70:
            java.util.concurrent.atomic.AtomicBoolean r4 = lp3.t.f299152d
            r4.set(r3)
            th5.n r3 = new th5.n
            kotlin.coroutines.Continuation r4 = uh5.f.b(r10)
            r3.<init>(r4)
            bv4.m r1 = bv4.n0.c(r1)
            com.tencent.mm.udr.e0 r1 = (com.tencent.mm.udr.e0) r1
            com.tencent.mm.udr.api.CheckParameterModel r4 = new com.tencent.mm.udr.api.CheckParameterModel
            up3.a0 r9 = r11.c()
            r9.getClass()
            java.util.ArrayList r9 = new java.util.ArrayList
            java.util.List r6 = ph5.b0.c(r6)
            r9.<init>(r6)
            up3.a0 r11 = r11.c()
            r11.getClass()
            r4.<init>(r5, r9, r7, r8)
            lp3.r r11 = new lp3.r
            r11.<init>(r3)
            com.tencent.mm.udr.r0 r1 = (com.tencent.mm.udr.r0) r1
            r1.da(r4, r11)
            java.lang.Object r11 = r3.a()
            if (r11 != r0) goto Lb1
            goto Lb2
        Lb1:
            r11 = r2
        Lb2:
            if (r11 != r0) goto Lb5
            return r0
        Lb5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: lp3.p.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
