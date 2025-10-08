package com.tencent.mm.plugin.appbrand.jsapi.audio;

import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;

/* loaded from: classes8.dex */
class JsApiStopRecordVoice$StopRecordVoice extends MainProcessTask {
    public static final Parcelable.Creator<JsApiStopRecordVoice$StopRecordVoice> CREATOR = new i3();

    private JsApiStopRecordVoice$StopRecordVoice() {
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() {
        zc1.k0.a().postToWorker(new h3(this));
    }
}
