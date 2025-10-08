package f31;

import android.content.res.Resources;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import eo.d0;

/* loaded from: classes8.dex */
public class b implements com.tencent.mm.udp.libmmudp.b {
    @Override // com.tencent.mm.udp.libmmudp.b
    public void loadLibrary(String str) throws Resources.NotFoundException {
        try {
            m2.j("MicroMsg.WAGame.MBLoadDelegateRegistryWC", "loadLibrary libName:%s", str);
            boolean z16 = e.f225759a;
            d0.n(str);
        } catch (UnsatisfiedLinkError e16) {
            m2.n("MicroMsg.WAGame.MBLoadDelegateRegistryWC", e16, "hy: link %s error!!", str);
            r31.f.a(a3.f181960a);
        }
    }
}
