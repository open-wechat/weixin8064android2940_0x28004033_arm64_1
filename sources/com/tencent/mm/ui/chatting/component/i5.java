package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.sensitive.business.BusinessStackRecorder;

/* loaded from: classes8.dex */
public final class i5 extends a implements ym.e {

    /* renamed from: e */
    public final String f187530e = "ChattingPermissionComponent";

    /* renamed from: f */
    public nx4.c f187531f;

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        this.f187531f = null;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f187530e, "[onChattingExitAnimStart]", null);
        nx4.c cVar = this.f187531f;
        if (nt0.b2.E(cVar != null ? cVar.v() : null)) {
            ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).lb(".ui.chatting.ChattingBizView");
        } else {
            ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).lb(".ui.chatting.ChattingView");
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void I(nx4.c cVar) {
        super.I(cVar);
        this.f187531f = cVar;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f187530e, "[onChattingResume]", null);
        nx4.c cVar = this.f187531f;
        if (nt0.b2.E(cVar != null ? cVar.v() : null)) {
            ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).getClass();
            BusinessStackRecorder.f182699f.b().b("com.tencent.mm.sensitive.SENSITIVE_PAGE_RESUME", ".ui.chatting.ChattingBizView", "");
        } else {
            ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).getClass();
            BusinessStackRecorder.f182699f.b().b("com.tencent.mm.sensitive.SENSITIVE_PAGE_RESUME", ".ui.chatting.ChattingView", "");
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f187530e, "[onChattingEnterAnimStart]", null);
        nx4.c cVar = this.f187531f;
        if (nt0.b2.E(cVar != null ? cVar.v() : null)) {
            ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).hb(".ui.chatting.ChattingBizView");
        } else {
            ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).hb(".ui.chatting.ChattingView");
        }
    }
}
