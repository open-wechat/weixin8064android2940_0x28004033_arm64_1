package bq4;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.jsapi.finder.q0;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialDetailModel;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialModel;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;
import j11.w0;

/* loaded from: classes6.dex */
public final class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ u f17452d;

    /* renamed from: e */
    public final /* synthetic */ b5 f17453e;

    /* renamed from: f */
    public final /* synthetic */ Context f17454f;

    /* renamed from: g */
    public final /* synthetic */ AppBrandOpenMaterialDetailModel f17455g;

    public t(u uVar, b5 b5Var, Context context, AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel) {
        this.f17452d = uVar;
        this.f17453e = b5Var;
        this.f17454f = context;
        this.f17455g = appBrandOpenMaterialDetailModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = this.f17452d;
        m2.j(uVar.f17456e, "tryLaunchAppBrand, launch appBrand, " + uVar.f17411c + ", " + uVar.f17412d, null);
        w0 w0Var = new w0();
        AppBrandOpenMaterialModel appBrandOpenMaterialModel = this.f17455g.f81213d;
        w0Var.f275952b = appBrandOpenMaterialModel.f81220d;
        w0Var.f275954c = appBrandOpenMaterialModel.f81221e;
        w0Var.f275960f = appBrandOpenMaterialModel.f81222f;
        w0Var.f275967k = q0.CTRL_INDEX;
        String str = uVar.f17411c;
        String str2 = str == null ? "" : str;
        String str3 = uVar.f17412d;
        if (str3 == null) {
            str3 = "";
        }
        w0Var.f275965i = new ta1.e(str2, str3, null, 0, 12, null);
        ((oc) this.f17453e).Ia(this.f17454f, w0Var);
    }
}
