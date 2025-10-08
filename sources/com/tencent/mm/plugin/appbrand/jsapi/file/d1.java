package com.tencent.mm.plugin.appbrand.jsapi.file;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.plugin.appbrand.jsapi.file.OpenFileRequest;

/* loaded from: classes8.dex */
public class d1 implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f76265a;

    /* renamed from: b */
    public final /* synthetic */ Context f76266b;

    /* renamed from: c */
    public final /* synthetic */ int f76267c;

    /* renamed from: d */
    public final /* synthetic */ h1 f76268d;

    public d1(h1 h1Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, Context context, int i16) {
        this.f76268d = h1Var;
        this.f76265a = lVar;
        this.f76266b = context;
        this.f76267c = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        String str;
        int i16;
        OpenFileRequest.OpenResult openResult = (OpenFileRequest.OpenResult) appBrandProxyUIProcessTask$ProcessResult;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f76265a;
        if (lVar.isRunning()) {
            h1 h1Var = this.f76268d;
            if (openResult == null || (i16 = openResult.f76240d) == 2147483645) {
                str = "fail env error";
            } else if (i16 != 0) {
                switch (i16) {
                    case 2147483646:
                        str = "fail no third apps supported";
                        break;
                    case Integer.MAX_VALUE:
                        str = "fail user cancel";
                        break;
                    default:
                        str = "fail file type not supported " + openResult.f76240d;
                        break;
                }
            } else {
                h1Var.f76294h = new fa1.a(new s83.i((Activity) this.f76266b));
                str = "ok";
            }
            lVar.a(this.f76267c, h1Var.o(str));
        }
    }
}
