package cm4;

import com.tencent.mm.plugin.wepkg.model.BaseWepkgProcessTask;
import com.tencent.mm.plugin.wepkg.model.WepkgCrossProcessTask;
import com.tencent.mm.plugin.wepkg.model.WepkgVersion;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.Map;

/* loaded from: classes6.dex */
public class a extends com.tencent.mm.plugin.wepkg.model.a {
    @Override // com.tencent.mm.plugin.wepkg.model.a
    public void a(BaseWepkgProcessTask baseWepkgProcessTask) throws Throwable {
        WepkgVersion wepkgVersion = ((WepkgCrossProcessTask) baseWepkgProcessTask).f178128i;
        if (wepkgVersion == null) {
            m2.e("MicroMsg.CommJsLoader", "wepkgVersion is null", null);
            b.f25310a = null;
            return;
        }
        String str = wepkgVersion.f178160f;
        if (str == null) {
            m2.e("MicroMsg.CommJsLoader", "version is null", null);
            b.f25310a = null;
            return;
        }
        com.tencent.mm.plugin.wepkg.model.s sVar = b.f25310a;
        if (sVar == null || !str.equals(sVar.f178246d.f178160f)) {
            if (!wepkgVersion.f178174w) {
                m2.e("MicroMsg.CommJsLoader", "bigPackage is not ready", null);
                b.f25310a = null;
                return;
            }
            com.tencent.mm.plugin.wepkg.model.o oVarC = com.tencent.mm.plugin.wepkg.model.z.c(b.c(), wepkgVersion.f178160f, wepkgVersion.f178161g, wepkgVersion.f178167p, wepkgVersion.f178169r);
            if (oVarC != null && !x8.K0(wepkgVersion.f178161g) && w6.k(wepkgVersion.f178161g)) {
                b.f25310a = new com.tencent.mm.plugin.wepkg.model.s(wepkgVersion, oVarC, (Map) null);
            } else {
                m2.e("MicroMsg.CommJsLoader", "path not exist", null);
                b.f25310a = null;
            }
        }
    }
}
