package com.tencent.mm.feature.emoji;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class n2 {
    public n2(kotlin.jvm.internal.i iVar) {
    }

    public final EmoticonJsApiDownloadModel a(long j16) {
        EmoticonJsApiDownloadModel emoticonJsApiDownloadModel;
        HashMap map = EmoticonJsApiDownloadModel.f62206i;
        synchronized (map) {
            emoticonJsApiDownloadModel = (EmoticonJsApiDownloadModel) map.get(Long.valueOf(j16));
            if (emoticonJsApiDownloadModel == null) {
                emoticonJsApiDownloadModel = new EmoticonJsApiDownloadModel();
                emoticonJsApiDownloadModel.f62207d = j16;
                map.put(Long.valueOf(j16), emoticonJsApiDownloadModel);
            }
        }
        return emoticonJsApiDownloadModel;
    }
}
