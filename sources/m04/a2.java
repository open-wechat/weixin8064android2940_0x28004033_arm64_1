package m04;

import com.tencent.mm.plugin.appbrand.service.m4;
import com.tencent.mm.plugin.sns.ui.SnsGalleryUI;
import com.tencent.mm.plugin.sns.ui.SnsInfoFlip;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a2 implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsGalleryUI f301675a;

    public a2(SnsGalleryUI snsGalleryUI) {
        this.f301675a = snsGalleryUI;
    }

    @Override // m04.c
    public Object a(m4 m4Var, h hVar, Continuation continuation) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("isGranted", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$4");
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        String materialPath = hVar.b().a().f81229f;
        kotlin.jvm.internal.o.f(materialPath, "materialPath");
        ta1.g gVarB = hVar.b().b();
        ta1.g gVar = ta1.g.SNS_VIDEO;
        SnsGalleryUI snsGalleryUI = this.f301675a;
        if (gVarB == gVar) {
            snsGalleryUI.getClass();
            SnsMethodCalculate.markStartTimeMs("startDownloadVideo", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
            SnsInfoFlip snsInfoFlip = snsGalleryUI.f157061p;
            if (snsInfoFlip == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsGalleryUI", "startDownloadVideo, flipView is null", null);
                SnsMethodCalculate.markEndTimeMs("startDownloadVideo", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
                z16 = false;
            } else {
                boolean zY = snsInfoFlip.y(materialPath);
                SnsMethodCalculate.markEndTimeMs("startDownloadVideo", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
                z16 = zY;
            }
            if (!z16) {
                Result.Companion companion = Result.INSTANCE;
                nVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
            }
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        z1 z1Var = new z1(materialPath, h0Var);
        y1 y1Var = new y1(materialPath, h0Var);
        h0Var.f292782d = new x1(snsGalleryUI, z1Var, y1Var, nVar);
        snsGalleryUI.g7(z1Var);
        SnsMethodCalculate.markStartTimeMs("addDownloadListener", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        SnsInfoFlip snsInfoFlip2 = snsGalleryUI.f157061p;
        if (snsInfoFlip2 == null) {
            SnsMethodCalculate.markEndTimeMs("addDownloadListener", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        } else {
            SnsMethodCalculate.markStartTimeMs("addDownloadListener", "com.tencent.mm.plugin.sns.ui.FlipView");
            if (snsInfoFlip2.S == null) {
                snsInfoFlip2.S = new ArrayList();
            }
            ((ArrayList) snsInfoFlip2.S).add(y1Var);
            SnsMethodCalculate.markEndTimeMs("addDownloadListener", "com.tencent.mm.plugin.sns.ui.FlipView");
            SnsMethodCalculate.markEndTimeMs("addDownloadListener", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        SnsMethodCalculate.markEndTimeMs("isGranted", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$4");
        return objA;
    }

    @Override // m04.c
    public Boolean b(m4 openMaterialService, h params) {
        boolean zL;
        SnsMethodCalculate.markStartTimeMs("isGrantedOrNull", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$4");
        kotlin.jvm.internal.o.g(openMaterialService, "openMaterialService");
        kotlin.jvm.internal.o.g(params, "params");
        String str = params.b().a().f81229f;
        SnsGalleryUI snsGalleryUI = this.f301675a;
        snsGalleryUI.getClass();
        SnsMethodCalculate.markStartTimeMs("getDownloadResult", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        SnsInfoFlip snsInfoFlip = snsGalleryUI.f157061p;
        if (snsInfoFlip == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SnsGalleryUI", "getDownloadResult, flipView is null", null);
            SnsMethodCalculate.markEndTimeMs("getDownloadResult", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
            zL = false;
        } else {
            zL = snsInfoFlip.l(str);
            SnsMethodCalculate.markEndTimeMs("getDownloadResult", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        }
        Boolean bool = zL ? Boolean.TRUE : null;
        SnsMethodCalculate.markEndTimeMs("isGrantedOrNull", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$4");
        return bool;
    }

    @Override // m04.e
    public String getName() {
        SnsMethodCalculate.markStartTimeMs("getName", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$4");
        SnsMethodCalculate.markEndTimeMs("getName", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$4");
        return "SnsGalleryUI$Open";
    }
}
