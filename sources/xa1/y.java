package xa1;

import com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid.OpenMaterialJsBridge;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f421834d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OpenMaterialJsBridge f421835e;

    public y(String str, OpenMaterialJsBridge openMaterialJsBridge) {
        this.f421834d = str;
        this.f421835e = openMaterialJsBridge;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = String.format("javascript:OpenMaterialJsApi['%s'] && OpenMaterialJsApi.%s(%s)", Arrays.copyOf(new Object[]{"onWindowHeightChange", "onWindowHeightChange", this.f421834d}, 3));
        kotlin.jvm.internal.o.f(str, "format(...)");
        this.f421835e.webView.evaluateJavascript(str, x.f421833a);
    }
}
