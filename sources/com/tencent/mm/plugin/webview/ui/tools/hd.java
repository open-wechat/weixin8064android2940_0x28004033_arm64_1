package com.tencent.mm.plugin.webview.ui.tools;

import android.provider.Settings;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class hd implements by0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ id f174769a;

    public hd(id idVar) {
        this.f174769a = idVar;
    }

    @Override // by0.b
    public final void a(by0.a aVar, by0.a aVar2) {
        int i16;
        gj4.m mVar;
        int i17 = aVar2 == null ? -1 : gd.f174746a[aVar2.ordinal()];
        if (i17 == 1) {
            i16 = 90;
        } else if (i17 == 2) {
            i16 = -90;
        } else if (i17 == 3) {
            i16 = 0;
        } else if (i17 != 4) {
            return;
        } else {
            i16 = 180;
        }
        id idVar = this.f174769a;
        idVar.f174796b = i16;
        int i18 = idVar.f174796b;
        if (i18 == idVar.f174797c) {
            return;
        }
        idVar.f174797c = i18;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewVideoFullScreenHelper", "onOrientationsChange currentOrientation=" + idVar.f174796b, null);
        try {
            WebViewUI webViewUIC = idVar.c();
            if (webViewUIC == null || (mVar = webViewUIC.f173806x0) == null) {
                return;
            }
            int i19 = idVar.f174796b;
            idVar.getClass();
            int i26 = Settings.System.getInt(com.tencent.mm.sdk.platformtools.a3.f181960a.getContentResolver(), "accelerometer_rotation", 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewVideoFullScreenHelper", "accRotation=" + i26, null);
            mVar.W(i19, i26 == 0 ? 1 : 0);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewVideoFullScreenHelper", "onOrientationsChange fail", e16);
        }
    }
}
