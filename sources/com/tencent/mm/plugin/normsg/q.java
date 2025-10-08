package com.tencent.mm.plugin.normsg;

import android.os.Bundle;
import com.iqoo.secure.antifraud.thirdpart.CheckRiskResult;
import com.tencent.mm.ipcinvoker.k0;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
class q implements k0 {
    private q() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = (Bundle) obj;
        xc3.r rVar = xc3.r.INSTANCE;
        Bundle bundle2 = new Bundle();
        try {
            rVar.ff();
            bundle.setClassLoader(CheckRiskResult.class.getClassLoader());
            int i16 = bundle.getInt("a_k_r_c");
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("a_k_c_r_r");
            int i17 = bundle.getInt("a_k_v_a_f_c");
            ArrayList arrayList = new ArrayList();
            if (parcelableArrayList != null) {
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    CheckRiskResult checkRiskResult = (CheckRiskResult) it.next();
                    arrayList.add(new com.tencent.mm.normsg.i(checkRiskResult.f27429d, checkRiskResult.f27430e, checkRiskResult.f27431f));
                }
            }
            byte[] bArrK = com.tencent.mm.normsg.j.k(i16, arrayList, i17);
            if (bArrK == null) {
                bArrK = new byte[0];
            }
            bundle2.putByteArray("result", bArrK);
        } finally {
            try {
                return bundle2;
            } finally {
            }
        }
        return bundle2;
    }
}
