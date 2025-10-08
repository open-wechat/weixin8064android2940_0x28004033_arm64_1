package com.tencent.mm.plugin.normsg;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.ipcinvoker.k0;

/* loaded from: classes11.dex */
class o implements k0 {
    private o() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Intent intent = (Intent) obj;
        xc3.r rVar = xc3.r.INSTANCE;
        Bundle bundle = new Bundle();
        try {
            rVar.ff();
            byte[] bArrG = com.tencent.mm.normsg.j.g(intent);
            if (bArrG == null) {
                bArrG = new byte[0];
            }
            bundle.putByteArray("result", bArrG);
        } finally {
            try {
                return bundle;
            } finally {
            }
        }
        return bundle;
    }
}
