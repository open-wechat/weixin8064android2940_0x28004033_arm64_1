package com.tencent.mm.plugin.appbrand.complaint;

import bv4.n0;
import com.tencent.mm.plugin.webview.model.g4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import kotlin.Metadata;
import xb0.d4;
import yb0.k3;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0004\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00000\u0000 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "kotlin.jvm.PlatformType", "<anonymous parameter 0>", "Lcom/tencent/mm/ipcinvoker/r;", "<anonymous parameter 1>", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/ipcinvoker/type/IPCVoid;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class d<InputType, ResultType> implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d */
    public static final d f72759d = new d();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        f.f72761d.getClass();
        StringBuilder sb6 = new StringBuilder("cleanCacheDir, cacheDir:");
        String str = f.f72763f;
        sb6.append(str);
        m2.j("MicroMsg.AppBrandComplaintService", sb6.toString(), null);
        w6.f(str);
        for (String str2 : f.f72762e) {
            ((d4) ((k3) n0.c(k3.class))).getClass();
            g4 g4Var = g4.f172862b;
            g4Var.getClass();
            if (x8.K0(str2)) {
                m2.e("MicroMsg.WebViewJSSDKFileItemManager", "removeJSSDKFileItem, local id is null", null);
            } else {
                m2.j("MicroMsg.WebViewJSSDKFileItemManager", "removeJSSDKFileItem, localId:%s", str2);
                g4Var.f172863a.remove(str2);
            }
        }
    }
}
