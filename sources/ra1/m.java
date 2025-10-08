package ra1;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b5 f343757d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f343758e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f343759f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f343760g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f343761h;

    public m(b5 b5Var, n nVar, String str, int i16, String str2) {
        this.f343757d = b5Var;
        this.f343758e = nVar;
        this.f343759f = str;
        this.f343760g = i16;
        this.f343761h = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.AppBrand.AppBrandOpenMaterialBottomSheet", "tryLaunchAppBrand, launch appBrand", null);
        n nVar = this.f343758e;
        Context context = nVar.f343769d;
        j11.w0 w0Var = new j11.w0();
        w0Var.f275952b = this.f343759f;
        w0Var.f275954c = this.f343760g;
        w0Var.f275960f = this.f343761h;
        w0Var.f275967k = com.tencent.mm.plugin.appbrand.jsapi.finder.q0.CTRL_INDEX;
        String mimeType = nVar.f343771f.f81207d.f81227d;
        kotlin.jvm.internal.o.f(mimeType, "mimeType");
        String materialPath = nVar.f343771f.f81207d.f81229f;
        kotlin.jvm.internal.o.f(materialPath, "materialPath");
        w0Var.f275965i = new ta1.e(mimeType, materialPath, null, 0, 12, null);
        ((oc) this.f343757d).Ia(context, w0Var);
        sa1.p pVar = sa1.p.f354237b;
        MaterialModel materialModel = nVar.f343771f.f81207d;
        kotlin.jvm.internal.o.f(materialModel, "materialModel");
        ((rd5.t0) rd5.t0.f344539d).j(new sa1.o(materialModel), 5000L);
    }
}
