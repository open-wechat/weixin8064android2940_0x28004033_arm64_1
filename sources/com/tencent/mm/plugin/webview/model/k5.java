package com.tencent.mm.plugin.webview.model;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class k5 {

    /* renamed from: a */
    public Bundle f172934a;

    public k5(w5 w5Var, Bundle bundle) {
        this.f172934a = bundle;
    }

    public void a(String str, Object obj) {
        Bundle bundle = this.f172934a;
        if (bundle != null) {
            if (obj instanceof String) {
                bundle.putString(str, (String) obj);
                return;
            }
            if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Integer) obj).intValue());
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebviewReporter", "put unknow type value.", null);
            }
        }
    }
}
