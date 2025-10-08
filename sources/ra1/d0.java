package ra1;

import android.view.MenuItem;
import com.tencent.mm.autogen.mmdata.rpt.WeChat_use_weapp_openStruct;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialModel;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes6.dex */
public final class d0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ r0 f343729d;

    /* renamed from: e */
    public final /* synthetic */ AppBrandOpenMaterialModel f343730e;

    public d0(r0 r0Var, AppBrandOpenMaterialModel appBrandOpenMaterialModel) {
        this.f343729d = r0Var;
        this.f343730e = appBrandOpenMaterialModel;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        List list;
        kotlin.jvm.internal.o.g(it, "it");
        y0 y0Var = y0.ENABLE;
        r0 r0Var = this.f343729d;
        int iIndexOf = 0;
        if (y0Var != r0Var.f343792o.f343720a) {
            return false;
        }
        va1.f fVar = r0Var.f343809m;
        fVar.getClass();
        AppBrandOpenMaterialModel openMaterialModel = this.f343730e;
        kotlin.jvm.internal.o.g(openMaterialModel, "openMaterialModel");
        m2.j(fVar.f380542m, "onBottomSheetAppBrandClick", null);
        AppBrandOpenMaterialCollection appBrandOpenMaterialCollection = fVar.f380532c;
        if (appBrandOpenMaterialCollection != null && (list = appBrandOpenMaterialCollection.f81209f) != null) {
            iIndexOf = list.indexOf(openMaterialModel);
        }
        long j16 = iIndexOf + 1;
        WeChat_use_weapp_openStruct weChat_use_weapp_openStructC = fVar.c();
        weChat_use_weapp_openStructC.p(fVar.f380541l);
        weChat_use_weapp_openStructC.f59997k = fVar.f380530a;
        weChat_use_weapp_openStructC.f59991e = 6L;
        weChat_use_weapp_openStructC.f59992f = fVar.a();
        weChat_use_weapp_openStructC.f59993g = fVar.b();
        weChat_use_weapp_openStructC.f59994h = j16;
        weChat_use_weapp_openStructC.f59995i = weChat_use_weapp_openStructC.b("weapp_id", openMaterialModel.f81220d, true);
        String str = openMaterialModel.f81225i;
        if (str == null) {
            str = "";
        }
        weChat_use_weapp_openStructC.f59996j = weChat_use_weapp_openStructC.b("weapp_name", str, true);
        weChat_use_weapp_openStructC.k();
        ((di5.l) ((oh5.n) r0Var.f343794q).getValue()).invoke(openMaterialModel);
        return true;
    }
}
