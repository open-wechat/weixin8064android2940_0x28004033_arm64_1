package qw3;

import android.os.SystemClock;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class i {

    /* renamed from: a */
    public final String f340692a;

    /* renamed from: b */
    public final String f340693b;

    /* renamed from: c */
    public final String f340694c;

    /* renamed from: d */
    public final String f340695d;

    /* renamed from: e */
    public final boolean f340696e;

    /* renamed from: f */
    public final long f340697f;

    /* renamed from: g */
    public final SnsInfo f340698g;

    /* renamed from: h */
    public final long f340699h;

    /* renamed from: i */
    public final String f340700i;

    /* renamed from: j */
    public int f340701j;

    /* renamed from: k */
    public final int f340702k;

    /* renamed from: l */
    public final int f340703l;

    public i(String str, String str2, String str3, String str4, SnsInfo snsInfo, boolean z16, int i16) {
        this.f340701j = 0;
        this.f340702k = 0;
        this.f340692a = str;
        this.f340693b = str2;
        this.f340694c = str3 == null ? "" : str3;
        this.f340695d = str4 == null ? "" : str4;
        this.f340696e = z16;
        this.f340697f = SystemClock.elapsedRealtime();
        this.f340698g = snsInfo;
        this.f340699h = System.currentTimeMillis();
        this.f340703l = i16;
    }

    public static i a(String str, int i16, int i17, String str2, String str3, String str4, SnsInfo snsInfo, boolean z16, String str5) {
        SnsMethodCalculate.markStartTimeMs("newInstance", "com.tencent.mm.plugin.sns.device.appstore.ApkWatcherInfo");
        try {
            i iVar = new i(str, i16, i17, str2, str3, str4, snsInfo, z16, str5);
            SnsMethodCalculate.markEndTimeMs("newInstance", "com.tencent.mm.plugin.sns.device.appstore.ApkWatcherInfo");
            return iVar;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("newInstance", "com.tencent.mm.plugin.sns.device.appstore.ApkWatcherInfo");
            return null;
        }
    }

    public i(String str, int i16, int i17, String str2, String str3, String str4, SnsInfo snsInfo, boolean z16, String str5) {
        this.f340702k = 0;
        this.f340692a = str;
        this.f340701j = i16;
        this.f340702k = i17;
        this.f340693b = str2;
        this.f340694c = x8.K0(str3) ? "" : str3;
        this.f340695d = x8.K0(str4) ? "" : str4;
        this.f340696e = z16;
        this.f340697f = SystemClock.elapsedRealtime();
        this.f340698g = snsInfo;
        this.f340699h = System.currentTimeMillis();
        this.f340700i = str5;
    }
}
