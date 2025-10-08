package i81;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.s;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class f implements ze.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f268267a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f268268b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ze.f f268269c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f268270d;

    public f(a aVar, t tVar, l lVar, ze.f fVar) {
        this.f268270d = aVar;
        this.f268267a = tVar;
        this.f268268b = lVar;
        this.f268269c = fVar;
    }

    @Override // ze.e
    public void a(int i16) {
        t tVar = (t) this.f268268b;
        View view = this.f268270d.f268248h.getView();
        s customViewContainer = tVar.getCustomViewContainer();
        ViewGroup viewGroupN = customViewContainer != null ? ((ba) customViewContainer).n(0, false, false) : null;
        if (viewGroupN == null) {
            m2.e("MicroMsg.AppBrand.SameLayer.AppBrandCameraPluginHandler", "onBackground(%d), removeCameraNativeView failed null topLevelContainer, appId:%s", tVar.getAppId());
        } else {
            viewGroupN.removeView(view);
        }
    }

    @Override // ze.e
    public void b() {
        a.r(this.f268270d, this.f268267a);
    }

    @Override // ze.e
    public void onDestroy() {
        this.f268269c.d();
        this.f268270d.f268248h = null;
    }
}
