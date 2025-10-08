package com.tencent.mm.plugin.appbrand.jsapi.backgroundfetch;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class h implements r {

    /* renamed from: d */
    public final /* synthetic */ c0 f75381d;

    /* renamed from: e */
    public final /* synthetic */ int f75382e;

    /* renamed from: f */
    public final /* synthetic */ k f75383f;

    public h(k kVar, c0 c0Var, int i16) {
        this.f75383f = kVar;
        this.f75381d = c0Var;
        this.f75382e = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCString iPCString = (IPCString) obj;
        m2.j("MicroMsg.AppBrand.JsApiTriggerBackgroundFetch", "result:%s", iPCString);
        k kVar = this.f75383f;
        int i16 = this.f75382e;
        c0 c0Var = this.f75381d;
        if (iPCString == null || x8.K0(iPCString.f64406d)) {
            c0Var.a(i16, kVar.o("fail"));
        } else {
            c0Var.a(i16, kVar.o(iPCString.f64406d));
        }
    }
}
