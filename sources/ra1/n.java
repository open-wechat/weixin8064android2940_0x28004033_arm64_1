package ra1;

import android.content.Context;
import com.tencent.mm.autogen.mmdata.rpt.WeChat_use_weapp_openStruct;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.ui.hybrid.OpenMaterialJsBridge;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes6.dex */
public final class n implements v0 {

    /* renamed from: o, reason: collision with root package name */
    public static final a f343766o = new a(null);

    /* renamed from: p, reason: collision with root package name */
    public static ta1.g f343767p = null;

    /* renamed from: q, reason: collision with root package name */
    public static long f343768q = 2;

    /* renamed from: d, reason: collision with root package name */
    public final Context f343769d;

    /* renamed from: e, reason: collision with root package name */
    public final i1 f343770e;

    /* renamed from: f, reason: collision with root package name */
    public final AppBrandOpenMaterialCollection f343771f;

    /* renamed from: g, reason: collision with root package name */
    public final c1 f343772g;

    /* renamed from: h, reason: collision with root package name */
    public final w0 f343773h;

    /* renamed from: i, reason: collision with root package name */
    public wa1.b f343774i;

    /* renamed from: m, reason: collision with root package name */
    public OpenMaterialJsBridge f343775m;

    /* renamed from: n, reason: collision with root package name */
    public u0 f343776n;

    public n(Context context, i1 i1Var, AppBrandOpenMaterialCollection openMaterialCollection, c1 launchAppBrandExecutor, w0 openMaterialReporter) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(openMaterialCollection, "openMaterialCollection");
        kotlin.jvm.internal.o.g(launchAppBrandExecutor, "launchAppBrandExecutor");
        kotlin.jvm.internal.o.g(openMaterialReporter, "openMaterialReporter");
        this.f343769d = context;
        this.f343770e = i1Var;
        this.f343771f = openMaterialCollection;
        this.f343772g = launchAppBrandExecutor;
        this.f343773h = openMaterialReporter;
        if (context instanceof MMFragmentActivity) {
            ((MMFragmentActivity) context).keep(this);
        } else {
            m2.e("MicroMsg.AppBrand.AppBrandOpenMaterialBottomSheet", "<init>, context is not lifecycle keeper", null);
        }
    }

    @Override // c65.a
    public void dead() {
        wa1.b bVar = this.f343774i;
        if (bVar != null) {
            ((xa1.d) bVar).dead();
        }
    }

    @Override // ra1.v0
    public void h(u0 u0Var) {
        this.f343776n = u0Var;
    }

    @Override // ra1.v0
    public void hide() {
        wa1.b bVar = this.f343774i;
        if (bVar != null) {
            ((xa1.d) bVar).hide();
        }
    }

    @Override // ra1.v0
    public void show() {
        m2.j("MicroMsg.AppBrand.AppBrandOpenMaterialBottomSheet", "show", null);
        ((va1.f) this.f343773h).e();
        t60.k kVar = (t60.k) bv4.n0.c(t60.k.class);
        ((u60.n) kVar).aa(this.f343769d, new l(this));
    }

    @Override // ra1.v0
    public void t() {
        m2.j("MicroMsg.AppBrand.AppBrandOpenMaterialBottomSheet", "showDirectly", null);
        va1.f fVar = (va1.f) this.f343773h;
        m2.j(fVar.f380542m, "onLaunchListPageDirectly", null);
        WeChat_use_weapp_openStruct weChat_use_weapp_openStructC = fVar.c();
        weChat_use_weapp_openStructC.p(fVar.f380541l);
        weChat_use_weapp_openStructC.f59997k = fVar.f380530a;
        weChat_use_weapp_openStructC.f59991e = 4L;
        weChat_use_weapp_openStructC.f59992f = fVar.a();
        weChat_use_weapp_openStructC.f59993g = fVar.b();
        weChat_use_weapp_openStructC.f59994h = 0L;
        weChat_use_weapp_openStructC.k();
        t60.k kVar = (t60.k) bv4.n0.c(t60.k.class);
        ((u60.n) kVar).aa(this.f343769d, new l(this));
    }
}
