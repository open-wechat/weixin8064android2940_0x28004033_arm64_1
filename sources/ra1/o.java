package ra1;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class o implements v0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f343781d;

    /* renamed from: e, reason: collision with root package name */
    public final AppBrandOpenMaterialCollection f343782e;

    /* renamed from: f, reason: collision with root package name */
    public final w0 f343783f;

    public o(Context context, AppBrandOpenMaterialCollection openMaterialCollection, w0 openMaterialReporter) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(openMaterialCollection, "openMaterialCollection");
        kotlin.jvm.internal.o.g(openMaterialReporter, "openMaterialReporter");
        this.f343781d = context;
        this.f343782e = openMaterialCollection;
        this.f343783f = openMaterialReporter;
    }

    public final void a() {
        MaterialModel materialModel = this.f343782e.f81207d;
        kotlin.jvm.internal.o.f(materialModel, "materialModel");
        w0 w0Var = this.f343783f;
        ((va1.f) w0Var).e();
        m2.j("MicroMsg.AppBrandOpenMaterialBottomSheetNew", "showInner materialModel:" + materialModel, null);
        t60.k kVar = (t60.k) bv4.n0.c(t60.k.class);
        long j16 = ((va1.f) w0Var).f380530a;
        String str = ((va1.f) w0Var).f380541l;
        long jA = ((va1.f) w0Var).a();
        String mimeType = materialModel.f81227d;
        kotlin.jvm.internal.o.f(mimeType, "mimeType");
        String materialExtension = materialModel.f81228e;
        kotlin.jvm.internal.o.f(materialExtension, "materialExtension");
        String materialPath = materialModel.f81229f;
        kotlin.jvm.internal.o.f(materialPath, "materialPath");
        ((u60.n) kVar).getClass();
        Context context = this.f343781d;
        kotlin.jvm.internal.o.g(context, "context");
        w60.e.f389116a.a(context, new u60.k(context, j16, str, jA, mimeType, materialExtension, materialPath));
    }

    @Override // c65.a
    public void dead() {
        m2.j("MicroMsg.AppBrandOpenMaterialBottomSheetNew", "dead", null);
    }

    @Override // ra1.v0
    public void h(u0 u0Var) {
        m2.j("MicroMsg.AppBrandOpenMaterialBottomSheetNew", "setListener", null);
    }

    @Override // ra1.v0
    public void hide() {
        m2.j("MicroMsg.AppBrandOpenMaterialBottomSheetNew", "hide", null);
    }

    @Override // ra1.v0
    public void show() {
        m2.j("MicroMsg.AppBrandOpenMaterialBottomSheetNew", "show", null);
        a();
    }

    @Override // ra1.v0
    public void t() {
        m2.j("MicroMsg.AppBrandOpenMaterialBottomSheetNew", "showDirectly", null);
        a();
    }
}
