package s62;

import kotlin.coroutines.Continuation;
import wq4.wd1;

/* loaded from: classes3.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f352175d;

    /* renamed from: e */
    public final /* synthetic */ wd1 f352176e;

    /* renamed from: f */
    public final /* synthetic */ b1 f352177f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(wd1 wd1Var, b1 b1Var, Continuation continuation) {
        super(2, continuation);
        this.f352176e = wd1Var;
        this.f352177f = b1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f352176e, this.f352177f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0044  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f352175d
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Le
            kotlin.ResultKt.throwOnFailure(r9)
            goto L86
        Le:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L16:
            kotlin.ResultKt.throwOnFailure(r9)
            wq4.nz1 r9 = new wq4.nz1
            r9.<init>()
            wq4.wd1 r1 = r8.f352176e
            com.tencent.mm.protobuf.g r1 = r1.getByteString(r2)
            r3 = 0
            if (r1 == 0) goto L2c
            byte[] r1 = r1.g()
            goto L2d
        L2c:
            r1 = r3
        L2d:
            if (r1 != 0) goto L31
        L2f:
            r9 = r3
            goto L42
        L31:
            r9.parseFrom(r1)     // Catch: java.lang.Exception -> L35
            goto L42
        L35:
            r9 = move-exception
            java.lang.String r1 = ""
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            java.lang.String r4 = "safeParser"
            com.tencent.mm.sdk.platformtools.m2.m(r4, r1, r9)
            goto L2f
        L42:
            if (r9 == 0) goto L9b
            long r4 = r9.getLong(r2)
            r1 = 0
            int r9 = r9.getInteger(r1)
            if (r9 != 0) goto L9b
            r6 = 0
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 <= 0) goto L9b
            java.util.Random r9 = new java.util.Random
            r9.<init>()
            int r1 = (int) r4
            int r9 = r9.nextInt(r1)
            s62.b1 r1 = r8.f352177f
            java.lang.String r1 = r1.f352181c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "receive RefreshShopShelf msg, refresh after "
            r4.<init>(r5)
            r4.append(r9)
            java.lang.String r5 = " seconds"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r4, r3)
            long r3 = (long) r9
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r5
            r8.f352175d = r2
            java.lang.Object r9 = kotlinx.coroutines.j1.b(r3, r8)
            if (r9 != r0) goto L86
            return r0
        L86:
            android.os.Bundle r9 = new android.os.Bundle
            r9.<init>()
            java.lang.String r0 = "PARAM_FINDER_LIVE_SHOPPING_REFRESH_WHEN_OPEN"
            r9.putBoolean(r0, r2)
            qb2.nc r0 = qb2.nc.f334681a
            com.tencent.mm.plugin.finder.live.view.k0 r0 = qb2.nc.f334687d
            if (r0 == 0) goto L9b
            aj0.b r1 = aj0.b.f3740b2
            r0.statusChange(r1, r9)
        L9b:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: s62.a1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
