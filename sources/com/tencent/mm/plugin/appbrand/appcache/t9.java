package com.tencent.mm.plugin.appbrand.appcache;

import android.webkit.WebResourceResponse;
import com.tencent.mapsdk.internal.rv;
import java.io.InputStream;

/* loaded from: classes8.dex */
public final class t9 implements q9 {
    public t9(n9 n9Var) {
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.q9
    public Object a(String str, InputStream inputStream) {
        return new WebResourceResponse(mt4.g.c(str), rv.f32703b, inputStream);
    }
}
