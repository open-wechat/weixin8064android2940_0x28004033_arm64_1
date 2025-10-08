package com.tencent.xweb;

import com.tencent.rtmp.TXLiveConstants;
import org.chromium.support_lib_boundary.util.Features;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class k1 {
    public static boolean a(String str) {
        if (WebView.J0()) {
            return r5.n.a(str);
        }
        if (WebView.K0() && WebView.f204181q) {
            return str.equals("PROXY_OVERRIDE") ? XWalkEnvironment.o() && XWalkEnvironment.f(TXLiveConstants.PLAY_EVT_STREAM_SWITCH_SUCC) : str.equals(Features.PROXY_OVERRIDE_REVERSE_BYPASS) && XWalkEnvironment.o() && XWalkEnvironment.f(2016);
        }
        return false;
    }
}
