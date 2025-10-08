package com.tencent.mm.plugin.normsg;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.k0;

/* loaded from: classes11.dex */
class n implements k0 {
    private n() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = (Bundle) obj;
        xc3.r rVar = xc3.r.INSTANCE;
        Bundle bundle2 = new Bundle();
        try {
            rVar.ff();
            byte[] byteArray = bundle.getByteArray("a_k_a_r_i_f_o");
            if (byteArray != null) {
                byte[] bArrH = com.tencent.mm.normsg.j.h(byteArray);
                if (bArrH == null) {
                    bArrH = new byte[0];
                }
                bundle2.putByteArray("result", bArrH);
            }
        } finally {
            try {
                return bundle2;
            } finally {
            }
        }
        return bundle2;
    }
}
