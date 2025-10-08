package com.tencent.mm.plugin.appbrand.jsapi.h5_interact;

import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;

/* loaded from: classes3.dex */
final class d implements j {
    private d() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        SendDataToH5FromMiniProgramEvent sendDataToH5FromMiniProgramEvent = (SendDataToH5FromMiniProgramEvent) obj;
        if (sendDataToH5FromMiniProgramEvent != null) {
            sendDataToH5FromMiniProgramEvent.e();
        }
    }
}
