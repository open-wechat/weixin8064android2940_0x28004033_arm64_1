package dg5;

import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.soter.core.biometric.FingerprintManagerProxy;
import gg5.t0;
import gg5.u3;
import gg5.w3;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    public String f211303a = "";

    /* renamed from: b, reason: collision with root package name */
    public int f211304b = -1;

    /* renamed from: c, reason: collision with root package name */
    public long f211305c = -1;

    /* renamed from: d, reason: collision with root package name */
    public long f211306d = -1;

    /* renamed from: e, reason: collision with root package name */
    public long f211307e = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f211308f = 1;

    public void a(boolean z16, int i16, String str) {
        String string;
        String str2;
        this.f211303a = str;
        this.f211304b = i16;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f211306d = jCurrentTimeMillis;
        this.f211307e = jCurrentTimeMillis - this.f211305c;
        this.f211308f = z16 ? 1 : 2;
        StringBuilder sb6 = new StringBuilder("20250904,");
        sb6.append(XWalkEnvironment.d());
        sb6.append(",");
        sb6.append(this.f211303a);
        sb6.append(",");
        sb6.append(this.f211304b);
        sb6.append(",");
        sb6.append(this.f211305c);
        sb6.append(",");
        sb6.append(this.f211306d);
        sb6.append(",");
        sb6.append(this.f211307e);
        sb6.append(",");
        sb6.append(this.f211308f);
        sb6.append(",");
        sb6.append(XWalkEnvironment.f321769c.getPackageName());
        sb6.append(",");
        sb6.append(Looper.myLooper() != Looper.getMainLooper() ? 0 : 1);
        sb6.append(",");
        sb6.append(u3.b());
        sb6.append(",");
        com.tencent.xweb.b.m().getClass();
        sb6.append(com.tencent.xweb.b.f204200b);
        sb6.append(",");
        if (TextUtils.isEmpty(gg5.e.f246909d)) {
            Bundle bundle = XWalkEnvironment.f321780n;
            synchronized (bundle) {
                string = bundle.getString(FingerprintManagerProxy.FINGERPRINT_SERVICE, "");
            }
            gg5.e.f246909d = string;
            if (TextUtils.isEmpty(string)) {
                gg5.e.f246909d = Build.FINGERPRINT;
            }
            str2 = gg5.e.f246909d;
        } else {
            str2 = gg5.e.f246909d;
        }
        sb6.append(str2.replaceAll(",", " "));
        String string2 = sb6.toString();
        w3.f("KVReportForWebViewCore", "report:" + string2);
        t0.t(24761, string2);
    }
}
