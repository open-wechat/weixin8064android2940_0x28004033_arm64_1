package pd3;

import com.tencent.mm.network.s;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.y9;

/* loaded from: classes10.dex */
public class i implements y9 {
    @Override // nt0.y9
    public void a(s sVar) {
        if (sVar == null || sVar.B() == null) {
            m2.e("MicroMsg.WalletOfflineUtil", "doLocalProxyScene dispatcher == null || dispatcher.getAccInfo() == null", null);
            return;
        }
        byte[] bArrS = sVar.B().s("offline_token");
        if (bArrS != null) {
            l.f326658a = new String(bArrS);
        }
        byte[] bArrS2 = sVar.B().s("offline_token_V2");
        if (bArrS2 != null) {
            l.f326659b = new String(bArrS2);
        }
        byte[] bArrS3 = sVar.B().s("offline_key_list");
        if (bArrS3 != null) {
            l.f326661d = new String(bArrS3);
        }
    }
}
