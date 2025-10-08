package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.os.Bundle;

/* loaded from: classes10.dex */
class l2 implements com.tencent.mm.ipcinvoker.k0 {
    private l2() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = new Bundle();
        bundle.putString("device_info", rg0.j1.u().j().q0(77825));
        return bundle;
    }
}
