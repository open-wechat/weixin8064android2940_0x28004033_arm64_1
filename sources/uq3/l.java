package uq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    public int f374975a;

    /* renamed from: b, reason: collision with root package name */
    public int f374976b;

    public static l a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdDynamicUpdateInfo$Action");
        if (bv3.b0.c(map)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdDynamicUpdateInfo$Action");
            return null;
        }
        int iD1 = x8.D1((String) map.get(str + ".type"), 0);
        int iD12 = x8.D1((String) map.get(str + ".expireTime"), 0) * 1000;
        if (iD1 == 0 || iD12 == 0) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdDynamicUpdateInfo$Action");
            return null;
        }
        l lVar = new l();
        lVar.f374975a = iD1;
        lVar.f374976b = iD12;
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdDynamicUpdateInfo$Action");
        return lVar;
    }
}
