package uq3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;

/* loaded from: classes4.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public String f374848a;

    /* renamed from: b, reason: collision with root package name */
    public String f374849b;

    public static b a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdAvatarFinderTopicInfo");
        if (bv3.b0.c(map)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdAvatarFinderTopicInfo");
            return null;
        }
        try {
            String str2 = (String) map.get(str + ".finderEncryptedTopicId");
            String str3 = (String) map.get(str + ".finderTopicName");
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                b bVar = new b();
                bVar.f374848a = str2;
                bVar.f374849b = str3;
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdAvatarFinderTopicInfo");
                return bVar;
            }
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdAvatarFinderTopicInfo");
            return null;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdAvatarFinderTopicInfo");
            return null;
        }
    }
}
