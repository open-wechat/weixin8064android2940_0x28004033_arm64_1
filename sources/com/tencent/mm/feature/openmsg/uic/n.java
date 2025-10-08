package com.tencent.mm.feature.openmsg.uic;

import android.os.Bundle;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialDetailModel;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.List;
import rd5.t0;

/* loaded from: classes6.dex */
public final class n extends ob3.a {

    /* renamed from: d, reason: collision with root package name */
    public String f63407d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f63408e;

    /* renamed from: f, reason: collision with root package name */
    public List f63409f;

    /* renamed from: g, reason: collision with root package name */
    public i8 f63410g;

    /* renamed from: h, reason: collision with root package name */
    public String f63411h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f63407d = "";
        this.f63411h = "";
    }

    public static final void I3(n nVar, AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel, AppBrandOpenMaterialCollection appBrandOpenMaterialCollection) {
        nVar.getClass();
        m2.j("MicroMsg.OpenMsgByAppBrandClickUIC", "tryLaunchAppBrand, appId: " + appBrandOpenMaterialDetailModel.f81213d.f81220d + ", versionType: " + appBrandOpenMaterialDetailModel.f81213d.f81221e + ", enterPath: " + appBrandOpenMaterialDetailModel.f81213d.f81222f, null);
        b5 b5Var = (b5) bv4.n0.c(b5.class);
        if (b5Var == null) {
            m2.s("MicroMsg.OpenMsgByAppBrandClickUIC", "tryLaunchAppBrand, appBrandLauncher is null", null);
            return;
        }
        m mVar = new m(b5Var, nVar, appBrandOpenMaterialDetailModel, appBrandOpenMaterialCollection);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            mVar.run();
        } else {
            ((t0) t0.f344539d).B(mVar);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new k(this));
        }
    }
}
