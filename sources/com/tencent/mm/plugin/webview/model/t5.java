package com.tencent.mm.plugin.webview.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class t5 {

    /* renamed from: a */
    public final HashMap f173058a = new HashMap();

    public t5(w5 w5Var) {
    }

    public void a(String str, boolean z16) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewReporter", "WebviewOpenUrl.stopLoadUrl failed, url is null", null);
            return;
        }
        HashMap map = this.f173058a;
        if (map.containsKey(str)) {
            if (!z16) {
                map.put(str, -1L);
            } else {
                map.put(str, Long.valueOf(System.currentTimeMillis() - ((Long) map.get(str)).longValue()));
            }
        }
    }
}
