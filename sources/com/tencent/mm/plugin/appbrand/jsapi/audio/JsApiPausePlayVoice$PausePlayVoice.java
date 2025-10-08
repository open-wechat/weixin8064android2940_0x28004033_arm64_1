package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes8.dex */
class JsApiPausePlayVoice$PausePlayVoice extends MainProcessTask {
    public static final Parcelable.Creator<JsApiPausePlayVoice$PausePlayVoice> CREATOR = new w1();

    private JsApiPausePlayVoice$PausePlayVoice() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        x3.h(new v1(this));
    }
}
