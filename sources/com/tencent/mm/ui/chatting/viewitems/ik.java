package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.autogen.events.UpdateWxaOptionsEvent;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import dl.f00;

/* loaded from: classes13.dex */
public class ik implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SubscribeMsgRequestResult f191503d;

    /* renamed from: e */
    public final /* synthetic */ jk f191504e;

    public ik(jk jkVar, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        this.f191504e = jkVar;
        this.f191503d = subscribeMsgRequestResult;
    }

    @Override // java.lang.Runnable
    public void run() {
        UpdateWxaOptionsEvent updateWxaOptionsEvent = new UpdateWxaOptionsEvent();
        jk jkVar = this.f191504e;
        String str = jkVar.f191582d.f191729d.f191799d;
        f00 f00Var = updateWxaOptionsEvent.f52268g;
        f00Var.f212766a = str;
        f00Var.f212767b = !this.f191503d.f67669o ? 1 : 2;
        f00Var.f212768c = 1;
        updateWxaOptionsEvent.e();
        nx4.c cVar = jkVar.f191582d.f191729d.f191801f.f190419s;
        if (cVar != null) {
            cVar.G();
        }
    }
}
