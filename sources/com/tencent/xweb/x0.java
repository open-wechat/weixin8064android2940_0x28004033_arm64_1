package com.tencent.xweb;

import android.net.Uri;
import java.util.Map;

/* loaded from: classes6.dex */
public interface x0 {
    String getMethod();

    Map getRequestHeaders();

    Uri getUrl();

    boolean hasGesture();

    boolean isForMainFrame();

    boolean isRedirect();
}
