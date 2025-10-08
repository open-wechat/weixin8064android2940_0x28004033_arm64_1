package com.tencent.mm.plugin.appbrand.app;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.appcache.WABSPatch;
import com.tencent.mm.plugin.appbrand.service.IBSPatchJNIService;

@cv4.b
/* loaded from: classes6.dex */
public class BSPatchJNIWrapper extends bv4.w implements IBSPatchJNIService {
    @Override // com.tencent.mm.plugin.appbrand.service.IBSPatchJNIService
    public int bspatch(String str, String str2, String str3) {
        return WABSPatch.bspatch(str, str2, str3);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        BSPatchJNIWrapper.class.getClassLoader();
        eo.d0.n("appbrandcommon");
    }
}
