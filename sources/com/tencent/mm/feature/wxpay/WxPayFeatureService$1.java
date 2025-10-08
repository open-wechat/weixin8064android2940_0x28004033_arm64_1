package com.tencent.mm.feature.wxpay;

import androidx.lifecycle.y;
import com.tencent.mm.autogen.events.BeforeAggressiveCleanCacheEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import rd5.t0;

/* loaded from: classes8.dex */
class WxPayFeatureService$1 extends IListener<BeforeAggressiveCleanCacheEvent> {

    /* renamed from: d */
    public final /* synthetic */ j f63874d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WxPayFeatureService$1(j jVar, y yVar) {
        super(yVar);
        this.f63874d = jVar;
        this.__eventId = 1489935310;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        ((t0) t0.f344539d).g(new i(this, (BeforeAggressiveCleanCacheEvent) iEvent));
        return false;
    }
}
