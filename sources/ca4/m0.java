package ca4;

import android.net.TrafficStats;
import android.os.Build;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class m0 implements w {

    /* renamed from: j, reason: collision with root package name */
    public static final int f21405j = Process.myUid();

    /* renamed from: a, reason: collision with root package name */
    public final c f21406a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f21407b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f21408c;

    /* renamed from: d, reason: collision with root package name */
    public long f21409d;

    /* renamed from: e, reason: collision with root package name */
    public long f21410e;

    /* renamed from: f, reason: collision with root package name */
    public long f21411f;

    /* renamed from: g, reason: collision with root package name */
    public long f21412g;

    /* renamed from: h, reason: collision with root package name */
    public long f21413h;

    /* renamed from: i, reason: collision with root package name */
    public long f21414i;

    public m0() {
        this.f21407b = false;
        boolean z16 = true;
        if (Build.VERSION.SDK_INT >= 28) {
            this.f21407b = true;
            this.f21406a = new z();
        }
        try {
            int i16 = f21405j;
            this.f21409d = TrafficStats.getUidRxBytes(i16);
            this.f21410e = TrafficStats.getUidTxBytes(i16);
            long mobileRxBytes = TrafficStats.getMobileRxBytes();
            long mobileTxBytes = TrafficStats.getMobileTxBytes();
            this.f21411f = TrafficStats.getTotalRxBytes() - mobileRxBytes;
            this.f21412g = TrafficStats.getTotalTxBytes() - mobileTxBytes;
            if (this.f21409d == -1 || this.f21410e == -1) {
                z16 = false;
            }
            this.f21408c = z16;
        } catch (NullPointerException e16) {
            m2.j("TrafficStatsWrapper", e16.toString(), null);
            this.f21408c = false;
        }
    }
}
