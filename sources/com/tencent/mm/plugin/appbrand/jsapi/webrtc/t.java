package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONObject;
import vn.w0;

/* loaded from: classes8.dex */
public final class t extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1206;
    public static final String NAME = "requestSRFile";

    /* renamed from: g, reason: collision with root package name */
    public String f78928g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f78929h = "";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        if (lVar == null) {
            m2.s("MicroMsg.JsApiRequestSRFile", "invoke, env is null", null);
            return;
        }
        if (w0.q()) {
            this.f78928g = "https://mmgame.qpic.cn/h5/minigame/cloudgame/arm64-v8a.zip";
            this.f78929h = "1ac39c1bb2d8db344b671a40401c4b9a";
        } else {
            this.f78928g = "https://mmgame.qpic.cn/h5/minigame/cloudgame/armeabi-v7a.zip";
            this.f78929h = "da7b68479bd4bd7b510bb66105e65795";
        }
        String cdnUrl = this.f78928g;
        String fileMd5 = this.f78929h;
        kotlin.jvm.internal.o.g(cdnUrl, "cdnUrl");
        kotlin.jvm.internal.o.g(fileMd5, "fileMd5");
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new JsApiRequestSRFile$GetDownloadInfo(cdnUrl, fileMd5), r.class, new s(lVar, i16, this));
    }
}
