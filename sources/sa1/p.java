package sa1;

import bv4.n0;
import com.tencent.mm.ipcinvoker.wx_extension.x;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialDetailModel;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialModel;
import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ph5.d0;
import ph5.p0;
import ra1.a1;
import wq4.c84;
import wq4.c93;
import wq4.d93;
import wq4.e84;
import wq4.f84;
import wq4.qe;

/* loaded from: classes6.dex */
public final class p implements a {

    /* renamed from: b, reason: collision with root package name */
    public static final p f354237b = new p();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f354238c = new HashMap();

    public static final void a(p pVar, String str, boolean z16, qe qeVar) {
        pVar.getClass();
        ArrayList arrayList = new ArrayList();
        HashMap map = f354238c;
        synchronized (map) {
            ArrayList arrayList2 = (ArrayList) map.get(str);
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            f fVar = (f) ((e) it.next());
            a1 a1Var = fVar.f354218a;
            if (z16) {
                if (a1Var != null) {
                    p pVar2 = f354237b;
                    kotlin.jvm.internal.o.d(qeVar);
                    AppBrandOpenMaterialCollection appBrandOpenMaterialCollectionC = pVar2.c(qeVar, System.currentTimeMillis(), fVar.f354219b);
                    appBrandOpenMaterialCollectionC.toString();
                    a1Var.a(true, appBrandOpenMaterialCollectionC);
                }
            } else if (a1Var != null) {
                a1Var.a(false, AppBrandOpenMaterialCollection.a(new MaterialModel("", "", "")));
            }
        }
    }

    public void b(MaterialModel materialModel, a1 a1Var) {
        kotlin.jvm.internal.o.g(materialModel, "materialModel");
        x xVar = (x) n0.c(x.class);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxabusiness/getmaterialrecommwxacard";
        lVar.f66577d = 5049;
        c93 c93Var = new c93();
        c93Var.f396240d = materialModel.f81227d;
        c93Var.f396241e = materialModel.f81228e;
        lVar.f66574a = c93Var;
        lVar.f66575b = new d93();
        ((z30.i) xVar).aa(lVar.a(), new m(materialModel, a1Var));
    }

    public final AppBrandOpenMaterialCollection c(qe qeVar, long j16, List list) {
        LinkedList<f84> recomm_card_list = qeVar.f408217d;
        kotlin.jvm.internal.o.f(recomm_card_list, "recomm_card_list");
        ArrayList arrayList = new ArrayList(d0.q(recomm_card_list, 10));
        for (f84 f84Var : recomm_card_list) {
            p pVar = f354237b;
            kotlin.jvm.internal.o.d(f84Var);
            arrayList.add(pVar.e(f84Var));
        }
        AppBrandOpenMaterialCollection appBrandOpenMaterialCollection = new AppBrandOpenMaterialCollection(new MaterialModel("", "", ""), p0.f327427d, arrayList);
        appBrandOpenMaterialCollection.f81211h = j16;
        appBrandOpenMaterialCollection.f81212i = qeVar.f408219f;
        ArrayList arrayList2 = appBrandOpenMaterialCollection.f81208e.f81230d;
        HashMap map = new HashMap();
        Iterator it = qeVar.f408218e.iterator();
        while (it.hasNext()) {
            c84 c84Var = (c84) it.next();
            String type = c84Var.f396223d;
            kotlin.jvm.internal.o.f(type, "type");
            map.put(type, c84Var);
        }
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            MaterialModel materialModel = (MaterialModel) it5.next();
            if (map.containsKey(materialModel.f81227d)) {
                Object obj = map.get(materialModel.f81227d);
                kotlin.jvm.internal.o.d(obj);
                Object obj2 = map.get(materialModel.f81227d);
                kotlin.jvm.internal.o.d(obj2);
                materialModel.f81227d = ((c84) obj2).f396225f;
            }
            arrayList2.add(materialModel);
        }
        return appBrandOpenMaterialCollection;
    }

    public final AppBrandOpenMaterialCollection d(d93 d93Var, long j16, MaterialModel materialModel) {
        LinkedList<e84> recently_used_card_list = d93Var.f397235d;
        kotlin.jvm.internal.o.f(recently_used_card_list, "recently_used_card_list");
        ArrayList arrayList = new ArrayList(d0.q(recently_used_card_list, 10));
        for (e84 e84Var : recently_used_card_list) {
            kotlin.jvm.internal.o.d(e84Var);
            AppBrandOpenMaterialModel appBrandOpenMaterialModel = new AppBrandOpenMaterialModel(e84Var.f398025d, e84Var.f398029h, e84Var.f398028g, e84Var.f398026e, e84Var.f398027f);
            appBrandOpenMaterialModel.f81225i = e84Var.f398030i;
            arrayList.add(appBrandOpenMaterialModel);
        }
        LinkedList<f84> recomm_card_list = d93Var.f397236e;
        kotlin.jvm.internal.o.f(recomm_card_list, "recomm_card_list");
        ArrayList arrayList2 = new ArrayList(d0.q(recomm_card_list, 10));
        for (f84 f84Var : recomm_card_list) {
            p pVar = f354237b;
            kotlin.jvm.internal.o.d(f84Var);
            arrayList2.add(pVar.e(f84Var));
        }
        AppBrandOpenMaterialCollection appBrandOpenMaterialCollection = new AppBrandOpenMaterialCollection(materialModel, arrayList, arrayList2);
        appBrandOpenMaterialCollection.f81211h = j16;
        return appBrandOpenMaterialCollection;
    }

    public final AppBrandOpenMaterialDetailModel e(f84 f84Var) {
        AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel = new AppBrandOpenMaterialDetailModel(f84Var.f398865d, f84Var.f398872n, f84Var.f398871m, f84Var.f398866e, f84Var.f398867f, f84Var.f398869h, f84Var.f398870i, f84Var.f398868g, f84Var.f398874p, f84Var.f398875q, f84Var.f398876r);
        appBrandOpenMaterialDetailModel.f81213d.f81225i = f84Var.f398873o;
        return appBrandOpenMaterialDetailModel;
    }
}
