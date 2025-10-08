package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.wechat.aff.misc.WebViewManager;
import com.tencent.wechat.aff.misc.WebViewProto;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes6.dex */
public final class o4 {

    /* renamed from: a, reason: collision with root package name */
    public List f176562a;

    /* renamed from: b, reason: collision with root package name */
    public final CountDownLatch f176563b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    public o4() {
        ph5.p0 p0Var = ph5.p0.f327427d;
        this.f176562a = p0Var;
        this.f176563b = new CountDownLatch(1);
        r4 r4Var = r4.f176652a;
        if (!r4.f176655d) {
            r4.f176655d = true;
            ho.e eVarA = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).a();
            ho.d dVar = r4.f176654c;
            synchronized (eVarA) {
                eVarA.f263470d.add(dVar);
            }
        }
        n4 n4Var = new n4(this);
        synchronized (r4Var) {
            ?? r46 = (List) r4.f176656e.get();
            p0Var = r46 != 0 ? r46 : p0Var;
        }
        if (!p0Var.isEmpty()) {
            n4Var.invoke(p0Var);
            return;
        }
        WebViewProto.ReadDynamicMenuConfigReq.Builder builderNewBuilder = WebViewProto.ReadDynamicMenuConfigReq.newBuilder();
        builderNewBuilder.setConfigFilePath(ho.e.c(1));
        for (String str : r4.f176653b) {
            builderNewBuilder.addMenuConfigNames(str);
        }
        WebViewManager.getInstance().readDynamicMenuConfigAsync((WebViewProto.ReadDynamicMenuConfigReq) builderNewBuilder.build(), new p4(n4Var));
    }
}
