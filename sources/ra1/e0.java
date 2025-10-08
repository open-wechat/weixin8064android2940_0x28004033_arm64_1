package ra1;

import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.wechat_use_weapp_exposeStruct;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialModel;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.List;
import tw4.v4;

/* loaded from: classes6.dex */
public final class e0 implements v4 {

    /* renamed from: a */
    public final /* synthetic */ r0 f343733a;

    /* renamed from: b */
    public final /* synthetic */ AppBrandOpenMaterialModel f343734b;

    public e0(r0 r0Var, AppBrandOpenMaterialModel appBrandOpenMaterialModel) {
        this.f343733a = r0Var;
        this.f343734b = appBrandOpenMaterialModel;
    }

    @Override // tw4.v4
    public final void a(MenuItem menuItem, View view) {
        List list;
        kotlin.jvm.internal.o.d(view);
        r0 r0Var = this.f343733a;
        if (r0.a(r0Var, view)) {
            va1.f fVar = r0Var.f343809m;
            fVar.getClass();
            AppBrandOpenMaterialModel openMaterialModel = this.f343734b;
            kotlin.jvm.internal.o.g(openMaterialModel, "openMaterialModel");
            m2.j(fVar.f380542m, "onBottomSheetAppBrandExposure", null);
            HashSet hashSet = fVar.f380538i;
            if (hashSet.contains(openMaterialModel)) {
                return;
            }
            AppBrandOpenMaterialCollection appBrandOpenMaterialCollection = fVar.f380532c;
            long jIndexOf = ((appBrandOpenMaterialCollection == null || (list = appBrandOpenMaterialCollection.f81209f) == null) ? 0 : list.indexOf(openMaterialModel)) + 1;
            wechat_use_weapp_exposeStruct wechat_use_weapp_exposestruct = (wechat_use_weapp_exposeStruct) fVar.f380535f.getValue();
            wechat_use_weapp_exposestruct.f60301d = wechat_use_weapp_exposestruct.b("session", fVar.f380541l, true);
            wechat_use_weapp_exposestruct.f60306i = fVar.f380530a;
            wechat_use_weapp_exposestruct.f60307j = 2L;
            wechat_use_weapp_exposestruct.f60302e = 1L;
            wechat_use_weapp_exposestruct.f60305h = jIndexOf;
            wechat_use_weapp_exposestruct.f60303f = wechat_use_weapp_exposestruct.b("weapp_id", openMaterialModel.f81220d, true);
            String str = openMaterialModel.f81225i;
            if (str == null) {
                str = "";
            }
            wechat_use_weapp_exposestruct.f60304g = wechat_use_weapp_exposestruct.b("weapp_name", str, true);
            wechat_use_weapp_exposestruct.k();
            hashSet.add(openMaterialModel);
        }
    }
}
