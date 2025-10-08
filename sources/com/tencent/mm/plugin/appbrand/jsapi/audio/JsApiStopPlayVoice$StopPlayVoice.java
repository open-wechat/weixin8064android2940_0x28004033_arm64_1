package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes8.dex */
class JsApiStopPlayVoice$StopPlayVoice extends MainProcessTask {
    public static final Parcelable.Creator<JsApiStopPlayVoice$StopPlayVoice> CREATOR = new e3();

    private JsApiStopPlayVoice$StopPlayVoice() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        x3.h(new d3(this));
    }
}
