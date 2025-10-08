package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.autogen.events.C2CNYPredownloadVoiceEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.vfs.w6;

/* loaded from: classes7.dex */
public class u0 extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public long f136913d;

    public u0() {
        super(0);
    }

    public static void b(u0 u0Var, String str) {
        u0Var.getClass();
        long jL = w6.l(str);
        if (jL >= u0Var.f136913d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyC2CNYPredownloadImgListener", "cdn download finish, file is exists", null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyC2CNYPredownloadImgListener", "cdn download finish, and realLength:%s < voiceFileLength:%s, need to delete", Long.valueOf(jL), Long.valueOf(u0Var.f136913d));
            w6.h(str);
        }
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        C2CNYPredownloadVoiceEvent c2CNYPredownloadVoiceEvent = (C2CNYPredownloadVoiceEvent) iEvent;
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LuckyMoneyC2CNYPredownloadImgListener", "ljd:callback() acc not ready!", null);
            return false;
        }
        if (!(c2CNYPredownloadVoiceEvent instanceof C2CNYPredownloadVoiceEvent)) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyC2CNYPredownloadImgListener", "ljd:callback() receive C2CNYPredownloadVoiceEvent event!", null);
        dl.o1 o1Var = c2CNYPredownloadVoiceEvent.f51370g;
        this.f136913d = o1Var.f213735c;
        r4.c(o1Var.f213733a, o1Var.f213734b, new t0(this));
        return false;
    }
}
