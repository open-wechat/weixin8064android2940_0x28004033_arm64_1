package com.tencent.mm.feature.openmsg.uic;

import android.app.Activity;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchModeParams;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialDetailModel;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialModel;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MultiSelectMaterialModel;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import j11.w0;
import java.util.ArrayList;
import java.util.List;
import nt0.w1;

/* loaded from: classes6.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b5 f63402d;

    /* renamed from: e */
    public final /* synthetic */ n f63403e;

    /* renamed from: f */
    public final /* synthetic */ AppBrandOpenMaterialDetailModel f63404f;

    /* renamed from: g */
    public final /* synthetic */ AppBrandOpenMaterialCollection f63405g;

    public m(b5 b5Var, n nVar, AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel, AppBrandOpenMaterialCollection appBrandOpenMaterialCollection) {
        this.f63402d = b5Var;
        this.f63403e = nVar;
        this.f63404f = appBrandOpenMaterialDetailModel;
        this.f63405g = appBrandOpenMaterialCollection;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.OpenMsgByAppBrandClickUIC", "tryLaunchAppBrand, launch appBrand", null);
        n nVar = this.f63403e;
        Activity context = nVar.getContext();
        w0 w0Var = new w0();
        AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel = this.f63404f;
        AppBrandOpenMaterialModel appBrandOpenMaterialModel = appBrandOpenMaterialDetailModel.f81213d;
        w0Var.f275952b = appBrandOpenMaterialModel.f81220d;
        w0Var.f275954c = appBrandOpenMaterialModel.f81221e;
        w0Var.f275960f = appBrandOpenMaterialModel.f81222f;
        w0Var.f275953b0 = new AppBrandLaunchModeParams(WxaLiteAppInfo.KEY_PAGE);
        String str = nVar.f63407d;
        w0Var.f275977u = str;
        String strS = w1.s();
        kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
        w0Var.f275951a0 = String.valueOf(new g21.a(str, strS));
        boolean z16 = nVar.f63408e;
        r60.g gVar = r60.g.f342738a;
        AppBrandOpenMaterialCollection appBrandOpenMaterialCollection = this.f63405g;
        if (z16) {
            w0Var.f275967k = 1331;
            MultiSelectMaterialModel multiSelectMaterialModel = appBrandOpenMaterialCollection.f81208e;
            kotlin.jvm.internal.o.f(multiSelectMaterialModel, "multiSelectMaterialModel");
            List list = nVar.f63409f;
            kotlin.jvm.internal.o.d(list);
            String talker = nVar.f63407d;
            kotlin.jvm.internal.o.g(talker, "talker");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = multiSelectMaterialModel.f81230d;
            int size = arrayList2.size();
            int i16 = 0;
            while (i16 < size) {
                Object obj = arrayList2.get(i16);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                MaterialModel materialModel = (MaterialModel) obj;
                i8 i8Var = (i8) list.get(i16);
                AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel2 = appBrandOpenMaterialDetailModel;
                if (appBrandOpenMaterialDetailModel.f81219m.contains(materialModel.f81228e)) {
                    gVar.a(arrayList, materialModel, i8Var, talker);
                } else {
                    arrayList.add(new ta1.h("unsupported", null, null, 0, null, null, 0L, 0L, null, x41.g.CTRL_INDEX, null));
                }
                i16++;
                appBrandOpenMaterialDetailModel = appBrandOpenMaterialDetailModel2;
            }
            w0Var.f275965i = new ta1.f(arrayList, nVar.f63411h);
        } else {
            w0Var.f275967k = com.tencent.mm.plugin.appbrand.jsapi.finder.q0.CTRL_INDEX;
            w0Var.f275968l = "1";
            MaterialModel materialModel2 = appBrandOpenMaterialCollection.f81207d;
            kotlin.jvm.internal.o.f(materialModel2, "materialModel");
            i8 i8Var2 = nVar.f63410g;
            kotlin.jvm.internal.o.d(i8Var2);
            String talker2 = nVar.f63407d;
            kotlin.jvm.internal.o.g(talker2, "talker");
            ArrayList arrayList3 = new ArrayList();
            gVar.a(arrayList3, materialModel2, i8Var2, talker2);
            w0Var.f275965i = new ta1.f(arrayList3, nVar.f63411h);
        }
        w0Var.K = new l(nVar);
        ((oc) this.f63402d).Ia(context, w0Var);
    }
}
