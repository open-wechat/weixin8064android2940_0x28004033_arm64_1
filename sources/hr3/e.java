package hr3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f264551a;

    /* renamed from: b, reason: collision with root package name */
    public final int f264552b;

    /* renamed from: c, reason: collision with root package name */
    public final String[] f264553c;

    /* renamed from: d, reason: collision with root package name */
    public final SnsInfo f264554d;

    /* renamed from: e, reason: collision with root package name */
    public final int f264555e;

    public e(SnsInfo snsInfo, int i16) {
        this.f264552b = 0;
        this.f264554d = snsInfo;
        this.f264555e = i16;
        this.f264552b = 0;
        this.f264551a = a(snsInfo != null ? snsInfo.getSnsId() : "", 0);
    }

    public static String a(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("makeKey", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager$TaskInfo");
        if (str == null) {
            String str2 = " _" + i16;
            SnsMethodCalculate.markEndTimeMs("makeKey", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager$TaskInfo");
            return str2;
        }
        String str3 = str + "_" + i16;
        SnsMethodCalculate.markEndTimeMs("makeKey", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTaskManager$TaskInfo");
        return str3;
    }

    public e(String str, String[] strArr) {
        this.f264552b = 0;
        this.f264553c = strArr;
        this.f264552b = 1;
        this.f264551a = a(str, 1);
    }
}
