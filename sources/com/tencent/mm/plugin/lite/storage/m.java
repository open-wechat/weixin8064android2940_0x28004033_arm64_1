package com.tencent.mm.plugin.lite.storage;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.k0;

/* loaded from: classes6.dex */
class m implements k0 {
    private m() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = (Bundle) obj;
        return n.a(bundle.getString(oa.b.METHOD), bundle.getString("arg"), bundle.getBundle("extras"));
    }
}
