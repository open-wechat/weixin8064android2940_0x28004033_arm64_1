package m04;

import com.tencent.mm.plugin.sns.ui.FlipView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashSet;
import java.util.WeakHashMap;

/* loaded from: classes4.dex */
public abstract class j0 {

    /* renamed from: a, reason: collision with root package name */
    public static WeakHashMap f301748a;

    public static final void a(FlipView flipView) {
        HashSet hashSet;
        SnsMethodCalculate.markStartTimeMs("tryEnableOpenMaterialsForCurrentMaterial", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials");
        kotlin.jvm.internal.o.g(flipView, "<this>");
        com.tencent.mm.ui.widget.dialog.i1 bottomSheet = flipView.getBottomSheet();
        if (bottomSheet == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandOpenMaterials_FlipView", "tryEnableOpenMaterialsForCurrentMaterial, bottomSheet is null", null);
            SnsMethodCalculate.markEndTimeMs("tryEnableOpenMaterialsForCurrentMaterial", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials");
            return;
        }
        g currentMaterialInfo = flipView.getCurrentMaterialInfo();
        if (currentMaterialInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandOpenMaterials_FlipView", "tryEnableOpenMaterialsForCurrentMaterial, currentMaterialInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("tryEnableOpenMaterialsForCurrentMaterial", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials");
            return;
        }
        int iHashCode = bottomSheet.hashCode() + currentMaterialInfo.hashCode();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials_FlipView", "tryEnableOpenMaterialsForCurrentMaterial, currentMaterialInfo: " + currentMaterialInfo + ", token: " + iHashCode, null);
        SnsMethodCalculate.markStartTimeMs("isTokenInProgress", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials");
        WeakHashMap weakHashMap = f301748a;
        boolean zContains = (weakHashMap == null || (hashSet = (HashSet) weakHashMap.get(flipView)) == null) ? false : hashSet.contains(Integer.valueOf(iHashCode));
        SnsMethodCalculate.markEndTimeMs("isTokenInProgress", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials");
        if (zContains) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials_FlipView", "tryEnableOpenMaterialsForCurrentMaterial, duplicate", null);
            SnsMethodCalculate.markEndTimeMs("tryEnableOpenMaterialsForCurrentMaterial", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials");
            return;
        }
        SnsMethodCalculate.markStartTimeMs("markTokenInProgress", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials_FlipView", "markTokenInProgress, token: " + iHashCode, null);
        WeakHashMap weakHashMap2 = f301748a;
        if (weakHashMap2 == null) {
            weakHashMap2 = new WeakHashMap();
            f301748a = weakHashMap2;
        }
        Object hashSet2 = weakHashMap2.get(flipView);
        if (hashSet2 == null) {
            hashSet2 = new HashSet();
            weakHashMap2.put(flipView, hashSet2);
        }
        ((HashSet) hashSet2).add(Integer.valueOf(iHashCode));
        SnsMethodCalculate.markEndTimeMs("markTokenInProgress", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials");
        ((kotlinx.coroutines.b3) kotlinx.coroutines.l.d(us4.m.a(flipView), null, null, new h0(flipView, currentMaterialInfo, bottomSheet, null), 3, null)).N(new i0(flipView, iHashCode));
        SnsMethodCalculate.markEndTimeMs("tryEnableOpenMaterialsForCurrentMaterial", "com.tencent.mm.plugin.sns.ui.sheet.FlipViewOpenMaterials");
    }
}
