package ne;

import com.tencent.mm.plugin.appbrand.page.hb;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class a1 implements hb {
    @Override // com.tencent.mm.plugin.appbrand.page.hb
    public void a(String moduleName, boolean z16) {
        kotlin.jvm.internal.o.g(moduleName, "moduleName");
        m2.e("SkylinePageSeparatedPluginsInjectHelper", "injectPlugins moduleName:" + moduleName + " useLazyCodeLoading:" + z16, null);
    }
}
