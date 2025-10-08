package pd3;

import com.tencent.mm.network.s;
import nt0.y9;

/* loaded from: classes10.dex */
public class h implements y9 {
    @Override // nt0.y9
    public void a(s sVar) {
        if (sVar == null || sVar.B() == null) {
            return;
        }
        if (l.f326658a != null) {
            sVar.B().Z0("offline_token", l.f326658a.getBytes());
        }
        if (l.f326659b != null) {
            sVar.B().Z0("offline_token_V2", l.f326659b.getBytes());
        }
        if (l.f326661d != null) {
            sVar.B().Z0("offline_key_list", l.f326661d.getBytes());
        }
    }
}
