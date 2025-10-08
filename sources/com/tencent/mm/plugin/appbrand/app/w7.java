package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes8.dex */
public class w7 implements Runnable {
    public w7(PluginAppBrand pluginAppBrand) {
    }

    @Override // java.lang.Runnable
    public void run() {
        ma maVar = new ma();
        if (wc.e.f390418a != null) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.LuggageBoot", "do not setup more than once.", null);
        } else {
            wc.e.f390418a = maVar;
            maVar.b(new wc.a());
        }
    }
}
