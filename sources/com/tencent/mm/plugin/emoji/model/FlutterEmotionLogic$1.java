package com.tencent.mm.plugin.emoji.model;

import com.tencent.mm.autogen.events.FlutterMethodCallEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.wd;

/* loaded from: classes10.dex */
class FlutterEmotionLogic$1 extends IListener<FlutterMethodCallEvent> {
    public FlutterEmotionLogic$1(o0 o0Var, androidx.lifecycle.y yVar) {
        super(yVar);
        this.__eventId = 1637645679;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        wd wdVar = ((FlutterMethodCallEvent) iEvent).f51689g;
        if (wdVar.f214464a) {
            return false;
        }
        wdVar.f214465b.getClass();
        return false;
    }
}
