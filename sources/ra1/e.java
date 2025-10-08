package ra1;

import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialDetailModel;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class e extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f343732d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(n nVar) {
        super(3);
        this.f343732d = nVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        Object next;
        String appId = (String) obj;
        ((Number) obj2).intValue();
        String enterPath = (String) obj3;
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(enterPath, "enterPath");
        List appBrandOpenMaterialDetailModels = this.f343732d.f343771f.f81210g;
        kotlin.jvm.internal.o.f(appBrandOpenMaterialDetailModels, "appBrandOpenMaterialDetailModels");
        Iterator it = appBrandOpenMaterialDetailModels.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel = (AppBrandOpenMaterialDetailModel) next;
            if (kotlin.jvm.internal.o.b(appId, appBrandOpenMaterialDetailModel.f81213d.f81220d) && kotlin.jvm.internal.o.b(enterPath, appBrandOpenMaterialDetailModel.f81213d.f81222f)) {
                break;
            }
        }
        return (AppBrandOpenMaterialDetailModel) next;
    }
}
