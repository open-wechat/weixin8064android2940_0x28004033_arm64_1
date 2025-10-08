package com.tencent.mm.plugin.normsg;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.plugin.normsg.api.AudioModeStatus;
import com.tencent.mm.plugin.normsg.api.CameraStatus;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes11.dex */
class m implements k0 {
    private m() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = (Bundle) obj;
        xc3.r rVar = xc3.r.INSTANCE;
        Bundle bundle2 = new Bundle();
        try {
            rVar.ff();
            bundle.setClassLoader(a3.f181960a.getClassLoader());
            long j16 = bundle.getLong("a_k_r_t");
            CameraStatus cameraStatus = (CameraStatus) bundle.getParcelable("a_k_c_s");
            AudioModeStatus audioModeStatus = (AudioModeStatus) bundle.getParcelable("a_k_a_m_s");
            byte[] bArrC = com.tencent.mm.normsg.j.c(j16, cameraStatus.c(), audioModeStatus.b(), bundle.getLong("a_k_pr_r_t"), ((CameraStatus) bundle.getParcelable("a_k_pr_c_s")).c(), ((AudioModeStatus) bundle.getParcelable("a_k_pr_a_m_s")).b());
            if (bArrC == null) {
                bArrC = new byte[0];
            }
            bundle2.putByteArray("result", bArrC);
        } finally {
            try {
                return bundle2;
            } finally {
            }
        }
        return bundle2;
    }
}
