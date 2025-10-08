package com.tencent.mm.ui.chatting.component;

import android.os.Looper;

@ym.c(exportInterface = hx4.q0.class)
/* loaded from: classes.dex */
public final class sb extends a implements hx4.q0 {

    /* renamed from: e */
    public boolean f188080e;

    /* renamed from: f */
    public final s53.z f188081f = new qb(this);

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).s0(this.f188081f, Looper.getMainLooper());
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).cb(this.f188081f);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        if (this.f186947d.g().getIntent().getBooleanExtra("return_to_origin_when_inactive", false)) {
            if (this.f188080e) {
                this.f186947d.f315264l.setBooleanExtra("finish_direct", false);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HasSentMsgComponent", "set KFinishDirect to false", null);
            } else {
                this.f186947d.f315264l.setBooleanExtra("finish_direct", true);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HasSentMsgComponent", "set KFinishDirect to true", null);
            }
        }
    }
}
