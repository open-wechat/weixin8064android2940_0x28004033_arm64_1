package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.appcache.NotifyWxaCommLibUpdatedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes8.dex */
class AppBrandRuntimeWC$30 extends IListener<NotifyWxaCommLibUpdatedEvent> {

    /* renamed from: d */
    public final /* synthetic */ k6 f70539d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandRuntimeWC$30(k6 k6Var, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f70539d = k6Var;
        this.__eventId = -1441357655;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        this.f70539d.g1(new q7(this, (NotifyWxaCommLibUpdatedEvent) iEvent));
        return false;
    }
}
