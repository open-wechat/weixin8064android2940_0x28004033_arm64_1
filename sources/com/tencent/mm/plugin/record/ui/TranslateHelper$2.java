package com.tencent.mm.plugin.record.ui;

import com.tencent.mm.autogen.events.TranslateMessageResultEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.q3;
import dl.hz;

/* loaded from: classes4.dex */
class TranslateHelper$2 extends IListener<TranslateMessageResultEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k2 f146118d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranslateHelper$2(k2 k2Var, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f146118d = k2Var;
        this.__eventId = -1739498572;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        TranslateMessageResultEvent translateMessageResultEvent = (TranslateMessageResultEvent) iEvent;
        if (translateMessageResultEvent instanceof TranslateMessageResultEvent) {
            hz hzVar = translateMessageResultEvent.f52244g;
            String str = hzVar.f213101d;
            int i16 = hzVar.f213098a;
            new q3().postDelayed(new j2(this, str, i16, translateMessageResultEvent), i16 == 5 ? 2000 : 0);
        }
        return false;
    }
}
