package com.tencent.mm.plugin.webview.luggage.util;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.k0;
import gl.d4;
import nt0.b2;
import rg0.j1;

/* loaded from: classes.dex */
class d implements k0 {
    private d() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        String string = ((Bundle) obj).getString(d4.COL_USERNAME);
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_biz_contact", j1.a() ? b2.E(string) : false);
        return bundle;
    }
}
