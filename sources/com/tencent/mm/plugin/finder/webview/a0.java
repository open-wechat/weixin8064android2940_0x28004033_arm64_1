package com.tencent.mm.plugin.finder.webview;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import com.tencent.xweb.internal.ProxyWebViewClientExtension;

/* loaded from: classes6.dex */
public final class a0 extends ProxyWebViewClientExtension {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderWebViewHelper f128625a;

    public a0(FinderWebViewHelper finderWebViewHelper) {
        this.f128625a = finderWebViewHelper;
    }

    @Override // com.tencent.xweb.internal.ProxyWebViewClientExtension
    public Object onMiscCallBack(String str, Bundle bundle) {
        String string;
        String string2;
        m2.j("Finder.AdWebViewImpl", "method bundle :" + str + "  bundle:" + bundle, null);
        if (kotlin.jvm.internal.o.b(str, "shouldInterceptLoadError")) {
            int i16 = bundle != null ? bundle.getInt(OpenSDKTool4Assistant.EXTRA_ERROR_CODE) : 0;
            String str2 = "";
            if (bundle == null || (string = bundle.getString("description")) == null) {
                string = "";
            }
            if (bundle != null && (string2 = bundle.getString("failingUrl")) != null) {
                str2 = string2;
            }
            m2.j("Finder.AdWebViewImpl", "errCode :" + i16 + " description:" + string + " failingUrl:" + str2, null);
            this.f128625a.onError();
        }
        return null;
    }
}
