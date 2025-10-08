package com.tencent.mm.feature.openmsg.uic;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialDetailModel;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialModel;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;
import j11.w0;

/* loaded from: classes6.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b5 f63388d;

    /* renamed from: e */
    public final /* synthetic */ h f63389e;

    /* renamed from: f */
    public final /* synthetic */ AppBrandOpenMaterialDetailModel f63390f;

    /* renamed from: g */
    public final /* synthetic */ AppBrandOpenMaterialCollection f63391g;

    public g(b5 b5Var, h hVar, AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel, AppBrandOpenMaterialCollection appBrandOpenMaterialCollection) {
        this.f63388d = b5Var;
        this.f63389e = hVar;
        this.f63390f = appBrandOpenMaterialDetailModel;
        this.f63391g = appBrandOpenMaterialCollection;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.OpenMsgByAppBrandClickForOpenMaterialUIC", "tryLaunchAppBrand, launch appBrand", null);
        h hVar = this.f63389e;
        Activity context = hVar.getContext();
        w0 w0Var = new w0();
        AppBrandOpenMaterialModel appBrandOpenMaterialModel = this.f63390f.f81213d;
        w0Var.f275952b = appBrandOpenMaterialModel.f81220d;
        w0Var.f275954c = appBrandOpenMaterialModel.f81221e;
        w0Var.f275960f = appBrandOpenMaterialModel.f81222f;
        w0Var.f275967k = com.tencent.mm.plugin.appbrand.jsapi.finder.q0.CTRL_INDEX;
        AppBrandOpenMaterialCollection appBrandOpenMaterialCollection = this.f63391g;
        String mimeType = appBrandOpenMaterialCollection.f81207d.f81227d;
        kotlin.jvm.internal.o.f(mimeType, "mimeType");
        String materialPath = appBrandOpenMaterialCollection.f81207d.f81229f;
        kotlin.jvm.internal.o.f(materialPath, "materialPath");
        w0Var.f275965i = new ta1.e(mimeType, materialPath, null, 0, 12, null);
        w0Var.K = new f(hVar);
        ((oc) this.f63388d).Ia(context, w0Var);
    }
}
