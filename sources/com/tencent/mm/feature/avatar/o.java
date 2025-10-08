package com.tencent.mm.feature.avatar;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f62069d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f62070e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f62071f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String str, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f62070e = str;
        this.f62071f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f62070e, this.f62071f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.security.NoSuchAlgorithmException {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f62069d
            java.lang.Class<rt.b0> r2 = rt.b0.class
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            kotlin.ResultKt.throwOnFailure(r11)
            goto L6a
        L12:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1a:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L34
        L1e:
            kotlin.ResultKt.throwOnFailure(r11)
            bv4.m r11 = bv4.n0.c(r2)
            rt.b0 r11 = (rt.b0) r11
            r10.f62069d = r4
            wf1.p r11 = (wf1.p) r11
            java.lang.String r1 = r10.f62070e
            java.lang.Object r11 = r11.Ma(r1, r10)
            if (r11 != r0) goto L34
            return r0
        L34:
            java.lang.String r11 = (java.lang.String) r11
            r1 = 0
            if (r11 == 0) goto L41
            int r5 = r11.length()
            if (r5 != 0) goto L40
            goto L41
        L40:
            r4 = r1
        L41:
            if (r4 != 0) goto L4c
            java.lang.String r4 = "hd_avatar_no_url"
            r5 = 0
            boolean r1 = wk5.i0.m(r11, r4, r1, r3, r5)
            if (r1 == 0) goto L6c
        L4c:
            bv4.m r11 = bv4.n0.c(r2)
            java.lang.String r1 = "getService(...)"
            kotlin.jvm.internal.o.f(r11, r1)
            rt.b0 r11 = (rt.b0) r11
            java.lang.String r5 = r10.f62070e
            r6 = 0
            r10.f62069d = r3
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = 0
            r4 = r11
            wf1.p r4 = (wf1.p) r4
            r9 = r10
            java.lang.Object r11 = r4.Ra(r5, r6, r7, r8, r9)
            if (r11 != r0) goto L6a
            return r0
        L6a:
            java.lang.String r11 = (java.lang.String) r11
        L6c:
            if (r11 != 0) goto L70
            java.lang.String r11 = ""
        L70:
            di5.l r0 = r10.f62071f
            r0.invoke(r11)
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.avatar.o.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
