package com.tencent.mm.plugin.webview.core;

import android.content.Intent;
import android.net.Uri;

/* loaded from: classes6.dex */
public final class c {
    public c(kotlin.jvm.internal.i iVar) {
    }

    public final String a(Intent intent) throws Exception {
        String stringExtra;
        String string;
        kotlin.jvm.internal.o.g(intent, "intent");
        try {
            stringExtra = intent.getStringExtra("rawUrl");
            if (stringExtra == null) {
                stringExtra = "";
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewController", "getRawUrl exception:%s", e16.getMessage());
            if (e16 instanceof ClassNotFoundException) {
                throw e16;
            }
            stringExtra = null;
        }
        if (!(stringExtra == null || wk5.n0.K(stringExtra))) {
            return stringExtra;
        }
        Uri data = intent.getData();
        return (data == null || (string = data.toString()) == null) ? "" : string;
    }
}
