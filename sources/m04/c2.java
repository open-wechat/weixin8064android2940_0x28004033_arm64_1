package m04;

import com.tencent.mm.plugin.sns.ui.SnsGalleryUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashSet;
import java.util.WeakHashMap;

/* loaded from: classes4.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ SnsGalleryUI f301697d;

    /* renamed from: e */
    public final /* synthetic */ int f301698e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(SnsGalleryUI snsGalleryUI, int i16) {
        super(1);
        this.f301697d = snsGalleryUI;
        this.f301698e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2");
        SnsMethodCalculate.markStartTimeMs("access$markTokenDone", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials");
        SnsMethodCalculate.markStartTimeMs("markTokenDone", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials");
        StringBuilder sb6 = new StringBuilder("markTokenDone, token: ");
        int i16 = this.f301698e;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials_SnsGalleryUI", sb6.toString(), null);
        WeakHashMap weakHashMap = d2.f301704a;
        if (weakHashMap == null) {
            SnsMethodCalculate.markEndTimeMs("markTokenDone", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials");
        } else {
            SnsGalleryUI snsGalleryUI = this.f301697d;
            HashSet hashSet = (HashSet) weakHashMap.get(snsGalleryUI);
            if (hashSet != null && hashSet.remove(Integer.valueOf(i16)) && hashSet.isEmpty() && weakHashMap.remove(snsGalleryUI) != null && weakHashMap.isEmpty()) {
                d2.f301704a = null;
            }
            SnsMethodCalculate.markEndTimeMs("markTokenDone", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials");
        }
        SnsMethodCalculate.markEndTimeMs("access$markTokenDone", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials$tryEnableOpenMaterialsForCurrentMaterial$2");
        return f0Var;
    }
}
