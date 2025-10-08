package r81;

import com.tencent.mm.plugin.appbrand.jsapi.x;
import com.tencent.mm.sdk.platformtools.m2;
import r51.n1;

/* loaded from: classes11.dex */
public class e implements x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f343117d;

    public e(g gVar) {
        this.f343117d = gVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.x
    public void b() {
        m2.j("MicroMsg.AppBrand.SameLayer.AppBrandMapPluginHandler", "onForeground", null);
        if (this.f343117d.f343125m != null) {
            ((n1) this.f343117d.f343125m).G();
        }
    }
}
