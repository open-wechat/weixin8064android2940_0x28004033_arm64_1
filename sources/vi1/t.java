package vi1;

import wq4.vx;
import wq4.wx;

/* loaded from: classes4.dex */
public final class t extends com.tencent.mm.modelbase.i {
    public t(String inputUrl) {
        kotlin.jvm.internal.o.g(inputUrl, "inputUrl");
        vx vxVar = new vx();
        vxVar.f412936d = inputUrl;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = vxVar;
        lVar.f66575b = new wx();
        lVar.f66576c = "/cgi-bin/micromsg-bin/checkexternalurl";
        lVar.f66577d = 11358;
        k(lVar.a());
    }
}
