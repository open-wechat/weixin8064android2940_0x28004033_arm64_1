package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.os.Build;
import java.util.HashMap;

/* loaded from: classes.dex */
public class k1 extends s5 {
    @Override // zc.c
    public String b() {
        return "getSystemInfo";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        HashMap map = new HashMap();
        map.put("osVersion", Integer.valueOf(Build.VERSION.SDK_INT));
        map.put("cpuCores", Integer.valueOf(q7.b.d()));
        map.put("cpuFreqHz", Integer.valueOf(q7.b.b()));
        map.put("memory", Long.valueOf(q7.b.e(com.tencent.mm.sdk.platformtools.a3.f181960a)));
        map.put("brand", Build.BRAND);
        map.put("model", vn.w0.m());
        bVar.d(map);
    }
}
