package com.tencent.mm.plugin.account.bind.ui;

import androidx.lifecycle.y;
import com.tencent.mm.autogen.events.NeedVerifyQQEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import qz0.d5;
import qz0.f5;

/* loaded from: classes13.dex */
public class NeedVerifyQQEventListener extends IListener<NeedVerifyQQEvent> implements d5 {

    /* renamed from: d */
    public NeedVerifyQQEvent f68859d;

    public NeedVerifyQQEventListener(y yVar) {
        super(yVar);
        this.__eventId = -1913553765;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        NeedVerifyQQEvent needVerifyQQEvent = (NeedVerifyQQEvent) iEvent;
        this.f68859d = needVerifyQQEvent;
        new f5(needVerifyQQEvent.f51862g.f213674a, this).a();
        return false;
    }
}
