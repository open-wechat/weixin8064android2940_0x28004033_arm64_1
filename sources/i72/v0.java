package i72;

import android.content.res.Resources;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class v0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267972d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f267973e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f267974f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(m82.h hVar, Continuation continuation, u1 u1Var, di5.l lVar) {
        super(2, continuation);
        this.f267972d = hVar;
        this.f267973e = u1Var;
        this.f267974f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v0(this.f267972d, continuation, this.f267973e, this.f267974f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        v0 v0Var = (v0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        v0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws android.content.res.Resources.NotFoundException {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r7)
            m82.h r7 = r6.f267972d
            m82.b r7 = (m82.b) r7
            java.lang.Object r7 = r7.f303333b
            m82.a r7 = (m82.a) r7
            ch0.j r0 = r7.f303331a
            r1 = 0
            r2 = 0
            i72.u1 r3 = r6.f267973e
            if (r0 == 0) goto L28
            java.lang.String r0 = r0.f23799g
            if (r0 == 0) goto L28
            int r4 = r0.length()
            if (r4 <= 0) goto L21
            r4 = 1
            goto L22
        L21:
            r4 = r2
        L22:
            if (r4 == 0) goto L25
            goto L26
        L25:
            r0 = r1
        L26:
            if (r0 != 0) goto L3c
        L28:
            android.content.Context r0 = r3.B3()
            android.content.res.Resources r0 = r0.getResources()
            r4 = 2131763186(0x7f101ff2, float:1.915747E38)
            java.lang.String r0 = r0.getString(r4)
            java.lang.String r4 = "getString(...)"
            kotlin.jvm.internal.o.f(r0, r4)
        L3c:
            ch0.j r7 = r7.f303331a
            if (r7 == 0) goto L43
            int r4 = r7.f23798f
            goto L44
        L43:
            r4 = r2
        L44:
            if (r7 == 0) goto L48
            int r2 = r7.f23797e
        L48:
            java.lang.Class<com.tencent.mm.plugin.finder.live.plugin.sa> r7 = com.tencent.mm.plugin.finder.live.plugin.sa.class
            com.tencent.mm.plugin.finder.live.plugin.i r7 = r3.E3(r7)
            com.tencent.mm.plugin.finder.live.plugin.sa r7 = (com.tencent.mm.plugin.finder.live.plugin.sa) r7
            if (r7 == 0) goto L55
            r7.x1()
        L55:
            java.lang.Class<com.tencent.mm.plugin.finder.live.plugin.q7> r7 = com.tencent.mm.plugin.finder.live.plugin.q7.class
            com.tencent.mm.plugin.finder.live.plugin.i r7 = r3.E3(r7)
            com.tencent.mm.plugin.finder.live.plugin.q7 r7 = (com.tencent.mm.plugin.finder.live.plugin.q7) r7
            if (r7 == 0) goto L63
            r5 = 2
            r7.G1(r5)
        L63:
            android.content.Context r7 = r3.B3()
            tw4.u7.g(r7, r0)
            di5.l r7 = r6.f267974f
            if (r7 == 0) goto L73
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r7.invoke(r3)
        L73:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r3 = "anchorNewAcceptBattle fail, errCode: "
            r7.<init>(r3)
            r7.append(r4)
            java.lang.String r3 = " errMsg: "
            r7.append(r3)
            r7.append(r0)
            java.lang.String r0 = " errType: "
            r7.append(r0)
            r7.append(r2)
            java.lang.String r7 = r7.toString()
            java.lang.String r0 = "FinderLiveMicAnchorBattlePkController"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r7, r1)
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.v0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
