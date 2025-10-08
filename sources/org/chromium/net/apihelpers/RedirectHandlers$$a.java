package org.chromium.net.apihelpers;

import org.chromium.net.UrlResponseInfo;

/* loaded from: classes15.dex */
public final /* synthetic */ class RedirectHandlers$$a implements RedirectHandler {
    @Override // org.chromium.net.apihelpers.RedirectHandler
    public final boolean shouldFollowRedirect(UrlResponseInfo urlResponseInfo, String str) {
        return RedirectHandlers.lambda$neverFollow$0(urlResponseInfo, str);
    }
}
