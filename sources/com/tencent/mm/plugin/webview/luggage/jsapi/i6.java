package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;

/* loaded from: classes12.dex */
public class i6 implements lj4.h {

    /* renamed from: a, reason: collision with root package name */
    public final f6 f172315a = new h6(this);

    /* renamed from: b, reason: collision with root package name */
    public lj4.e f172316b;

    @Override // lj4.h
    public void a(Context context, Bundle bundle, lj4.e eVar) {
        this.f172316b = eVar;
        String string = bundle.getString("local_id");
        String string2 = bundle.getString(ConstantsKinda.INTENT_LITEAPP_APPID);
        boolean z16 = bundle.getBoolean("show_progress_tips");
        WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(string);
        if (webViewJSSDKFileItemB == null) {
            eVar.f(null);
            return;
        }
        int i16 = webViewJSSDKFileItemB.f172710n;
        f6 f6Var = this.f172315a;
        if (i16 == 1) {
            l6.a(context, webViewJSSDKFileItemB, string2, string, 20301, 202, 2, z16, f6Var);
        } else if (i16 != 4) {
            l6.b(context, string2, string, CdnLogic.kMediaTypeAppVideo, 202, 2, z16, f6Var);
        } else {
            l6.b(context, string2, string, CdnLogic.kMediaTypeAppVideo, 202, 2, z16, f6Var);
        }
    }
}
