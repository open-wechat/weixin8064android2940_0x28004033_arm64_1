package v63;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f379347a;

    /* renamed from: b, reason: collision with root package name */
    public long f379348b;

    /* renamed from: c, reason: collision with root package name */
    public long f379349c;

    /* renamed from: d, reason: collision with root package name */
    public long f379350d;

    /* renamed from: e, reason: collision with root package name */
    public long f379351e;

    public c(String str) {
        this.f379347a = "default";
        boolean z16 = x8.f182599a;
        this.f379348b = SystemClock.elapsedRealtime();
        this.f379349c = SystemClock.elapsedRealtime();
        this.f379350d = 0L;
        this.f379351e = 0L;
        this.f379347a = str;
    }

    public void a(long j16) {
        if (this.f379351e == 0) {
            boolean z16 = x8.f182599a;
            this.f379348b = SystemClock.elapsedRealtime();
        }
        this.f379350d += j16;
        this.f379351e++;
        boolean z17 = x8.f182599a;
        this.f379349c = SystemClock.elapsedRealtime();
    }

    public String b() {
        if (this.f379351e == 0) {
            return "";
        }
        double d16 = (this.f379349c - this.f379348b) / 1000.0d;
        if (d16 == 0.0d) {
            d16 = 1.0d;
        }
        return ((this.f379351e * 1.0d) / d16) + "";
    }

    public String c() {
        long j16 = this.f379351e;
        if (j16 == 0) {
            return "";
        }
        double d16 = (this.f379349c - this.f379348b) / 1000.0d;
        if (d16 == 0.0d) {
            d16 = 1.0d;
        }
        return String.format("CounterUtil %s tag %s count %s passed %.3f perValue %.3f/count counttime %.3f/s valuetime %.3f/s st:%s ed:%s diff%s", "", this.f379347a, Long.valueOf(j16), Double.valueOf(d16), Double.valueOf((this.f379350d * 1.0d) / this.f379351e), Double.valueOf((this.f379351e * 1.0d) / d16), Double.valueOf((this.f379350d * 1.0d) / d16), Long.valueOf(this.f379348b), Long.valueOf(this.f379349c), Long.valueOf(this.f379349c - this.f379348b));
    }

    public void d() {
        this.f379350d = 0L;
        this.f379351e = 0L;
    }
}
