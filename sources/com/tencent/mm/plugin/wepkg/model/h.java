package com.tencent.mm.plugin.wepkg.model;

import android.os.Bundle;

@ve0.a
/* loaded from: classes6.dex */
class h implements com.tencent.mm.ipcinvoker.k0 {
    private h() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = (Bundle) obj;
        if (bundle == null) {
            return null;
        }
        i.f(bundle.getString("ipc_param_pkgid"), bundle.getInt("ipc_param_type", -1), bundle.getInt("ipc_param_reason", 0));
        return null;
    }
}
