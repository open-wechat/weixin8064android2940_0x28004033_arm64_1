package vi1;

import tq4.bi;
import wq4.vx;
import wq4.wx;

/* loaded from: classes4.dex */
public final class u extends com.tencent.mm.modelbase.i {
    public u(String inputUrl) {
        kotlin.jvm.internal.o.g(inputUrl, "inputUrl");
        vx vxVar = new vx();
        vxVar.f412936d = inputUrl;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = vxVar;
        lVar.f66575b = new wx();
        lVar.f66576c = "/cgi-bin/micromsg-bin/checkexternalurl_nonlogin";
        lVar.f66577d = 9613;
        k(lVar.a());
        com.tencent.mm.modelbase.o oVar = this.f66557f;
        oVar.f66624e = 1;
        oVar.setRsaInfo(bi.a());
    }
}
