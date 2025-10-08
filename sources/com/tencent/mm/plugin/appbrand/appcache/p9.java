package com.tencent.mm.plugin.appbrand.appcache;

import android.webkit.WebResourceResponse;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class p9 {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f71327a;

    static {
        HashMap map = new HashMap();
        f71327a = map;
        map.put(InputStream.class, new r9(null));
        map.put(WebResourceResponse.class, new t9(null));
        map.put(String.class, new s9(null));
        map.put(byte[].class, new o9(null));
    }
}
