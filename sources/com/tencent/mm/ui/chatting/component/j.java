package com.tencent.mm.ui.chatting.component;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.HashMap;

@ym.c(exportInterface = hx4.c.class)
/* loaded from: classes7.dex */
public final class j extends a implements hx4.c, gt1.j {

    /* renamed from: e */
    public final HashMap f187557e = new HashMap();

    /* renamed from: f */
    public boolean f187558f;

    /* renamed from: g */
    public View f187559g;

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        if (i0()) {
            this.f187558f = false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgEcsKFDynamicCardComponent", "onChattingExitAnimEnd, component:" + hashCode(), null);
            ((gt1.s) ((gt1.k) bv4.n0.c(gt1.k.class))).ma();
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void I(nx4.c cVar) {
        super.I(cVar);
        if (i0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgEcsKFDynamicCardComponent", "onComponentInstall, this:" + hashCode(), null);
        }
    }

    public final boolean i0() {
        return com.tencent.mm.storage.d3.g4(this.f186947d.v());
    }

    public void j0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgEcsKFDynamicCardComponent", "markAllView update isForeGround:" + this.f187558f, null);
        k0();
        if (this.f187558f) {
            this.f186947d.h().a(hy4.m.ACTION_UPDATE, false, new Bundle());
        }
    }

    public final void k0() {
        for (com.tencent.mm.ui.chatting.viewitems.g0 g0Var : this.f187557e.values()) {
            kotlin.jvm.internal.o.d(g0Var);
            l0(g0Var, true);
        }
    }

    public final void l0(com.tencent.mm.ui.chatting.viewitems.g0 g0Var, boolean z16) {
        com.tencent.mm.storage.i8 currentMsgInfo = g0Var.getCurrentMsgInfo(this.f186947d);
        if (currentMsgInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgEcsKFDynamicCardComponent", "holder msg is null", null);
            return;
        }
        com.tencent.mm.storage.d8 d8Var = currentMsgInfo.W1;
        kotlin.jvm.internal.o.e(d8Var, "null cannot be cast to non-null type com.tencent.mm.ui.chatting.viewitems.ChattingItemAppMsgEcsKFDynamicCard.MsgExtInfoAppMsgEcsKFDynamicCard");
        com.tencent.mm.ui.chatting.viewitems.i6 i6Var = (com.tencent.mm.ui.chatting.viewitems.i6) d8Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgEcsKFDynamicCardComponent", "EcsKF markViewUpdate msgid: " + currentMsgInfo.getMsgId() + ", msg extinfo oldrefresh:" + i6Var.f191470d + ", newrefresh:" + z16, null);
        i6Var.f191470d = z16;
        currentMsgInfo.W1 = i6Var;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        if (i0()) {
            gt1.k kVar = (gt1.k) bv4.n0.c(gt1.k.class);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgEcsKFDynamicCardComponent", "onChattingResume, component:" + kVar.hashCode(), null);
            this.f187558f = true;
            gt1.s sVar = (gt1.s) kVar;
            sVar.f255736f = new WeakReference(this);
            this.f187559g = this.f186947d.c(R.id.bp0);
            k0();
            if (!sVar.f255737g) {
                sVar.da();
            }
            this.f186947d.h().a(hy4.m.ACTION_UPDATE, false, new Bundle());
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        if (i0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgEcsKFDynamicCardComponent", "onChattingPause, component:" + hashCode(), null);
            this.f187558f = false;
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        if (i0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgEcsKFDynamicCardComponent", "onChattingEnterAnimStart, component:" + hashCode(), null);
            gt1.s sVar = (gt1.s) ((gt1.k) bv4.n0.c(gt1.k.class));
            sVar.getClass();
            sVar.f255736f = new WeakReference(this);
            this.f186947d.h().a(hy4.m.ACTION_UPDATE, false, new Bundle());
        }
    }
}
