package i72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class n3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f267861d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.f0 f267862e;

    /* renamed from: f */
    public final /* synthetic */ o3 f267863f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(kotlin.jvm.internal.f0 f0Var, o3 o3Var, Continuation continuation) {
        super(2, continuation);
        this.f267862e = f0Var;
        this.f267863f = o3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n3(this.f267862e, this.f267863f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0057  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0029 -> B:50:0x002c). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f267861d
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r8
            goto L2c
        Lf:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L17:
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r8
        L1b:
            kotlin.jvm.internal.f0 r1 = r9.f267862e
            int r1 = r1.f292775d
            if (r1 <= 0) goto L57
            r9.f267861d = r3
            r4 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r1 = kotlinx.coroutines.j1.b(r4, r9)
            if (r1 != r0) goto L2c
            return r0
        L2c:
            kotlin.jvm.internal.f0 r1 = r9.f267862e
            int r4 = r1.f292775d
            int r4 = r4 + (-1)
            r1.f292775d = r4
            i72.o3 r4 = r9.f267863f
            java.lang.String r5 = r4.f267876b
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "countDown: "
            r6.<init>(r7)
            int r7 = r1.f292775d
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r2)
            i72.w3 r4 = r4.f267878d
            if (r4 == 0) goto L1b
            int r1 = r1.f292775d
            gb2.z r4 = (gb2.z) r4
            r4.a(r1)
            goto L1b
        L57:
            i72.o3 r9 = r9.f267863f
            java.lang.String r0 = r9.f267876b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "onTimeOut isKeepMic: "
            r1.<init>(r4)
            boolean r4 = r9.f267879e
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            boolean r0 = r9.f267879e
            if (r0 != 0) goto Lc9
            i72.p3 r0 = r9.f267880f
            i72.m3 r1 = r0.f267890a
            java.lang.Class<zd2.d4> r4 = zd2.d4.class
            androidx.lifecycle.c1 r1 = r1.business(r4)
            zd2.d4 r1 = (zd2.d4) r1
            wq4.na4 r1 = r1.T
            wq4.l35 r1 = r1.f405538g
            if (r1 == 0) goto L87
            int r1 = r1.f403719e
            goto L88
        L87:
            r1 = 0
        L88:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "onTimeOut breakType: "
            r4.<init>(r5)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = r9.f267876b
            com.tencent.mm.sdk.platformtools.m2.j(r5, r4, r2)
            if (r1 == r3) goto L9e
            goto Lc9
        L9e:
            md2.k4 r1 = md2.k4.f304092a
            boolean r1 = r1.B1()
            if (r1 == 0) goto Lc9
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            l92.a r9 = r9.f267875a
            xd2.p r9 = r9.f296806a
            if (r9 == 0) goto Lb5
            java.lang.String r9 = r9.f422724f
            if (r9 != 0) goto Lb7
        Lb5:
            java.lang.String r9 = ""
        Lb7:
            java.lang.String r2 = "PARAM_FINDER_LIVE_MIC_ID"
            r1.putString(r2, r9)
            java.lang.String r9 = "PARAM_FINDER_LIVE_MIC_CLOSE_SCENE"
            r2 = 6
            r1.putInt(r9, r2)
            aj0.b r9 = aj0.b.f3843y3
            i72.m3 r0 = r0.f267890a
            r0.L3(r9, r1)
        Lc9:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.n3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
