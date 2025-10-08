package r81;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g f343109d;

    public a(g gVar) {
        this.f343109d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f343109d.f343125m == null) {
            m2.e("MicroMsg.AppBrand.SameLayer.AppBrandMapPluginHandler", "mSameLayerMapView is null, may be not insert", null);
        } else {
            m2.j("MicroMsg.AppBrand.SameLayer.AppBrandMapPluginHandler", "onSurfaceChange", null);
            this.f343109d.f343125m.b(this.f343109d.f343124i);
        }
    }
}
