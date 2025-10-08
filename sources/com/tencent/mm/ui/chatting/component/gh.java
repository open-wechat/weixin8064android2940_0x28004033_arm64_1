package com.tencent.mm.ui.chatting.component;

import android.content.res.Resources;
import android.os.Message;

/* loaded from: classes7.dex */
public class gh extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ kh f187442a;

    public gh(kh khVar) {
        this.f187442a = khVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) throws Resources.NotFoundException {
        kh khVar = this.f187442a;
        nx4.c cVar = khVar.f186947d;
        if (cVar == null || !cVar.f315261i) {
            return;
        }
        if (!cVar.f315274v) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SignallingComponent", "current ChattingUI lose focus!", null);
            khVar.f186947d.f315275w = true;
            return;
        }
        cVar.f315275w = false;
        if (kh.f187664n) {
            kh.f187664n = false;
            ((tb) ((hx4.r0) cVar.f315255c.a(hx4.r0.class))).B();
            khVar.f186947d.G();
        }
    }
}
