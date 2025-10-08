package com.tencent.mm.plugin.emoji.model;

import com.tencent.mm.autogen.events.EmotionStateChangeEvent;
import com.tencent.mm.autogen.events.FlutterMethodCallEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.u4;
import dl.wd;
import nt0.o8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
class FlutterEmotionLogic$2 extends IListener<EmotionStateChangeEvent> {
    public FlutterEmotionLogic$2(o0 o0Var, androidx.lifecycle.y yVar) {
        super(yVar);
        this.__eventId = 449099204;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) throws JSONException {
        EmotionStateChangeEvent emotionStateChangeEvent = (EmotionStateChangeEvent) iEvent;
        JSONObject jSONObject = new JSONObject();
        try {
            u4 u4Var = emotionStateChangeEvent.f51454g;
            jSONObject.put("ProductID", u4Var.f214206a);
            jSONObject.put("Progress", u4Var.f214208c);
            jSONObject.put("Status", u4Var.f214207b);
            jSONObject.put("CDNClientID", u4Var.f214209d);
        } catch (Exception unused) {
        }
        FlutterMethodCallEvent flutterMethodCallEvent = new FlutterMethodCallEvent();
        wd wdVar = flutterMethodCallEvent.f51689g;
        wdVar.f214464a = true;
        wdVar.f214465b = new o8("onEmotionDownloadCallback", jSONObject.toString());
        flutterMethodCallEvent.d(new n0(this));
        return false;
    }
}
