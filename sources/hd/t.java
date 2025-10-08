package hd;

import com.tencent.mm.plugin.appbrand.utils.b3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class t implements b3 {
    public t(u uVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void b(String str) {
        m2.j("MicroMsg.WAGameJsContextInterfaceLU", "Interface dl: fail", null);
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void onSuccess(String str) {
        m2.j("MicroMsg.WAGameJsContextInterfaceLU", "Interface dl: success", null);
    }
}
