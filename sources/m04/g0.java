package m04;

import com.tencent.mm.plugin.appbrand.service.m4;
import com.tencent.mm.plugin.sns.ui.FlipView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class g0 implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlipView f301717a;

    public g0(FlipView flipView) {
        this.f301717a = flipView;
    }

    @Override // m04.c
    public Object a(m4 m4Var, h hVar, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("isGranted", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$4");
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        String materialPath = hVar.b().a().f81229f;
        kotlin.jvm.internal.o.f(materialPath, "materialPath");
        ta1.g gVarB = hVar.b().b();
        ta1.g gVar = ta1.g.SNS_VIDEO;
        FlipView flipView = this.f301717a;
        if (gVarB == gVar && !flipView.y(materialPath)) {
            Result.Companion companion = Result.INSTANCE;
            nVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        f0 f0Var = new f0(materialPath, h0Var);
        e0 e0Var = new e0(materialPath, h0Var);
        h0Var.f292782d = new d0(flipView, f0Var, e0Var, nVar);
        flipView.e(f0Var);
        SnsMethodCalculate.markStartTimeMs("addDownloadListener", "com.tencent.mm.plugin.sns.ui.FlipView");
        if (flipView.S == null) {
            flipView.S = new ArrayList();
        }
        ((ArrayList) flipView.S).add(e0Var);
        SnsMethodCalculate.markEndTimeMs("addDownloadListener", "com.tencent.mm.plugin.sns.ui.FlipView");
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        SnsMethodCalculate.markEndTimeMs("isGranted", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$4");
        return objA;
    }

    @Override // m04.c
    public Boolean b(m4 openMaterialService, h params) {
        SnsMethodCalculate.markStartTimeMs("isGrantedOrNull", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$4");
        kotlin.jvm.internal.o.g(openMaterialService, "openMaterialService");
        kotlin.jvm.internal.o.g(params, "params");
        Boolean bool = this.f301717a.l(params.b().a().f81229f) ? Boolean.TRUE : null;
        SnsMethodCalculate.markEndTimeMs("isGrantedOrNull", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$4");
        return bool;
    }

    @Override // m04.e
    public String getName() {
        SnsMethodCalculate.markStartTimeMs("getName", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$4");
        SnsMethodCalculate.markEndTimeMs("getName", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$4");
        return "FlipView$Open";
    }
}
