package com.tencent.mm.plugin.webview.model;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* loaded from: classes4.dex */
public class q4 extends mq3.a implements mq3.g {
    @Override // mq3.f
    public void f(Context context, Intent intent) throws UnsupportedEncodingException {
        intent.putExtra("type", 4);
        String strDecode = "";
        intent.putExtra(gl.d4.COL_ID, "");
        try {
            strDecode = URLDecoder.decode(com.tencent.mm.sdk.platformtools.c2.l(intent, "ext_info"), ProtocolPackage.ServerEncoding);
        } catch (UnsupportedEncodingException unused) {
        }
        if (x8.K0(strDecode)) {
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("rawUrl", strDecode);
        intent2.putExtra("from_shortcut", true);
        intent2.addFlags(268435456);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent2, null);
    }
}
