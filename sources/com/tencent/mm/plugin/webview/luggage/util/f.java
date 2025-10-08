package com.tencent.mm.plugin.webview.luggage.util;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.k0;
import rg0.j1;

/* loaded from: classes.dex */
class f implements k0 {
    private f() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("has_set_uin", j1.a());
        return bundle;
    }
}
