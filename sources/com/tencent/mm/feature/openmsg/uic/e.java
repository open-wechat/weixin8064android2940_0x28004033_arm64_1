package com.tencent.mm.feature.openmsg.uic;

import android.os.Looper;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialDetailModel;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes6.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f63384d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar) {
        super(1);
        this.f63384d = hVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v60.a state = (v60.a) obj;
        kotlin.jvm.internal.o.g(state, "state");
        h hVar = this.f63384d;
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof s60.a)) {
            s60.a aVar = (s60.a) dVar;
            AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel = aVar.f352124b;
            AppBrandOpenMaterialCollection appBrandOpenMaterialCollection = aVar.f352125c;
            hVar.getClass();
            m2.j("MicroMsg.OpenMsgByAppBrandClickForOpenMaterialUIC", "tryLaunchAppBrand, appId: " + appBrandOpenMaterialDetailModel.f81213d.f81220d + ", versionType: " + appBrandOpenMaterialDetailModel.f81213d.f81221e + ", enterPath: " + appBrandOpenMaterialDetailModel.f81213d.f81222f, null);
            b5 b5Var = (b5) bv4.n0.c(b5.class);
            if (b5Var == null) {
                m2.s("MicroMsg.OpenMsgByAppBrandClickForOpenMaterialUIC", "tryLaunchAppBrand, appBrandLauncher is null", null);
            } else {
                g gVar = new g(b5Var, hVar, appBrandOpenMaterialDetailModel, appBrandOpenMaterialCollection);
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    gVar.run();
                } else {
                    ((t0) t0.f344539d).B(gVar);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
