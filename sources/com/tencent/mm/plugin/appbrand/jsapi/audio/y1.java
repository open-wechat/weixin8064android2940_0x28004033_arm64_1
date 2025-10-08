package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.text.TextUtils;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.autogen.events.AudioPlayerEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class y1 extends a {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.l f74850d;

    /* renamed from: e, reason: collision with root package name */
    public String f74851e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f74852f;

    /* renamed from: g, reason: collision with root package name */
    public int f74853g;

    /* renamed from: h, reason: collision with root package name */
    public String f74854h;

    /* renamed from: i, reason: collision with root package name */
    public final IListener f74855i;

    public y1(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f74855i = new IListener<AudioPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.jsapi.audio.JsApiSetAudioState$AudioPlayerEventListenerTask$1
            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                AudioPlayerEvent audioPlayerEvent = (AudioPlayerEvent) iEvent;
                String str = audioPlayerEvent.f51336g.f212881e;
                y1 y1Var = this.f74598d;
                boolean zEquals = y1Var.f74851e.equals(str);
                dl.g0 g0Var = audioPlayerEvent.f51336g;
                if (!zEquals) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiSetAudioState", "appId is not equals preAppId, don't send any event, appId:%s, eventAppId:%s, action:%d", y1Var.f74851e, str, Integer.valueOf(g0Var.f212877a));
                    return false;
                }
                HashMap map = new HashMap();
                String str2 = g0Var.f212880d;
                y1Var.f74854h = g0Var.f212879c;
                map.put("state", str2);
                map.put("audioId", y1Var.f74854h);
                int i16 = g0Var.f212877a;
                y1Var.f74853g = i16;
                if (i16 == 4) {
                    map.put("errMsg", g0Var.f212883g);
                    map.put("errCode", Integer.valueOf(g0Var.f212882f));
                } else if (i16 == 11) {
                    map.put(AppMeasurement.Param.TIMESTAMP, Long.valueOf(System.currentTimeMillis()));
                }
                y1Var.f74852f = new JSONObject(map).toString();
                com.tencent.mm.plugin.appbrand.jsapi.l lVar2 = y1Var.f74850d;
                if (lVar2 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiSetAudioState", "server is null", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Audio.JsApiSetAudioState", "AudioListenerTask action:%d, retJson:%s", Integer.valueOf(y1Var.f74853g), y1Var.f74852f);
                    if (x8.K0(y1Var.f74852f)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.JsApiSetAudioState", "jsonResult is null, err", null);
                    } else {
                        z1 z1Var = new z1();
                        c41.a aVarA = d.INSTANCE.a(y1Var.f74851e);
                        if (aVarA == null || aVarA.a(y1Var.f74854h) == null) {
                            z1Var.p(lVar2);
                            z1Var.r(y1Var.f74852f);
                            z1Var.m();
                        } else {
                            z1Var.p(lVar2);
                            z1Var.r(y1Var.f74852f);
                            z1Var.n(aVarA.a(y1Var.f74854h));
                        }
                    }
                }
                return true;
            }
        };
        this.f74850d = lVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.audio.u
    public void a() {
        x91.a.c(this.f74851e);
        String str = this.f74851e;
        IListener iListener = this.f74855i;
        if (TextUtils.isEmpty(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.AppBrandAudioClientService", "appId is empty", null);
            return;
        }
        if (iListener == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Audio.AppBrandAudioClientService", "listener is null", null);
            return;
        }
        HashMap map = (HashMap) x91.a.f421569b;
        if (map.containsKey(str)) {
            x91.a.c(str);
        }
        map.put(str, iListener);
        ArrayList arrayList = x91.a.f421570c;
        if (!arrayList.contains(str)) {
            arrayList.add(str);
        }
        iListener.alive();
    }
}
