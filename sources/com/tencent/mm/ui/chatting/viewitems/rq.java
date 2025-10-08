package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.autogen.events.ExtVoiceTransformTextClickEvent;

/* loaded from: classes7.dex */
public class rq implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192314d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192315e;

    public rq(nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        this.f192314d = cVar;
        this.f192315e = i8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        hx4.y1 y1Var = (hx4.y1) this.f192314d.f315255c.a(hx4.y1.class);
        if (y1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemVoice", "ui or ui.transformImp null", null);
            return;
        }
        com.tencent.mm.storage.i8 i8Var = this.f192315e;
        if (i8Var.d2()) {
            i16 = 2;
        } else {
            com.tencent.mm.ui.chatting.component.bj bjVar = (com.tencent.mm.ui.chatting.component.bj) y1Var;
            i16 = bjVar.m0(i8Var.getMsgId()) ? 3 : !com.tencent.mm.sdk.platformtools.x8.K0(bjVar.o0(i8Var.getMsgId(), ((ht.o0) ((jt.c1) bv4.n0.c(jt.c1.class))).da(i8Var))) ? 5 : 1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemVoice", "TransformText report clickScene: %d, msgId: %d", Integer.valueOf(i16), Long.valueOf(i8Var.getMsgId()));
        ExtVoiceTransformTextClickEvent extVoiceTransformTextClickEvent = new ExtVoiceTransformTextClickEvent();
        dl.d9 d9Var = extVoiceTransformTextClickEvent.f51567g;
        d9Var.f212583b = 1;
        d9Var.f212584c = i16;
        d9Var.f212582a = i8Var.I0();
        extVoiceTransformTextClickEvent.e();
    }
}
