package q91;

import com.tencent.mm.plugin.appbrand.report.s0;
import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes8.dex */
public class c implements com.tencent.mm.plugin.appbrand.profile.a {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f333872a = {1088};

    public void b(long j16, long j17, long j18) {
        g0.INSTANCE.B(j16, j17, j18);
    }

    public void c(long j16, long j17, long j18, boolean z16) {
        g0.INSTANCE.idkeyStat(j16, j17, j18, z16);
        long[] jArr = this.f333872a;
        int length = jArr.length;
        boolean z17 = false;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                break;
            }
            if (jArr[i16] == j16) {
                z17 = true;
                break;
            }
            i16++;
        }
        if (z17) {
            s0.j(null, 0, 0, j16, j17, j18);
        }
    }
}
