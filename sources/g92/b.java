package g92;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes13.dex */
public final class b extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f236849d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f236850e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f236851f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, h hVar, Continuation continuation) {
        super(2, continuation);
        this.f236850e = cVar;
        this.f236851f = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f236850e, this.f236851f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f236849d
            r2 = 0
            g92.c r3 = r7.f236850e
            r4 = 1
            if (r1 == 0) goto L18
            if (r1 != r4) goto L10
            kotlin.ResultKt.throwOnFailure(r8)
            goto L3a
        L10:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L18:
            kotlin.ResultKt.throwOnFailure(r8)
            qb2.nc r8 = qb2.nc.f334681a
            com.tencent.mm.plugin.finder.live.view.k0 r1 = qb2.nc.f334687d
            qb2.dd r8 = r8.j(r1)
            if (r8 == 0) goto L3d
            boolean r1 = r3.f236853e
            if (r1 == 0) goto L2b
            r1 = r4
            goto L2c
        L2b:
            r1 = 2
        L2c:
            r7.f236849d = r4
            qb2.e4 r8 = (qb2.e4) r8
            r5 = 3
            int r6 = r3.f236854f
            java.lang.Object r8 = r8.E(r5, r1, r6, r7)
            if (r8 != r0) goto L3a
            return r0
        L3a:
            wq4.c81 r8 = (wq4.c81) r8
            goto L3e
        L3d:
            r8 = r2
        L3e:
            g92.h r0 = r7.f236851f
            if (r8 == 0) goto L51
            pj0.u r8 = pj0.u.f327774f
            g92.i r0 = (g92.i) r0
            r0.getClass()
            g92.j r0 = r0.f236863a
            r0.b(r8)
            g92.d r8 = r3.f236846a
            goto L85
        L51:
            pj0.u r8 = pj0.u.f327775g
            g92.i r0 = (g92.i) r0
            r0.getClass()
            g92.j r0 = r0.f236863a
            r0.b(r8)
            g92.d r8 = r3.f236846a
            if (r8 == 0) goto L85
            y62.gk r8 = (y62.gk) r8
            y62.nk r8 = r8.f430742a
            java.lang.String r0 = r8.f431342p
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "like action failed: "
            r1.<init>(r5)
            boolean r3 = r3.f236853e
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData r8 = r8.f431347u
            r0 = r3 ^ 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r8.postValue(r0)
        L85:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: g92.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
