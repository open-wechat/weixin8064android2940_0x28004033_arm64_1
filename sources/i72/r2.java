package i72;

import kotlin.coroutines.Continuation;
import qb2.h4;

/* loaded from: classes3.dex */
public final class r2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f267916d;

    /* renamed from: e */
    public int f267917e;

    /* renamed from: f */
    public final /* synthetic */ y2 f267918f;

    /* renamed from: g */
    public final /* synthetic */ h4 f267919g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(y2 y2Var, h4 h4Var, Continuation continuation) {
        super(2, continuation);
        this.f267918f = y2Var;
        this.f267919g = h4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r2(this.f267918f, this.f267919g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0041  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x003b -> B:45:0x003e). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f267917e
            r2 = 1
            if (r1 == 0) goto L18
            if (r1 != r2) goto L10
            int r1 = r8.f267916d
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r8
            goto L3e
        L10:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L18:
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = 30
            r1 = r9
            r9 = r8
        L1f:
            r3 = 0
            java.lang.Class<com.tencent.mm.plugin.finder.live.plugin.sa> r4 = com.tencent.mm.plugin.finder.live.plugin.sa.class
            i72.y2 r5 = r9.f267918f
            if (r1 < 0) goto L41
            com.tencent.mm.plugin.finder.live.plugin.i r4 = r5.E3(r4)
            com.tencent.mm.plugin.finder.live.plugin.sa r4 = (com.tencent.mm.plugin.finder.live.plugin.sa) r4
            if (r4 == 0) goto L31
            r4.z1(r1, r3)
        L31:
            r9.f267916d = r1
            r9.f267917e = r2
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r3 = kotlinx.coroutines.j1.b(r3, r9)
            if (r3 != r0) goto L3e
            return r0
        L3e:
            int r1 = r1 + (-1)
            goto L1f
        L41:
            java.lang.String r0 = "finishPublicity"
            java.lang.String r1 = "FinderLiveMicVisitorBattlePkController"
            r6 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r6)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r7 = "transPublicityFinish oriState: "
            r0.<init>(r7)
            qb2.h4 r9 = r9.f267919g
            int r7 = r9.f334438e
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            java.lang.String r7 = r9.f334449p
            com.tencent.mm.sdk.platformtools.m2.j(r7, r0, r6)
            r0 = 7
            r9.f334438e = r0
            com.tencent.mm.plugin.finder.live.plugin.i r9 = r5.E3(r4)
            com.tencent.mm.plugin.finder.live.plugin.sa r9 = (com.tencent.mm.plugin.finder.live.plugin.sa) r9
            if (r9 == 0) goto L6e
            r9.z1(r3, r2)
        L6e:
            oh5.l r9 = r5.f268012q
            if (r9 == 0) goto L88
            java.lang.Object r0 = r9.f319907d
            wq4.dg1 r0 = (wq4.dg1) r0
            if (r0 == 0) goto L88
            java.lang.String r2 = "finishPublicity show next battle"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r6)
            java.lang.Class<zd2.d4> r1 = zd2.d4.class
            androidx.lifecycle.c1 r1 = r5.business(r1)
            zd2.d4 r1 = (zd2.d4) r1
            i72.y2.O3(r5, r1, r0, r9)
        L88:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.r2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
