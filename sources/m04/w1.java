package m04;

import com.tencent.mm.plugin.appbrand.service.m4;
import com.tencent.mm.plugin.sns.ui.SnsGalleryUI;
import com.tencent.mm.plugin.sns.ui.c4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class w1 implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsGalleryUI f301865a;

    public w1(SnsGalleryUI snsGalleryUI) {
        this.f301865a = snsGalleryUI;
    }

    @Override // m04.c
    public Object a(m4 m4Var, h hVar, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("isGranted", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3");
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        if (hVar.b().b() != ta1.g.SNS_IMAGE) {
            Result.Companion companion = Result.INSTANCE;
            nVar.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        } else {
            String materialPath = hVar.b().a().f81229f;
            kotlin.jvm.internal.o.f(materialPath, "materialPath");
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            u1 u1Var = new u1(materialPath, h0Var);
            v1 v1Var = new v1(materialPath, h0Var, m4Var);
            SnsGalleryUI snsGalleryUI = this.f301865a;
            h0Var.f292782d = new t1(snsGalleryUI, u1Var, v1Var, nVar);
            snsGalleryUI.g7(u1Var);
            SnsMethodCalculate.markStartTimeMs("addScanCodeListener", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
            if (snsGalleryUI.W == null) {
                snsGalleryUI.W = new ArrayList();
            }
            ((ArrayList) snsGalleryUI.W).add(v1Var);
            SnsMethodCalculate.markEndTimeMs("addScanCodeListener", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        SnsMethodCalculate.markEndTimeMs("isGranted", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3");
        return objA;
    }

    @Override // m04.c
    public Boolean b(m4 openMaterialService, h params) {
        ArrayList arrayList;
        SnsMethodCalculate.markStartTimeMs("isGrantedOrNull", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3");
        kotlin.jvm.internal.o.g(openMaterialService, "openMaterialService");
        kotlin.jvm.internal.o.g(params, "params");
        if (params.b().b() != ta1.g.SNS_IMAGE) {
            Boolean bool = Boolean.TRUE;
            SnsMethodCalculate.markEndTimeMs("isGrantedOrNull", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3");
            return bool;
        }
        String str = params.b().a().f81229f;
        SnsGalleryUI snsGalleryUI = this.f301865a;
        snsGalleryUI.getClass();
        SnsMethodCalculate.markStartTimeMs("getCodeScanResult", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        c4 c4VarX6 = snsGalleryUI.X6();
        if (c4VarX6 == null) {
            SnsMethodCalculate.markEndTimeMs("getCodeScanResult", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
            arrayList = null;
        } else {
            SnsMethodCalculate.markStartTimeMs("getCodeScanResult", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            String strI = c4VarX6.i();
            if (!str.equals(strI)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryTitleManager", "getCodeScanResult, mediaPath: %s, curMediaPath: %s", str, strI);
                SnsMethodCalculate.markEndTimeMs("getCodeScanResult", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            } else if (c4VarX6.f158277i != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryTitleManager", "getCodeScanResult, recognizingFilePath not null", null);
                SnsMethodCalculate.markEndTimeMs("getCodeScanResult", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            } else {
                arrayList = c4VarX6.f158287v;
                SnsMethodCalculate.markEndTimeMs("getCodeScanResult", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                SnsMethodCalculate.markEndTimeMs("getCodeScanResult", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
            }
            arrayList = null;
            SnsMethodCalculate.markEndTimeMs("getCodeScanResult", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        }
        if (arrayList == null) {
            SnsMethodCalculate.markEndTimeMs("isGrantedOrNull", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3");
            return null;
        }
        Boolean boolValueOf = Boolean.valueOf(((ra1.p) openMaterialService).aa(arrayList));
        SnsMethodCalculate.markEndTimeMs("isGrantedOrNull", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3");
        return boolValueOf;
    }

    @Override // m04.e
    public String getName() {
        SnsMethodCalculate.markStartTimeMs("getName", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3");
        SnsMethodCalculate.markEndTimeMs("getName", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3");
        return "SnsGalleryUI$Fetch";
    }
}
