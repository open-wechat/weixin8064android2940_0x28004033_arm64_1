package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Build;
import com.eclipsesource.mmv8.Platform;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class jf extends lf {
    public void a(JSONObject config) {
        kotlin.jvm.internal.o.g(config, "config");
        kf kfVar = lf.f76703a;
        kfVar.a(config, "platform", Platform.ANDROID);
        kfVar.a(config, "brand", Build.BRAND);
        kfVar.a(config, "model", vn.w0.m());
        try {
            config.put("nativeBufferEnabled", Boolean.TRUE);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WASnapshotConfigProvider", e16, "put with key(nativeBufferEnabled)", new Object[0]);
        }
    }
}
