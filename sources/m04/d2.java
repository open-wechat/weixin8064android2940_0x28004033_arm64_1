package m04;

import com.tencent.mm.plugin.sns.ui.SnsGalleryUI;
import com.tencent.mm.plugin.sns.ui.c4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashSet;
import java.util.WeakHashMap;

/* loaded from: classes4.dex */
public abstract class d2 {

    /* renamed from: a, reason: collision with root package name */
    public static WeakHashMap f301704a;

    public static final void a(SnsGalleryUI snsGalleryUI) {
        com.tencent.mm.ui.widget.dialog.i1 i1VarD;
        g gVarA;
        HashSet hashSet;
        SnsMethodCalculate.markStartTimeMs("tryEnableOpenMaterialsForCurrentMaterial", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials");
        kotlin.jvm.internal.o.g(snsGalleryUI, "<this>");
        SnsMethodCalculate.markStartTimeMs("getBottomSheet", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        c4 c4VarX6 = snsGalleryUI.X6();
        if (c4VarX6 == null) {
            SnsMethodCalculate.markEndTimeMs("getBottomSheet", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
            i1VarD = null;
        } else {
            SnsMethodCalculate.markStartTimeMs("getBottomSheet", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            l1 l1Var = c4VarX6.f158276h;
            if (l1Var == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryTitleManager", "getBottomSheet, mShareSheet is null", null);
                SnsMethodCalculate.markEndTimeMs("getBottomSheet", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
                i1VarD = null;
            } else {
                i1VarD = l1Var.d();
                SnsMethodCalculate.markEndTimeMs("getBottomSheet", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            }
            SnsMethodCalculate.markEndTimeMs("getBottomSheet", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        }
        if (i1VarD == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandOpenMaterials_SnsGalleryUI", "tryEnableOpenMaterialsForCurrentMaterial, bottomSheet is null", null);
            SnsMethodCalculate.markEndTimeMs("tryEnableOpenMaterialsForCurrentMaterial", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("getCurrentMaterialInfo", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        c4 c4VarX62 = snsGalleryUI.X6();
        if (c4VarX62 == null) {
            SnsMethodCalculate.markEndTimeMs("getCurrentMaterialInfo", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
            gVarA = null;
        } else {
            SnsMethodCalculate.markStartTimeMs("getCurrentMaterialInfo", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            gVarA = r.a(c4VarX62.f158279n, c4VarX62.f158281p);
            SnsMethodCalculate.markEndTimeMs("getCurrentMaterialInfo", "com.tencent.mm.plugin.sns.ui.GalleryTitleManager");
            SnsMethodCalculate.markEndTimeMs("getCurrentMaterialInfo", "com.tencent.mm.plugin.sns.ui.SnsGalleryUI");
        }
        if (gVarA == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandOpenMaterials_SnsGalleryUI", "tryEnableOpenMaterialsForCurrentMaterial, currentMaterialInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("tryEnableOpenMaterialsForCurrentMaterial", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials");
            return;
        }
        int iHashCode = i1VarD.hashCode() + gVarA.hashCode();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials_SnsGalleryUI", "tryEnableOpenMaterialsForCurrentMaterial, currentMaterialInfo: " + gVarA + ", token: " + iHashCode, null);
        SnsMethodCalculate.markStartTimeMs("isTokenInProgress", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials");
        WeakHashMap weakHashMap = f301704a;
        boolean zContains = (weakHashMap == null || (hashSet = (HashSet) weakHashMap.get(snsGalleryUI)) == null) ? false : hashSet.contains(Integer.valueOf(iHashCode));
        SnsMethodCalculate.markEndTimeMs("isTokenInProgress", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials");
        if (zContains) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials_SnsGalleryUI", "tryEnableOpenMaterialsForCurrentMaterial, duplicate", null);
            SnsMethodCalculate.markEndTimeMs("tryEnableOpenMaterialsForCurrentMaterial", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("markTokenInProgress", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials_SnsGalleryUI", "markTokenInProgress, token: " + iHashCode, null);
        WeakHashMap weakHashMap2 = f301704a;
        if (weakHashMap2 == null) {
            weakHashMap2 = new WeakHashMap();
            f301704a = weakHashMap2;
        }
        Object hashSet2 = weakHashMap2.get(snsGalleryUI);
        if (hashSet2 == null) {
            hashSet2 = new HashSet();
            weakHashMap2.put(snsGalleryUI, hashSet2);
        }
        ((HashSet) hashSet2).add(Integer.valueOf(iHashCode));
        SnsMethodCalculate.markEndTimeMs("markTokenInProgress", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials");
        ((kotlinx.coroutines.b3) kotlinx.coroutines.l.d(us4.m.b(snsGalleryUI), null, null, new b2(snsGalleryUI, gVarA, i1VarD, null), 3, null)).N(new c2(snsGalleryUI, iHashCode));
        SnsMethodCalculate.markEndTimeMs("tryEnableOpenMaterialsForCurrentMaterial", "com.tencent.mm.plugin.sns.ui.sheet.SnsGalleryUIOpenMaterials");
    }
}
