package com.tencent.mm.plugin.webview.luggage.menu;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.model.t4;
import com.tencent.mm.plugin.webview.model.v4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
class g implements com.tencent.mm.ipcinvoker.j {
    private g() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString("icon_url");
        String string2 = bundle.getString("page_url");
        String string3 = bundle.getString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        f fVar = new f(this, rVar);
        if (x8.K0(string2) || x8.K0(string3) || x8.K0(string)) {
            m2.e("MicroMsg.WebViewShortcutManager", "url is null", null);
            v4.b(fVar, false);
            return;
        }
        Intent intentA = v4.a(null, string2, string3, false);
        m90.h hVar = (m90.h) n0.c(m90.h.class);
        Context context = a3.f181960a;
        ((l90.e) hVar).getClass();
        qi1.c.i(context, intentA);
        vu0.a.b().m(string, null, new t4(string2, string3, fVar));
    }
}
