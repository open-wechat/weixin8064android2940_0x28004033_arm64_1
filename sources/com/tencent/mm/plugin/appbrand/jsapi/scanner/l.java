package com.tencent.mm.plugin.appbrand.jsapi.scanner;

import android.net.Uri;
import android.text.TextUtils;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.autogen.mmdata.rpt.WeappJsApiScanCodePathErrorStruct;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import java.net.URLDecoder;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JsApiScanCode$GetA8KeyTask f78060d;

    /* renamed from: e */
    public final /* synthetic */ HashMap f78061e;

    /* renamed from: f */
    public final /* synthetic */ String f78062f;

    /* renamed from: g */
    public final /* synthetic */ m f78063g;

    public l(m mVar, JsApiScanCode$GetA8KeyTask jsApiScanCode$GetA8KeyTask, HashMap map, String str) {
        this.f78063g = mVar;
        this.f78060d = jsApiScanCode$GetA8KeyTask;
        this.f78061e = map;
        this.f78062f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f78060d.r();
        JsApiScanCode$GetA8KeyTask jsApiScanCode$GetA8KeyTask = this.f78060d;
        if (jsApiScanCode$GetA8KeyTask.f78035g == 26) {
            Uri uri = Uri.parse(jsApiScanCode$GetA8KeyTask.f78036h);
            if (this.f78063g.f78064a.I0().a0().f28810x.equals(uri.getQueryParameter(d4.COL_USERNAME))) {
                String queryParameter = uri.getQueryParameter(ConstantsKinda.INTENT_LITEAPP_PATH);
                boolean z16 = x8.f182599a;
                String strDecode = URLDecoder.decode(queryParameter == null ? "" : queryParameter);
                this.f78061e.put(ConstantsKinda.INTENT_LITEAPP_PATH, strDecode);
                m mVar = this.f78063g;
                p pVar = mVar.f78066c;
                c0 c0Var = mVar.f78064a;
                String str = this.f78062f;
                pVar.getClass();
                k6 k6VarI0 = c0Var.I0();
                if (k6VarI0 != null && !TextUtils.isEmpty(queryParameter) && !TextUtils.isEmpty(strDecode) && !TextUtils.equals(queryParameter, strDecode)) {
                    m2.e("MicroMsg.JsApiScanCode", "checkDecodeError decodePath=%s, doubleDecodePath=%s, result=%s", queryParameter, strDecode, str);
                    WeappJsApiScanCodePathErrorStruct weappJsApiScanCodePathErrorStruct = new WeappJsApiScanCodePathErrorStruct();
                    weappJsApiScanCodePathErrorStruct.f60029d = weappJsApiScanCodePathErrorStruct.b("AppId", k6VarI0.f70470m, true);
                    weappJsApiScanCodePathErrorStruct.f60030e = weappJsApiScanCodePathErrorStruct.b("AppUsername", k6VarI0.Q(), true);
                    weappJsApiScanCodePathErrorStruct.f60031f = k6VarI0.A1();
                    weappJsApiScanCodePathErrorStruct.f60032g = k6VarI0.f70472o.f72851g;
                    weappJsApiScanCodePathErrorStruct.f60033h = weappJsApiScanCodePathErrorStruct.b("InstanceId", String.valueOf(k6VarI0.hashCode()), true);
                    weappJsApiScanCodePathErrorStruct.f60034i = weappJsApiScanCodePathErrorStruct.b("decodePath", queryParameter, true);
                    weappJsApiScanCodePathErrorStruct.f60035j = weappJsApiScanCodePathErrorStruct.b("doubleDecodePath", strDecode, true);
                    weappJsApiScanCodePathErrorStruct.f60036k = weappJsApiScanCodePathErrorStruct.b("result", str, true);
                    weappJsApiScanCodePathErrorStruct.k();
                }
            }
        }
        m mVar2 = this.f78063g;
        mVar2.f78064a.a(mVar2.f78065b, mVar2.f78066c.r("ok", this.f78061e));
    }
}
