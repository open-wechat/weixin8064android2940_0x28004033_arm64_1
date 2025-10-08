package com.tencent.mm.plugin.websearch;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;

@cv4.b
/* loaded from: classes.dex */
public class r1 extends bv4.w implements mh4.b1 {

    /* renamed from: d */
    public static String f171604d = "websearch_";

    /* renamed from: e */
    public static String f171605e;

    public void aa() {
        if (f171605e == null) {
            da();
        }
    }

    public void da() {
        m2.j("WebSearchPrivacyMgr", "reInit", null);
        f171604d = "websearch_" + rg0.j1.b().j();
        Object objL = rg0.j1.u().d().l(274436, "");
        String string = objL != null ? objL.toString() : "en";
        f171605e = String.format("https://" + w9.a(R.string.fyt) + "/cgi-bin/newreadtemplate?t=gdpr/confirm&business=search&lang=%s&cc=%s&autoCloseWindow=1", k2.d(), string);
        String.format("https://" + w9.a(R.string.fyt) + "/cgi-bin/newreadtemplate?t=gdpr/close&business=search&lang=%s&cc=%s&autoCloseWindow=1", k2.d(), string);
    }

    public void fa(Context context, Runnable runnable) {
        aa();
        runnable.run();
    }
}
