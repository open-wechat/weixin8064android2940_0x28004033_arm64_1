package com.tencent.mm.ui.chatting.component;

import android.os.Looper;
import android.os.MessageQueue;

/* loaded from: classes7.dex */
public class xd implements MessageQueue.IdleHandler {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ud f188338d;

    public xd(ud udVar) {
        this.f188338d = udVar;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        Looper.myQueue().removeIdleHandler(this);
        if (this.f188338d.f186947d == null) {
            return false;
        }
        ((hr.a) ((ir.e) bv4.n0.c(ir.e.class))).getClass();
        if (!com.tencent.mm.plugin.ai.data.business.tools_mp.a.f70284d.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.MessBoxComponent", "now try to activity the tools process", null);
            ((nc0.d0) ((oc0.u) bv4.n0.c(oc0.u.class))).da();
        }
        return false;
    }
}
