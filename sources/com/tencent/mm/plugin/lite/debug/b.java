package com.tencent.mm.plugin.lite.debug;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes6.dex */
public abstract class b {
    public static void a(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("appId", str);
        bundle.putString("qr_url_query_string", str2);
        d0.d(a3.f181961b, bundle, d.class, new a());
    }
}
