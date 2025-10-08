package ra1;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialModel;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes6.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f343777d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f343778e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f343779f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AppBrandOpenMaterialCollection f343780g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(i1 i1Var, c1 c1Var, Context context, AppBrandOpenMaterialCollection appBrandOpenMaterialCollection) {
        super(1);
        this.f343777d = i1Var;
        this.f343778e = c1Var;
        this.f343779f = context;
        this.f343780g = appBrandOpenMaterialCollection;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        AppBrandOpenMaterialModel openMaterialModel = (AppBrandOpenMaterialModel) obj;
        kotlin.jvm.internal.o.g(openMaterialModel, "openMaterialModel");
        this.f343777d.t();
        b5 b5Var = (b5) bv4.n0.c(b5.class);
        if (b5Var == null) {
            m2.s("MicroMsg.AppBrand.GridBottomSheetEnhanceLogic", "itemClickAction, appBrandLauncher is null", null);
        } else {
            this.f343778e.a(new m0(b5Var, this.f343779f, this.f343780g, openMaterialModel));
        }
        return oh5.f0.f319900a;
    }
}
