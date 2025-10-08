package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class o3 {

    /* renamed from: a, reason: collision with root package name */
    public static final o3 f313784a = new o3();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f313785b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final kotlinx.coroutines.flow.h2 f313786c = kotlinx.coroutines.flow.q2.b(0, 1, zk5.u.DROP_OLDEST, 1, null);

    public final void a(String str, di5.a callback) {
        SnsMethodCalculate.markStartTimeMs("registerAdRemovedListener", "com.tencent.mm.plugin.sns.ad.helper.AdRemovedEventHelper");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.e("AdRemovedEventHelper", "registerAdRemovedListener() called with: snsStringId = null!", null);
            SnsMethodCalculate.markEndTimeMs("registerAdRemovedListener", "com.tencent.mm.plugin.sns.ad.helper.AdRemovedEventHelper");
            return;
        }
        Map map = f313785b;
        synchronized (map) {
            try {
                List arrayList = (List) ((LinkedHashMap) map).get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(callback);
                map.put(str, arrayList);
                com.tencent.mm.sdk.platformtools.m2.j("AdRemovedEventHelper", "registerAd, snsId=" + str + ", size=" + arrayList.size(), null);
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("registerAdRemovedListener", "com.tencent.mm.plugin.sns.ad.helper.AdRemovedEventHelper");
                throw th6;
            }
        }
        SnsMethodCalculate.markEndTimeMs("registerAdRemovedListener", "com.tencent.mm.plugin.sns.ad.helper.AdRemovedEventHelper");
    }
}
