package com.tencent.mm.plugin.game.luggage.jsapi;

import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;

/* loaded from: classes6.dex */
class g4 implements com.tencent.mm.ipcinvoker.j {
    private g4() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString("url");
        String string2 = bundle.getString(gl.d4.COL_LOCALID);
        x3.f131354e = x3.g("bundle", null);
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean(oa.b.SUCCESS, true);
        if (!x8.K0(string)) {
            aw2.y.a().e(null, string, null, new e4(this, bundle2, rVar));
            return;
        }
        ((xb0.h4) ((yb0.m3) bv4.n0.c(yb0.m3.class))).getClass();
        String strD = com.tencent.mm.plugin.webview.model.j5.d(string2);
        if (!TextUtils.isEmpty(strD)) {
            x3.i(strD, string2, null, com.tencent.mm.sdk.platformtools.a3.f181960a, new f4(this, bundle2, rVar));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiSaveImageToPhotosAlbum", "saveToPhotosAlbum fail, filePath is null", null);
        bundle2.putBoolean(oa.b.SUCCESS, false);
        bundle2.putString(OpenSDKTool4Assistant.EXTRA_ERROR_MSG, "saveToPhotosAlbum fail, filePath is null");
        rVar.a(bundle2);
    }
}
