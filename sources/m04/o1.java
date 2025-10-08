package m04;

import com.tencent.mm.plugin.appbrand.service.m4;
import com.tencent.mm.plugin.sns.model.d7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.w6;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class o1 implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ty3.j0 f301802a;

    public o1(ty3.j0 j0Var) {
        this.f301802a = j0Var;
    }

    @Override // m04.c
    public Object a(m4 m4Var, h hVar, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("isGranted", "com.tencent.mm.plugin.sns.ui.sheet.SnsFlexibleVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2$3");
        String materialPath = hVar.b().a().f81229f;
        kotlin.jvm.internal.o.f(materialPath, "materialPath");
        Object objE3 = this.f301802a.E3(materialPath, continuation);
        SnsMethodCalculate.markEndTimeMs("isGranted", "com.tencent.mm.plugin.sns.ui.sheet.SnsFlexibleVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2$3");
        return objE3;
    }

    @Override // m04.c
    public Boolean b(m4 openMaterialService, h params) {
        boolean zK;
        SnsMethodCalculate.markStartTimeMs("isGrantedOrNull", "com.tencent.mm.plugin.sns.ui.sheet.SnsFlexibleVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2$3");
        kotlin.jvm.internal.o.g(openMaterialService, "openMaterialService");
        kotlin.jvm.internal.o.g(params, "params");
        ty3.j0 j0Var = this.f301802a;
        j0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("hasDownload", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
        nz3.p pVar = j0Var.f368175g;
        if (pVar == null) {
            SnsMethodCalculate.markEndTimeMs("hasDownload", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
            zK = false;
        } else {
            zK = w6.k(d7.o(pVar.c1(), pVar.W0()));
            SnsMethodCalculate.markEndTimeMs("hasDownload", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC");
        }
        Boolean bool = zK ? Boolean.TRUE : null;
        SnsMethodCalculate.markEndTimeMs("isGrantedOrNull", "com.tencent.mm.plugin.sns.ui.sheet.SnsFlexibleVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2$3");
        return bool;
    }

    @Override // m04.e
    public String getName() {
        SnsMethodCalculate.markStartTimeMs("getName", "com.tencent.mm.plugin.sns.ui.sheet.SnsFlexibleVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2$3");
        SnsMethodCalculate.markEndTimeMs("getName", "com.tencent.mm.plugin.sns.ui.sheet.SnsFlexibleVideoActivityOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2$3");
        return "SnsOnlineVideoActivity$Open";
    }
}
