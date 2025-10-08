package ra1;

import android.view.WindowManager;
import com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid.OpenMaterialJsBridge;
import com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid.OpenMaterialWebView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;

/* loaded from: classes6.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f343735d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(n nVar) {
        super(1);
        this.f343735d = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        OpenMaterialWebView $receiver = (OpenMaterialWebView) obj;
        kotlin.jvm.internal.o.g($receiver, "$this$$receiver");
        $receiver.U0(null, null);
        boolean zC = oj.C();
        m2.j("MicroMsg.AppBrand.AppBrandOpenMaterialBottomSheet", "buildHybridBottomSheet, isDarkMode: " + zC, null);
        $receiver.getSettings().B(zC ? 2 : 0);
        Object systemService = $receiver.getContext().getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        $receiver.setConfigCallback((WindowManager) systemService);
        OpenMaterialJsBridge openMaterialJsBridge = new OpenMaterialJsBridge($receiver);
        n nVar = this.f343735d;
        e eVar = new e(nVar);
        openMaterialJsBridge.setLaunchWeAppDelegate(new c(nVar, eVar));
        openMaterialJsBridge.setWeAppExposureDelegate(new d(eVar, nVar));
        $receiver.addJavascriptInterface(openMaterialJsBridge, "OpenMaterialJsApi");
        n nVar2 = this.f343735d;
        nVar2.getClass();
        ((rd5.t0) rd5.t0.f344539d).g(new j(openMaterialJsBridge, nVar2, $receiver));
        this.f343735d.f343775m = openMaterialJsBridge;
        return oh5.f0.f319900a;
    }
}
