package com.tencent.mm.plugin.textstatus.ui;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f163866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f163867e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f163868f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(e1 e1Var, int i16, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f163866d = e1Var;
        this.f163867e = i16;
        this.f163868f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d1(this.f163866d, this.f163867e, this.f163868f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d1 d1Var = (d1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.plugin.appbrand.service.i5 i5Var = (com.tencent.mm.plugin.appbrand.service.i5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.i5.class);
        Boolean boolValueOf = i5Var != null ? Boolean.valueOf(i5Var.C4("wxb1320569c2a2b6d2", 0)) : null;
        boolean zB = kotlin.jvm.internal.o.b(boolValueOf, Boolean.FALSE);
        com.tencent.mm.sdk.platformtools.m2.j(this.f163866d.f163892f, "updateCoverAgendaView: lastClientVersion:" + this.f163867e + "  CLIENT_VERSION:" + tq4.lf.f366626g + " isClientVersionChange:" + this.f163868f + " isNeedPreDownLoad:" + zB + " isPkgCached:" + boolValueOf + ' ', null);
        if (zB) {
            ((com.tencent.mm.plugin.appbrand.service.m5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.m5.class)).l4("gh_8672f34b4389@app", "wxb1320569c2a2b6d2", "pages/emoji-panel/emoji-panel.html", 14);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_TEXT_STATUS_LAST_CLIENT_VERSION_FOR_EMOJI_APPBRAND_PANEL_INT, new Integer(tq4.lf.f366626g));
        }
        return oh5.f0.f319900a;
    }
}
