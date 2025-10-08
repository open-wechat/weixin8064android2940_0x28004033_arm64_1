package hd;

import com.tencent.mm.plugin.appbrand.utils.b3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class j implements b3 {
    public j(a aVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void b(String str) {
        m2.e("Luggage.AppBrandGameServiceLogicImp", "Inject WAGame Library Script Failed: %s", str);
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.b3
    public void onSuccess(String str) {
        m2.j("Luggage.AppBrandGameServiceLogicImp", "Inject WAGame Library Script suc: %s", str);
    }
}
