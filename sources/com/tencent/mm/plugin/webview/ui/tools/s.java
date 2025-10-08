package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class s implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f176680d;

    /* renamed from: e */
    public final /* synthetic */ t f176681e;

    public s(t tVar, String str) {
        this.f176681e = tVar;
        this.f176680d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        t tVar = this.f176681e;
        HashMap map = (HashMap) tVar.f176708c;
        String str = this.f176680d;
        List list = (List) map.get(str);
        if (list == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebView.MMSslErrorHandler", "onReceivedSslError, cancel selected, list should not be null", null);
            return;
        }
        ((HashMap) tVar.f176709d).put(str, Boolean.FALSE);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebView.MMSslErrorHandler", "onReceivedSslError, cancel selected, list size = %d", Integer.valueOf(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((com.tencent.xweb.l0) it.next()).cancel();
        }
        list.clear();
        tVar.f176707b.clearSslPreferences();
    }
}
