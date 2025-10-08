package com.tencent.mm.plugin.appbrand.jsapi.file;

import android.content.Context;
import android.webkit.ValueCallback;
import com.tencent.mm.plugin.appbrand.jsapi.file.OpenFileRequest;

/* loaded from: classes13.dex */
public class o2 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OpenFileRequest.a f76331a;

    public o2(OpenFileRequest.a aVar) {
        this.f76331a = aVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.OpenFileRequest", "openReadFile, receiveValue = %s", str);
        boolean zEquals = "query for feature_wx_float_window successfully".equals(str);
        OpenFileRequest.a aVar = this.f76331a;
        if (zEquals) {
            if (aVar.getAppBrandTaskProxyUI() != null) {
                aVar.getAppBrandTaskProxyUI().f73964z = true;
                ((nc0.w) ((oc0.s) bv4.n0.c(oc0.s.class))).da(aVar.getAppBrandTaskProxyUI().f73956r.s(), false, false, true, aVar.getActivityContext(), aVar.f76243e, aVar.f76244f, aVar.f76245g, aVar.f76246h, 10, aVar.f76249n, aVar.G(true), true, aVar.f76242d, aVar.f76247i);
                return;
            }
            return;
        }
        if ("xwebFileReaderReachEnd".equals(str) || "xwebFileReaderUserOperated".equals(str)) {
            return;
        }
        if (!"fileReaderClosed".equals(str) || aVar.isProcessTerminated()) {
            if ("fileReaderMenuClicked".equals(str)) {
                com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) aVar.getActivityContext(), 1, false);
                i1Var.f198461i = new l2(this);
                i1Var.f198469q = new n2(this);
                i1Var.u();
                return;
            }
            return;
        }
        if (aVar.getAppBrandTaskProxyUI() == null) {
            aVar.finishProcess(null);
        } else if (aVar.getAppBrandTaskProxyUI().f73963y) {
            aVar.finishProcess(null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.OpenFileRequest", "opCallback isFinishCurPage:%s", Boolean.valueOf(aVar.getAppBrandTaskProxyUI().f73963y));
            aVar.getAppBrandTaskProxyUI().f73963y = true;
        }
    }
}
