package it1;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import kotlin.jvm.internal.o;
import pp.k;

/* loaded from: classes4.dex */
public final class a extends i {
    public a(String appId, String stockId, String uxInfo, String compId) {
        o.g(appId, "appId");
        o.g(stockId, "stockId");
        o.g(uxInfo, "uxInfo");
        o.g(compId, "compId");
        k kVar = new k();
        kVar.f329308d = appId;
        kVar.f329309e = stockId;
        kVar.f329310f = uxInfo;
        kVar.f329311g = compId;
        l lVar = new l();
        lVar.f66574a = kVar;
        lVar.f66575b = new pp.l();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66576c = "/cgi-bin/mmoc-bin/adplayinfo/send_ad_coupon";
        lVar.f66577d = 4743;
        k(lVar.a());
    }
}
