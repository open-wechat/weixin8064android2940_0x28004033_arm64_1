package j52;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class o0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f277135d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1 f277136e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(m82.h hVar, Continuation continuation, v1 v1Var) {
        super(2, continuation);
        this.f277135d = hVar;
        this.f277136e = v1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o0(this.f277135d, continuation, this.f277136e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o0 o0Var = (o0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        o0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0059  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r6)
            m82.h r6 = r5.f277135d
            m82.b r6 = (m82.b) r6
            java.lang.Object r6 = r6.f303333b
            m82.a r6 = (m82.a) r6
            j52.v1 r0 = r5.f277136e
            java.lang.String r1 = r0.f277249d
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "[FinderMakePackageOrderRequest] failed, pb = "
            r2.<init>(r3)
            ch0.j r3 = r6.f303331a
            r4 = 0
            if (r3 == 0) goto L26
            com.tencent.mm.protobuf.f r3 = r3.f23800h
            if (r3 == 0) goto L26
            org.json.JSONObject r3 = ah0.b0.g(r3)
            goto L27
        L26:
            r3 = r4
        L27:
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r4)
            ch0.j r6 = r6.f303331a
            if (r6 == 0) goto L59
            com.tencent.mm.protobuf.f r1 = r6.f23800h
            boolean r2 = r1 instanceof wq4.n72
            if (r2 == 0) goto L3e
            r4 = r1
            wq4.n72 r4 = (wq4.n72) r4
        L3e:
            if (r4 == 0) goto L59
            r1 = 3
            com.tencent.mm.protobuf.f r1 = r4.getCustom(r1)
            wq4.aj1 r1 = (wq4.aj1) r1
            if (r1 == 0) goto L59
            xp2.d r0 = xp2.d.f425846a
            kotlin.jvm.internal.o.d(r6)
            kotlin.jvm.internal.o.d(r6)
            int r2 = r6.f23797e
            int r6 = r6.f23798f
            r0.j(r2, r6, r1)
            goto L61
        L59:
            j52.s0 r6 = new j52.s0
            r6.<init>(r0)
            ah0.v.V(r6)
        L61:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: j52.o0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
