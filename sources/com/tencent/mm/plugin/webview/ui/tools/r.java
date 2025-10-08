package com.tencent.mm.plugin.webview.ui.tools;

import android.app.Activity;
import android.content.DialogInterface;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class r implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f176638d;

    /* renamed from: e */
    public final /* synthetic */ t f176639e;

    public r(t tVar, String str) {
        this.f176639e = tVar;
        this.f176638d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        t tVar = this.f176639e;
        HashMap map = (HashMap) tVar.f176708c;
        String str = this.f176638d;
        List list = (List) map.get(str);
        if (list == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebView.MMSslErrorHandler", "onReceivedSslError, continue selected, list should not be null", null);
            return;
        }
        ((HashMap) tVar.f176709d).put(str, Boolean.FALSE);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebView.MMSslErrorHandler", "onReceivedSslError, continue selected, list size = %d", Integer.valueOf(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((com.tencent.xweb.l0) it.next()).cancel();
        }
        list.clear();
        tVar.f176707b.clearSslPreferences();
        new com.tencent.mm.plugin.webview.modeltools.h().c((Activity) tVar.f176706a, str);
    }
}
