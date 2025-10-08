package m04;

import com.tencent.mm.plugin.sns.ui.SnsGalleryUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.tg;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsGalleryUI f301842d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.ui.c3 f301843e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ tg f301844f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Continuation f301845g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(SnsGalleryUI snsGalleryUI, com.tencent.mm.plugin.sns.ui.c3 c3Var, tg tgVar, Continuation continuation) {
        super(1);
        this.f301842d = snsGalleryUI;
        this.f301843e = c3Var;
        this.f301844f = tgVar;
        this.f301845g = continuation;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3$isGranted$2$1");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3$isGranted$2$1");
        SnsGalleryUI snsGalleryUI = this.f301842d;
        snsGalleryUI.i7(this.f301843e);
        SnsMethodCalculate.markStartTimeMs("removeScanCodeListener", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        List list = snsGalleryUI.W;
        if (list == null) {
            SnsMethodCalculate.markEndTimeMs("removeScanCodeListener", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        } else {
            ((ArrayList) list).remove(this.f301844f);
            if (((ArrayList) snsGalleryUI.W).isEmpty()) {
                snsGalleryUI.W = null;
            }
            SnsMethodCalculate.markEndTimeMs("removeScanCodeListener", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        }
        this.f301845g.resumeWith(Result.m311constructorimpl(Boolean.valueOf(zBooleanValue)));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3$isGranted$2$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$1$controller$3$isGranted$2$1");
        return f0Var;
    }
}
