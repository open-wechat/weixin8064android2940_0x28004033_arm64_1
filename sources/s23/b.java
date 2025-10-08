package s23;

import android.os.SystemClock;
import com.tencent.mm.appbrand.v8.IJSRuntime$Config;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import fk.o;

/* loaded from: classes8.dex */
public final class b implements o {

    /* renamed from: a, reason: collision with root package name */
    public long f351494a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IJSRuntime$Config f351495b;

    public b(IJSRuntime$Config iJSRuntime$Config) {
        this.f351495b = iJSRuntime$Config;
    }

    @Override // fk.o
    public void a() {
        boolean z16 = x8.f182599a;
        this.f351494a = SystemClock.elapsedRealtime();
    }

    @Override // fk.o
    public void b(long j16, long j17) {
        Long lValueOf = Long.valueOf(this.f351494a);
        if (!(lValueOf.longValue() > 0)) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            StringBuilder sb6 = new StringBuilder("hy: js runtime created using ");
            boolean z16 = x8.f182599a;
            sb6.append(SystemClock.elapsedRealtime() - jLongValue);
            sb6.append(" and is node snapshot? ");
            sb6.append(this.f351495b.f51292c);
            m2.j("MBNodeJSRuntimeWrapper", sb6.toString(), null);
        }
    }
}
