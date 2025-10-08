package com.tencent.mm.plugin.normsg;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
class l implements k0 {
    private l() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = new Bundle();
        try {
            bundle.putParcelableArrayList("result", dd3.g.INSTANCE.h());
        } catch (Throwable th6) {
            m2.j("MicroMsg.NormsgSourceImpl", "run cssfv error:" + th6, null);
        }
        return bundle;
    }
}
