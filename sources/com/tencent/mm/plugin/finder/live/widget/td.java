package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class td extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f113204d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.view.k0 f113205e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vd f113206f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td(com.tencent.mm.plugin.finder.live.view.k0 k0Var, vd vdVar, Continuation continuation) {
        super(2, continuation);
        this.f113205e = k0Var;
        this.f113206f = vdVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new td(this.f113205e, this.f113206f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((td) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r4.f113204d
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3d
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L15:
            kotlin.ResultKt.throwOnFailure(r5)
            com.tencent.mm.plugin.finder.live.view.k0 r5 = r4.f113205e
            java.lang.Class<ld2.v0> r1 = ld2.v0.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r5 = r5.getController(r1)
            ld2.v0 r5 = (ld2.v0) r5
            if (r5 == 0) goto L44
            com.tencent.mm.plugin.finder.live.widget.vd r1 = r4.f113206f
            android.view.View r1 = r1.f113412a
            android.content.Context r1 = r1.getContext()
            boolean r3 = r1 instanceof com.tencent.mm.ui.MMActivity
            if (r3 == 0) goto L33
            com.tencent.mm.ui.MMActivity r1 = (com.tencent.mm.ui.MMActivity) r1
            goto L34
        L33:
            r1 = 0
        L34:
            r4.f113204d = r2
            java.lang.Object r5 = r5.Q3(r1, r4)
            if (r5 != r0) goto L3d
            return r0
        L3d:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            goto L45
        L44:
            r5 = 0
        L45:
            if (r5 == 0) goto L54
            java.lang.Class<s00.x0> r5 = s00.x0.class
            bv4.m r5 = bv4.n0.c(r5)
            s00.x0 r5 = (s00.x0) r5
            com.tencent.mm.feature.finder.live.v4 r5 = (com.tencent.mm.feature.finder.live.v4) r5
            r5.Ze()
        L54:
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.td.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
