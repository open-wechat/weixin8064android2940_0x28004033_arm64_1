package com.tencent.mapsdk.internal;

import com.tencent.map.tools.net.NetResponse;
import com.tencent.map.tools.net.NetUtil;
import com.tencent.map.tools.net.processor.ResponseProcessor;
import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes11.dex */
public class me implements ResponseProcessor {
    @Override // com.tencent.map.tools.net.processor.ResponseProcessor
    public void onResponse(NetResponse netResponse) throws IOException {
        try {
            if (netResponse.available()) {
                netResponse.data = NetUtil.toBytesThrow(netResponse.dataStream);
            }
        } catch (IOException unused) {
        } catch (Throwable th6) {
            kt.a((Closeable) netResponse.dataStream);
            netResponse.dataStream = null;
            throw th6;
        }
        kt.a((Closeable) netResponse.dataStream);
        netResponse.dataStream = null;
    }
}
