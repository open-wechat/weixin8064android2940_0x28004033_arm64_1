package com.tencent.mm.ui;

import com.tencent.mm.autogen.events.UpdateWxaOptionsEvent;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import dl.f00;

/* loaded from: classes7.dex */
public class nh implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SubscribeMsgRequestResult f196257d;

    /* renamed from: e */
    public final /* synthetic */ oh f196258e;

    public nh(oh ohVar, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        this.f196258e = ohVar;
        this.f196257d = subscribeMsgRequestResult;
    }

    @Override // java.lang.Runnable
    public void run() {
        UpdateWxaOptionsEvent updateWxaOptionsEvent = new UpdateWxaOptionsEvent();
        String str = this.f196258e.f196299e;
        f00 f00Var = updateWxaOptionsEvent.f52268g;
        f00Var.f212766a = str;
        f00Var.f212767b = !this.f196257d.f67669o ? 1 : 2;
        f00Var.f212768c = 1;
        updateWxaOptionsEvent.e();
    }
}
