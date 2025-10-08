package m04;

import com.tencent.mm.plugin.appbrand.openmaterial.model.MaterialModel;
import com.tencent.mm.plugin.appbrand.service.m4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import wq4.q84;

/* loaded from: classes4.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public static final r f301827a = new r();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f301828b = oh5.h.a(l.f301758d);

    public static final g a(SnsInfo snsInfo, q84 q84Var) {
        SnsMethodCalculate.markStartTimeMs("buildMaterialInfo", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials");
        if (snsInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials", "buildMaterialInfo, snsInfo is null", null);
            SnsMethodCalculate.markEndTimeMs("buildMaterialInfo", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials");
            return null;
        }
        if (q84Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials", "buildMaterialInfo, mediaObj is null", null);
            SnsMethodCalculate.markEndTimeMs("buildMaterialInfo", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials");
            return null;
        }
        boolean zE = x0.e(snsInfo);
        String strC = x0.c(zE, q84Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials", "buildMaterialInfo, isImage: " + zE + ", mediaPath: " + strC, null);
        g gVar = new g(MaterialModel.b(strC, zE ? "jpg" : "mp4"), zE ? ta1.g.SNS_IMAGE : ta1.g.SNS_VIDEO);
        SnsMethodCalculate.markEndTimeMs("buildMaterialInfo", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials");
        return gVar;
    }

    public static /* synthetic */ Object d(r rVar, h hVar, List list, List list2, List list3, di5.a aVar, Continuation continuation, int i16, Object obj) {
        SnsMethodCalculate.markStartTimeMs("tryEnable$default", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials");
        Object objC = rVar.c(hVar, list, list2, list3, (i16 & 16) != 0 ? null : aVar, continuation);
        SnsMethodCalculate.markEndTimeMs("tryEnable$default", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials");
        return objC;
    }

    public final a b(m4 m4Var, h hVar, List list) {
        boolean zC;
        SnsMethodCalculate.markStartTimeMs("checkConditions", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials");
        ArrayList arrayList = new ArrayList();
        boolean z16 = true;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                e eVar = (e) it.next();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenMaterials", "checkConditions, condition: " + eVar.getName(), null);
                if (eVar instanceof d) {
                    zC = ((q) ((d) eVar)).c(m4Var, hVar);
                } else {
                    if (!(eVar instanceof c)) {
                        oh5.j jVar = new oh5.j();
                        SnsMethodCalculate.markEndTimeMs("checkConditions", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials");
                        throw jVar;
                    }
                    Boolean boolB = ((c) eVar).b(m4Var, hVar);
                    if (kotlin.jvm.internal.o.b(Boolean.FALSE, boolB)) {
                        zC = false;
                    } else {
                        if (boolB == null) {
                            arrayList.add(eVar);
                        }
                        zC = true;
                    }
                }
                if (!zC) {
                    z16 = false;
                    break;
                }
            }
        }
        a aVar = new a(z16, arrayList);
        SnsMethodCalculate.markEndTimeMs("checkConditions", "com.tencent.mm.plugin.sns.ui.sheet.AppBrandOpenMaterials");
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(m04.h r29, java.util.List r30, java.util.List r31, java.util.List r32, di5.a r33, kotlin.coroutines.Continuation r34) {
        /*
            Method dump skipped, instructions count: 756
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m04.r.c(m04.h, java.util.List, java.util.List, java.util.List, di5.a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
