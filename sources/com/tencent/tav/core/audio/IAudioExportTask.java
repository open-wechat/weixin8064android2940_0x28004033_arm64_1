package com.tencent.tav.core.audio;

/* loaded from: classes13.dex */
public interface IAudioExportTask {
    void cancel();

    void setExportCallback(ExportCallback exportCallback);

    void start();
}
