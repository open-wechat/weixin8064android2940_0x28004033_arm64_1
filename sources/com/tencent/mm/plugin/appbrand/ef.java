package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class ef implements com.tencent.mm.plugin.appbrand.utils.b3 {
    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void b(String str) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SourceMapUtil", "hy: Inject '%s' Script Failed: %s", "WASourceMap.js", str);
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void onSuccess(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SourceMapUtil", "hy: Inject '%s' Script Success: %s", "WASourceMap.js", str);
    }
}
