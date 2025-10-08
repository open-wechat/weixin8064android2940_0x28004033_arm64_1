package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import com.tencent.mm.libmmwebrtc.MMWebRTCBinding;
import com.tencent.mm.plugin.appbrand.page.h7;
import org.json.JSONObject;
import org.webrtc.VideoSink;

/* loaded from: classes8.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final k0 f78919a = new k0();

    public final i0 a(JSONObject jSONObject, VideoSink videoSink, com.tencent.mm.plugin.appbrand.jsapi.l appBrandComponent, j0 opCode) {
        MMWebRTCBinding mMWebRTCBinding;
        kotlin.jvm.internal.o.g(videoSink, "videoSink");
        kotlin.jvm.internal.o.g(appBrandComponent, "appBrandComponent");
        kotlin.jvm.internal.o.g(opCode, "opCode");
        if (jSONObject == null) {
            return i0.f78909g;
        }
        int iOptInt = jSONObject.optInt("mediaStreamTrackId");
        if (appBrandComponent instanceof com.tencent.luggage.sdk.jsapi.component.service.x) {
            com.tencent.luggage.sdk.jsapi.component.service.z zVar = ((com.tencent.luggage.sdk.jsapi.component.service.x) appBrandComponent).L;
            synchronized (zVar) {
                mMWebRTCBinding = zVar.f29068h;
            }
        } else if (appBrandComponent instanceof com.tencent.luggage.sdk.jsapi.component.b) {
            com.tencent.luggage.sdk.jsapi.component.service.z zVar2 = ((h7) ((com.tencent.luggage.sdk.jsapi.component.b) appBrandComponent)).c1().L;
            synchronized (zVar2) {
                mMWebRTCBinding = zVar2.f29068h;
            }
        } else {
            mMWebRTCBinding = null;
        }
        if (mMWebRTCBinding == null) {
            return i0.f78907e;
        }
        if (!mMWebRTCBinding.isRunning()) {
            return i0.f78908f;
        }
        int iOrdinal = opCode.ordinal();
        if (iOrdinal == 0) {
            return mMWebRTCBinding.addOrUpdateStreamToVideoSink(videoSink, iOptInt) ? i0.f78906d : i0.f78910h;
        }
        if (iOrdinal == 1) {
            return mMWebRTCBinding.removeStreamFromVideoSink(videoSink, iOptInt) ? i0.f78906d : i0.f78910h;
        }
        throw new oh5.j();
    }
}
