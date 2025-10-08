package ne;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class z0 implements com.tencent.mm.plugin.appbrand.page.i {
    @Override // com.tencent.mm.plugin.appbrand.page.i
    public void a(String str) {
        m2.e("SkylinePageScriptInjectionMode", "injectModuleSharedPageFrameScript", null);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.i
    public void b(String str) {
        m2.e("SkylinePageScriptInjectionMode", "injectPageScript url:" + str, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.i
    public boolean c(String str) {
        m2.e("SkylinePageScriptInjectionMode", "checkIsAppSharedPageFrameScript", null);
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.i
    public void d() {
        m2.e("SkylinePageScriptInjectionMode", "injectAppSharedPageFrameScript", null);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.i
    public String name() {
        return "SkylinePageScriptInjectionMode";
    }
}
