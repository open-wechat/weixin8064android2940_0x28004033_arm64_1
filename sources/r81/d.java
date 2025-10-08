package r81;

import com.tencent.mm.plugin.appbrand.jsapi.v;
import com.tencent.mm.sdk.platformtools.m2;
import r51.n1;

/* loaded from: classes11.dex */
public class d implements v {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f343116d;

    public d(g gVar) {
        this.f343116d = gVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.v
    public void c() {
        m2.j("MicroMsg.AppBrand.SameLayer.AppBrandMapPluginHandler", "onBackground", null);
        if (this.f343116d.f343125m != null) {
            ((n1) this.f343116d.f343125m).F();
        }
    }
}
