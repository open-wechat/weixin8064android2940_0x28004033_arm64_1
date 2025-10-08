package com.tencent.mm.plugin.appbrand.jsruntime;

import com.tencent.mm.appbrand.commonjni.AppBrandJsBridgeBinding;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f79084d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f79085e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f79086f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n f79087g;

    public l(n nVar, int i16, String str, String str2) {
        this.f79087g = nVar;
        this.f79084d = i16;
        this.f79085e = str;
        this.f79086f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        n nVar = this.f79087g;
        AppBrandJsBridgeBinding appBrandJsBridgeBinding = nVar.f79105e;
        int i16 = this.f79084d;
        if (appBrandJsBridgeBinding == null) {
            nVar.f79105e = new AppBrandJsBridgeBinding();
            m2.j("MicroMsg.AppBrandJ2V8Context", "nativeCreateRuntime triggered by invokeCallbackHandler callbackId[%d]", Integer.valueOf(i16));
            nVar.f79105e.createRuntime(nVar.Q(), nVar.L());
        }
        nVar.f79105e.invokeCallbackHandler(i16, this.f79085e, this.f79086f);
    }
}
