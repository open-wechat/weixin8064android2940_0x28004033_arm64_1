package com.tencent.mm.plugin.appbrand.appcache;

import org.chromium.net.UrlResponseInfo;
import org.chromium.net.apihelpers.ByteArrayCronetCallback;

/* loaded from: classes8.dex */
public class h5 extends ByteArrayCronetCallback {
    @Override // org.chromium.net.apihelpers.ImplicitFlowControlCallback
    public boolean shouldFollowRedirect(UrlResponseInfo urlResponseInfo, String str) {
        return true;
    }
}
