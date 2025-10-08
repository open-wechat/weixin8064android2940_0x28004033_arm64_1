package com.tencent.mm.feature.emoji;

import com.tencent.mm.autogen.events.EmotionStateChangeEvent;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.si;
import java.util.HashMap;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class EmoticonJsApiDownloadModel extends androidx.lifecycle.c1 {

    /* renamed from: h, reason: collision with root package name */
    public static final n2 f62205h = new n2(null);

    /* renamed from: i, reason: collision with root package name */
    public static final HashMap f62206i = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public long f62207d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f62208e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final IListener f62209f;

    /* renamed from: g, reason: collision with root package name */
    public final IListener f62210g;

    public EmoticonJsApiDownloadModel() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<EmotionStateChangeEvent> iListener = new IListener<EmotionStateChangeEvent>(b0Var) { // from class: com.tencent.mm.feature.emoji.EmoticonJsApiDownloadModel$emoticonStateListener$1
            {
                this.__eventId = 449099204;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException {
                EmotionStateChangeEvent event = (EmotionStateChangeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.u4 u4Var = event.f51454g;
                String str = u4Var.f214206a;
                int i16 = u4Var.f214208c;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                int i17 = u4Var.f214207b;
                if (i17 != 7 && i17 != 6) {
                    jSONObject2.put("status", 1);
                } else if (i16 == 100) {
                    jSONObject2.put("status", 3);
                } else {
                    jSONObject2.put("status", 2);
                    jSONObject2.put("progress", Float.valueOf(i16 / 100.0f));
                }
                jSONObject.put(str, jSONObject2);
                EmoticonJsApiDownloadModel emoticonJsApiDownloadModel = this.f62211d;
                if (!emoticonJsApiDownloadModel.f62208e.contains(str)) {
                    return false;
                }
                n2 n2Var = EmoticonJsApiDownloadModel.f62205h;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmoticonJsApiDownloadModel", "callback: publish " + emoticonJsApiDownloadModel.f62207d + ", " + str + ' ' + jSONObject, null);
                ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ad(emoticonJsApiDownloadModel.f62207d, "onStoreEmoticonDownloadUpdate", jSONObject);
                return false;
            }
        };
        this.f62209f = iListener;
        IListener<LiteAppLifeCycleEvent> iListener2 = new IListener<LiteAppLifeCycleEvent>(b0Var) { // from class: com.tencent.mm.feature.emoji.EmoticonJsApiDownloadModel$liteAppDestroyListener$1
            {
                this.__eventId = 1907495603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LiteAppLifeCycleEvent event = (LiteAppLifeCycleEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                si siVar = event.f51815g;
                if (siVar.f214096a != 3) {
                    return false;
                }
                EmoticonJsApiDownloadModel emoticonJsApiDownloadModel = this.f62212d;
                long j16 = emoticonJsApiDownloadModel.f62207d;
                Long l16 = siVar.f214099d;
                if (l16 == null || j16 != l16.longValue()) {
                    return false;
                }
                emoticonJsApiDownloadModel.onCleared();
                return false;
            }
        };
        this.f62210g = iListener2;
        iListener.alive();
        iListener2.alive();
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        this.f62209f.dead();
        this.f62210g.dead();
        long j16 = this.f62207d;
        HashMap map = f62206i;
        synchronized (map) {
        }
    }
}
