package com.tencent.mm.plugin.appbrand.jsapi.bizvideochannel;

import com.tencent.luggage.sdk.launching.h;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;
import r11.f;

/* loaded from: classes.dex */
public final class b implements f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f75524d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f75525e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f75526f;

    public b(h hVar, h0 h0Var, AppBrandRuntime appBrandRuntime) {
        this.f75524d = hVar;
        this.f75525e = h0Var;
        this.f75526f = appBrandRuntime;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        m2.j("MicroMsg.JsApiOpenWebViewUseFastLoad", "appId:" + str + ", state:" + bVar, null);
        if (bVar == r11.b.BACKGROUND) {
            h hVar = this.f75524d;
            if (hVar != null) {
                Object obj = this.f75525e.f292782d;
                String string = obj != null ? obj.toString() : null;
                if (string == null) {
                    string = "";
                }
                hVar.a(new IPCString(string));
            }
            this.f75526f.n();
            r11.h hVar2 = this.f75526f.M;
            if (hVar2 != null) {
                hVar2.c(this);
            }
        }
    }
}
