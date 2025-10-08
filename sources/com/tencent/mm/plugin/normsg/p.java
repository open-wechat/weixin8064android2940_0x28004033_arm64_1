package com.tencent.mm.plugin.normsg;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.k0;

/* loaded from: classes11.dex */
class p implements k0 {
    private p() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = (Bundle) obj;
        xc3.r rVar = xc3.r.INSTANCE;
        Bundle bundle2 = new Bundle();
        try {
            rVar.ff();
            byte[] bArrJ = com.tencent.mm.normsg.j.j(bundle.getInt("a_k_d_i"), bundle.getString("a_k_d_n"), bundle.getLong("a_k_t"), bundle.getInt("a_k_d_e_t"), bundle.getString("a_k_d_o_p"));
            if (bArrJ == null) {
                bArrJ = new byte[0];
            }
            bundle2.putByteArray("result", bArrJ);
        } finally {
            try {
                return bundle2;
            } finally {
            }
        }
        return bundle2;
    }
}
