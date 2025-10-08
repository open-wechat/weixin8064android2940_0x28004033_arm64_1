package com.tencent.mm.feature.appbrand.support;

import com.tencent.mm.plugin.magicbrush.p4;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n\u00a2\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/tencent/mm/feature/appbrand/support/AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcessListWrap;", "kotlin.jvm.PlatformType", "it", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
final class g<InputType, ResultType> implements com.tencent.mm.ipcinvoker.k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final g f61969a = new g();

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess appBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess;
        AppBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord appBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord;
        List<yr.b> listO6 = ((yr.e) bv4.n0.c(yr.e.class)).o6();
        kotlin.jvm.internal.o.f(listO6, "getAllProcesses(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(listO6, 10));
        for (yr.b bVar : listO6) {
            kotlin.jvm.internal.o.d(bVar);
            if (bVar instanceof AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess) {
                appBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess = (AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess) bVar;
            } else {
                String f61934d = bVar.getF61934d();
                kotlin.jvm.internal.o.f(f61934d, "processName(...)");
                boolean z16 = false;
                if (wk5.i0.l(f61934d, ":appbrand1", false) && p4.f139359c) {
                    z16 = true;
                }
                boolean z17 = z16;
                String f61934d2 = bVar.getF61934d();
                List<yr.c> f61935e = bVar.getF61935e();
                kotlin.jvm.internal.o.f(f61935e, "appList(...)");
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(f61935e, 10));
                for (yr.c cVar : f61935e) {
                    kotlin.jvm.internal.o.d(cVar);
                    if (cVar instanceof AppBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord) {
                        appBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord = (AppBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord) cVar;
                    } else {
                        String f61940d = cVar.getF61940d();
                        kotlin.jvm.internal.o.f(f61940d, "appId(...)");
                        yr.d f61941e = cVar.getF61941e();
                        kotlin.jvm.internal.o.f(f61941e, "appType(...)");
                        appBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord = new AppBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord(f61940d, f61941e, cVar.getF61942f());
                    }
                    arrayList2.add(appBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord);
                }
                yr.d f61936f = bVar.getF61936f();
                kotlin.jvm.internal.o.f(f61936f, "preferUsedAsType(...)");
                appBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess = new AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess(f61934d2, arrayList2, f61936f, z17, 0, 16, null);
            }
            arrayList.add(appBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess);
        }
        return new AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcessListWrap(arrayList);
    }
}
