package com.tencent.mapsdk.internal;

import com.tencent.map.tools.net.NetRequest;
import com.tencent.map.tools.net.processor.RequestProcessor;

/* loaded from: classes11.dex */
public final class mf implements RequestProcessor {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f31855a;

    private mf(boolean z16) {
        this.f31855a = z16;
    }

    public static mf a(boolean z16) {
        return new mf(z16);
    }

    @Override // com.tencent.map.tools.net.processor.RequestProcessor
    public final void onRequest(NetRequest netRequest) {
        if (this.f31855a) {
            String strReplaceFirst = netRequest.url;
            if (strReplaceFirst.startsWith("http://")) {
                strReplaceFirst = strReplaceFirst.replaceFirst("http://", "https://");
            }
            netRequest.url = strReplaceFirst;
        }
    }
}
