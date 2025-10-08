package m04;

import com.tencent.mm.plugin.appbrand.service.m4;
import com.tencent.mm.plugin.sns.ui.FlipView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class c0 implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlipView f301692a;

    public c0(FlipView flipView) {
        this.f301692a = flipView;
    }

    @Override // m04.c
    public Object a(m4 m4Var, h hVar, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("isGranted", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3");
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        if (hVar.b().b() != ta1.g.SNS_IMAGE) {
            Result.Companion companion = Result.INSTANCE;
            nVar.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        } else {
            String materialPath = hVar.b().a().f81229f;
            kotlin.jvm.internal.o.f(materialPath, "materialPath");
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            a0 a0Var = new a0(materialPath, h0Var);
            b0 b0Var = new b0(materialPath, h0Var, m4Var);
            FlipView flipView = this.f301692a;
            h0Var.f292782d = new z(flipView, a0Var, b0Var, nVar);
            flipView.e(a0Var);
            SnsMethodCalculate.markStartTimeMs("addScanCodeListener", "com.tencent.mm.plugin.sns.ui.FlipView");
            if (flipView.R == null) {
                flipView.R = new ArrayList();
            }
            ((ArrayList) flipView.R).add(b0Var);
            SnsMethodCalculate.markEndTimeMs("addScanCodeListener", "com.tencent.mm.plugin.sns.ui.FlipView");
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        SnsMethodCalculate.markEndTimeMs("isGranted", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3");
        return objA;
    }

    @Override // m04.c
    public Boolean b(m4 openMaterialService, h params) {
        SnsMethodCalculate.markStartTimeMs("isGrantedOrNull", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3");
        kotlin.jvm.internal.o.g(openMaterialService, "openMaterialService");
        kotlin.jvm.internal.o.g(params, "params");
        if (params.b().b() != ta1.g.SNS_IMAGE) {
            Boolean bool = Boolean.TRUE;
            SnsMethodCalculate.markEndTimeMs("isGrantedOrNull", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3");
            return bool;
        }
        List listK = this.f301692a.k(params.b().a().f81229f);
        if (listK == null) {
            SnsMethodCalculate.markEndTimeMs("isGrantedOrNull", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3");
            return null;
        }
        Boolean boolValueOf = Boolean.valueOf(((ra1.p) openMaterialService).aa(listK));
        SnsMethodCalculate.markEndTimeMs("isGrantedOrNull", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3");
        return boolValueOf;
    }

    @Override // m04.e
    public String getName() {
        SnsMethodCalculate.markStartTimeMs("getName", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3");
        SnsMethodCalculate.markEndTimeMs("getName", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3");
        return "FlipView$Fetch";
    }
}
