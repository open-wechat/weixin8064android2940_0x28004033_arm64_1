package ra1;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes6.dex */
public abstract class v implements z0 {

    /* renamed from: n */
    public static final u f343802n = new u(null);

    /* renamed from: d */
    public final long f343803d;

    /* renamed from: e */
    public final Context f343804e;

    /* renamed from: f */
    public final i1 f343805f;

    /* renamed from: g */
    public final AppBrandOpenMaterialCollection f343806g;

    /* renamed from: h */
    public v0 f343807h;

    /* renamed from: i */
    public final c1 f343808i;

    /* renamed from: m */
    public final va1.f f343809m;

    public v(long j16, ta1.g openMaterialScene, Context context, i1 bottomSheet, AppBrandOpenMaterialCollection openMaterialCollection, v0 v0Var, c1 launchAppBrandExecutor) {
        kotlin.jvm.internal.o.g(openMaterialScene, "openMaterialScene");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        kotlin.jvm.internal.o.g(openMaterialCollection, "openMaterialCollection");
        kotlin.jvm.internal.o.g(launchAppBrandExecutor, "launchAppBrandExecutor");
        this.f343803d = j16;
        this.f343804e = context;
        this.f343805f = bottomSheet;
        this.f343806g = openMaterialCollection;
        this.f343807h = v0Var;
        this.f343808i = launchAppBrandExecutor;
        this.f343809m = va1.g.a(j16, openMaterialScene, openMaterialCollection);
        if (context instanceof MMFragmentActivity) {
            ((MMFragmentActivity) context).keep(this);
        } else {
            m2.e("MicroMsg.AppBrand.BottomSheetEnhanceLogic", "<init>, context is not lifecycle keeper", null);
        }
    }

    @Override // c65.a
    public void dead() {
        v0 v0Var = this.f343807h;
        if (v0Var != null) {
            v0Var.hide();
        }
        v0 v0Var2 = this.f343807h;
        if (v0Var2 != null) {
            v0Var2.dead();
        }
    }
}
