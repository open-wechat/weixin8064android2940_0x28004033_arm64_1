package cm4;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes6.dex */
public class k implements vu2.b {
    public k(m mVar) {
    }

    @Override // vu2.b
    public void a() {
        try {
            Map map = s.f25336a;
            if (!com.tencent.mm.ipcinvoker.d0.g(a3.f181961b)) {
                com.tencent.mm.plugin.wepkg.utils.n.a("", new p());
            }
            b.b();
            String str = h.f25326a;
            m2.j("MicroMsg.GameJsServerCommLibPkg", "load", null);
        } catch (Exception e16) {
            m2.n("MicroMsg.WePkg.PluginWePkg", e16, "", new Object[0]);
            g0.INSTANCE.idkeyStat(859L, 19L, 1L, false);
        }
    }
}
