package com.tencent.mapsdk.internal;

import com.tencent.map.tools.net.NetRequest;
import com.tencent.map.tools.net.NetResponse;
import com.tencent.map.tools.net.exception.FileUploadResetException;
import com.tencent.map.tools.net.processor.RequestProcessor;

/* loaded from: classes11.dex */
public final class mi extends me implements RequestProcessor {
    @Override // com.tencent.map.tools.net.processor.RequestProcessor
    public final void onRequest(NetRequest netRequest) {
        netRequest.setRespHeaders("User-ReturnCode");
    }

    @Override // com.tencent.mapsdk.internal.me, com.tencent.map.tools.net.processor.ResponseProcessor
    public final void onResponse(NetResponse netResponse) throws NumberFormatException {
        String headerField = netResponse.getHeaderField("User-ReturnCode");
        int i16 = Integer.parseInt(headerField);
        if (i16 != 0) {
            if (i16 == -2) {
                netResponse.exception(new FileUploadResetException());
            }
            netResponse.exception(new Exception("FileUploader user error:".concat(String.valueOf(headerField))));
        }
    }
}
