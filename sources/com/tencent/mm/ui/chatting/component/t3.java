package com.tencent.mm.ui.chatting.component;

import java.util.Collections;
import java.util.List;
import java.util.Set;

/* loaded from: classes7.dex */
public class t3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.p f188098d;

    public t3(u3 u3Var, nx4.p pVar) {
        this.f188098d = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        List<com.tencent.mm.storage.i8> listK7 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().k7(Collections.singletonList("gamelifemessage"));
        for (com.tencent.mm.storage.i8 i8Var : listK7) {
            Set set = pl1.a.f328115h;
            if (!pl1.a.f328115h.contains(Long.valueOf(i8Var.getMsgId()))) {
                i8Var.C1(5);
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(i8Var.getMsgId(), i8Var, true);
            }
        }
        Integer numValueOf = Integer.valueOf(listK7.size());
        nx4.p pVar = this.f188098d;
        com.tencent.mm.sdk.platformtools.m2.j("GameLife.ChattingComponent", "sending msg size=%s talker=%s username=%s", numValueOf, pVar.f315290b, pVar.f315289a);
    }
}
