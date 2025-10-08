package m04;

import com.tencent.mm.plugin.sns.ui.SnsGalleryUI;
import com.tencent.mm.plugin.sns.ui.SnsInfoFlip;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ SnsGalleryUI f301868d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.sns.ui.c3 f301869e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.sns.ui.b3 f301870f;

    /* renamed from: g */
    public final /* synthetic */ Continuation f301871g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(SnsGalleryUI snsGalleryUI, com.tencent.mm.plugin.sns.ui.c3 c3Var, com.tencent.mm.plugin.sns.ui.b3 b3Var, Continuation continuation) {
        super(1);
        this.f301868d = snsGalleryUI;
        this.f301869e = c3Var;
        this.f301870f = b3Var;
        this.f301871g = continuation;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$4$isGranted$2$1");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$4$isGranted$2$1");
        SnsGalleryUI snsGalleryUI = this.f301868d;
        snsGalleryUI.i7(this.f301869e);
        SnsMethodCalculate.markStartTimeMs("removeDownloadListener", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        SnsInfoFlip snsInfoFlip = snsGalleryUI.f157061p;
        if (snsInfoFlip == null) {
            SnsMethodCalculate.markEndTimeMs("removeDownloadListener", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        } else {
            snsInfoFlip.u(this.f301870f);
            SnsMethodCalculate.markEndTimeMs("removeDownloadListener", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        }
        this.f301871g.resumeWith(Result.m311constructorimpl(Boolean.valueOf(zBooleanValue)));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$4$isGranted$2$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$4$isGranted$2$1");
        return f0Var;
    }
}
