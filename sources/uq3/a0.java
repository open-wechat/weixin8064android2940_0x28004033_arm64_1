package uq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f374845a = new ArrayList();

    public a0 a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveInfo$AdFinderLivePreviewInfo");
        if (bv3.b0.c(map)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveInfo$AdFinderLivePreviewInfo");
            return null;
        }
        try {
            if (!map.containsKey(str)) {
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveInfo$AdFinderLivePreviewInfo");
                return null;
            }
            boolean z16 = x8.f182599a;
            new z().a(map, str + ".productInfo");
            String str2 = str + ".liveCheerIconList.iconInfo";
            int i16 = 0;
            while (true) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str2);
                sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
                String string = sb6.toString();
                if (!map.containsKey(string)) {
                    SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveInfo$AdFinderLivePreviewInfo");
                    return this;
                }
                y yVar = new y();
                yVar.a(map, string);
                ((ArrayList) this.f374845a).add(yVar);
                i16++;
            }
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdFinderLiveInfo$AdFinderLivePreviewInfo");
            return null;
        }
    }
}
