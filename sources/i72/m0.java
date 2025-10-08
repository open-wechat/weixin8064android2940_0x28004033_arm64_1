package i72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f267840d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f267841e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(r0 r0Var, Continuation continuation) {
        super(2, continuation);
        this.f267841e = r0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f267841e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0038 -> B:15:0x003c). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f267840d
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            kotlin.ResultKt.throwOnFailure(r8)
            r1 = r0
            r0 = r7
            goto L3c
        Lf:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L17:
            kotlin.ResultKt.throwOnFailure(r8)
            r3 = 0
            r8 = r7
        L1d:
            java.lang.Class<zd2.v0> r1 = zd2.v0.class
            i72.r0 r5 = r8.f267841e
            androidx.lifecycle.c1 r1 = r5.business(r1)
            zd2.v0 r1 = (zd2.v0) r1
            boolean r1 = r1.W4()
            if (r1 == 0) goto L45
            r8.f267840d = r2
            java.lang.String r1 = "timeSEISync"
            java.lang.Object r1 = i72.r0.O3(r5, r3, r1, r8)
            if (r1 != r0) goto L38
            return r0
        L38:
            r6 = r0
            r0 = r8
            r8 = r1
            r1 = r6
        L3c:
            java.lang.Number r8 = (java.lang.Number) r8
            long r3 = r8.longValue()
            r8 = r0
            r0 = r1
            goto L1d
        L45:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.m0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
