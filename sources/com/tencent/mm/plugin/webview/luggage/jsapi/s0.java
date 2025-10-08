package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public class s0 extends s5 {
    @Override // zc.c
    public String b() {
        return "editAddress";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        Intent intent = new Intent();
        String strU = ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).u();
        intent.putExtra("req_url", strU);
        String strB = ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).K.b();
        if (x8.K0(strB) && !x8.K0(strU) && Uri.parse(strU).getHost().equals(w9.a(R.string.fxy))) {
            strB = "wx62d9035fd4fd2059";
        }
        intent.putExtra("req_app_id", strB);
        intent.putExtra("launch_from_webview", true);
        ((MMActivity) ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443406d).mmSetOnActivityResultCallback(new r0(this, bVar));
        oq4.l.o(((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443406d, "address", ".ui.WalletSelectAddrUI", intent, 65535 & hashCode(), false);
    }
}
