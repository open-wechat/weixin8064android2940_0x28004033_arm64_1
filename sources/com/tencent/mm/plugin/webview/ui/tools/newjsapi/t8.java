package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Looper;
import com.tencent.mm.autogen.events.FinderCnyPostDanmakuEvent;
import com.tencent.mm.autogen.events.OnFinderCnyPostDanmakuCallbackEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.pm;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/t8;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiPostFinderDanmuku$PostDanmakuData;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class t8 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, final com.tencent.mm.ipcinvoker.r rVar) throws JSONException {
        JsApiPostFinderDanmuku$PostDanmakuData jsApiPostFinderDanmuku$PostDanmakuData = (JsApiPostFinderDanmuku$PostDanmakuData) obj;
        try {
            FinderCnyPostDanmakuEvent finderCnyPostDanmakuEvent = new FinderCnyPostDanmakuEvent();
            dl.ta taVar = finderCnyPostDanmakuEvent.f51609g;
            taVar.f214147a = 101;
            boolean z16 = true;
            try {
                JSONObject jSONObject = new JSONObject(jsApiPostFinderDanmuku$PostDanmakuData != null ? jsApiPostFinderDanmuku$PostDanmakuData.f175844d : null);
                try {
                    if (jSONObject.has("businessType")) {
                        jSONObject.getInt("businessType");
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e16);
                }
                try {
                    if (jSONObject.has("finderJumpId")) {
                        jSONObject.getString("finderJumpId");
                    }
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e17);
                }
                try {
                    if (jSONObject.has("commentScene")) {
                        jSONObject.getInt("commentScene");
                    }
                } catch (Exception e18) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e18);
                }
                try {
                    if (jSONObject.has("actionType")) {
                        jSONObject.getInt("actionType");
                    }
                } catch (Exception e19) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e19);
                }
                try {
                } catch (Exception e26) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeGetString", "", e26);
                }
                String string = jSONObject.has("content") ? jSONObject.getString("content") : null;
                taVar.f214148b = string;
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPostFinderDanmuku", String.valueOf(jsApiPostFinderDanmuku$PostDanmakuData != null ? jsApiPostFinderDanmuku$PostDanmakuData.f175844d : null), null);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPostFinderDanmuku", "PostDanmakuEvent: " + taVar.f214148b, null);
            String str = taVar.f214148b;
            if (str != null && str.length() != 0) {
                z16 = false;
            }
            if (!z16) {
                finderCnyPostDanmakuEvent.b(Looper.getMainLooper());
                final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
                new IListener<OnFinderCnyPostDanmakuCallbackEvent>(b0Var) { // from class: com.tencent.mm.plugin.webview.ui.tools.newjsapi.JsApiPostFinderDanmuku$PostFinderDanmakuTask$invoke$danmukuEventListener$1
                    {
                        this.__eventId = 343169663;
                    }

                    @Override // com.tencent.mm.sdk.event.IListener
                    public boolean callback(IEvent iEvent) throws JSONException {
                        OnFinderCnyPostDanmakuCallbackEvent event = (OnFinderCnyPostDanmakuCallbackEvent) iEvent;
                        com.tencent.mm.ipcinvoker.r rVar2 = rVar;
                        kotlin.jvm.internal.o.g(event, "event");
                        pm pmVar = event.f51916g;
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            pmVar.getClass();
                            jSONObject2.put("businessType", 0);
                            jSONObject2.put("finderJumpId", (Object) null);
                            jSONObject2.put("commentScene", 0);
                            jSONObject2.put("actionType", pmVar.f213858b);
                            jSONObject2.put("content", pmVar.f213859c);
                        } catch (Exception e27) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPostFinderDanmuku", String.valueOf(e27), null);
                            jSONObject2.put("actionType", 0);
                            if (rVar2 != null) {
                                String string2 = jSONObject2.toString();
                                kotlin.jvm.internal.o.f(string2, "toString(...)");
                                rVar2.a(new JsApiPostFinderDanmuku$PostDanmakuData(string2));
                            }
                        }
                        if (rVar2 != null) {
                            String string3 = jSONObject2.toString();
                            kotlin.jvm.internal.o.f(string3, "toString(...)");
                            rVar2.a(new JsApiPostFinderDanmuku$PostDanmakuData(string3));
                        }
                        dead();
                        return true;
                    }
                }.alive();
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("actionType", 0);
            if (rVar != null) {
                String string2 = jSONObject2.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                rVar.a(new JsApiPostFinderDanmuku$PostDanmakuData(string2));
            }
        } catch (Exception e27) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiPostFinderDanmuku", e27, "PostFinderDanmakuTask exception", new Object[0]);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("actionType", 0);
            if (rVar != null) {
                String string3 = jSONObject3.toString();
                kotlin.jvm.internal.o.f(string3, "toString(...)");
                rVar.a(new JsApiPostFinderDanmuku$PostDanmakuData(string3));
            }
        }
    }
}
