package o51;

import com.tencent.live2.V2TXLivePremier;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class l1 extends V2TXLivePremier.V2TXLivePremierObserver {
    @Override // com.tencent.live2.V2TXLivePremier.V2TXLivePremierObserver
    public void onLog(int i16, String str) {
        if (i16 == 2) {
            m2.j("MicroMsg.AppBrand.Live", str, null);
            return;
        }
        if (i16 == 3) {
            m2.s("MicroMsg.AppBrand.Live", str, null);
        } else if (i16 == 4) {
            m2.e("MicroMsg.AppBrand.Live", str, null);
        } else {
            if (i16 != 5) {
                return;
            }
            m2.f("MicroMsg.AppBrand.Live", str, null);
        }
    }
}
