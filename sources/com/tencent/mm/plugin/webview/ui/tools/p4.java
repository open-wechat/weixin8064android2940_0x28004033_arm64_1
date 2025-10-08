package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.wechat.aff.misc.WebViewManager;
import com.tencent.wechat.aff.misc.WebViewProto;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes6.dex */
public final class p4 implements WebViewManager.ReadDynamicMenuConfigCallback {

    /* renamed from: a */
    public final /* synthetic */ di5.l f176580a;

    public p4(di5.l lVar) {
        this.f176580a = lVar;
    }

    @Override // com.tencent.wechat.aff.misc.WebViewManager.ReadDynamicMenuConfigCallback
    public final void complete(WebViewProto.ReadDynamicMenuConfigResp readDynamicMenuConfigResp) {
        di5.l lVar = this.f176580a;
        List<WebViewProto.DynamicMenuConfig> configsList = readDynamicMenuConfigResp.getConfigsList();
        kotlin.jvm.internal.o.f(configsList, "getConfigsList(...)");
        lVar.invoke(configsList);
        r4 r4Var = r4.f176652a;
        List<WebViewProto.DynamicMenuConfig> configsList2 = readDynamicMenuConfigResp.getConfigsList();
        kotlin.jvm.internal.o.f(configsList2, "getConfigsList(...)");
        synchronized (r4Var) {
            r4.f176656e = new WeakReference(configsList2);
        }
    }
}
