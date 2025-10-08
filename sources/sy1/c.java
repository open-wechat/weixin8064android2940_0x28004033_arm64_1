package sy1;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.d0;
import java.util.HashSet;

/* loaded from: classes6.dex */
public class c {

    /* renamed from: a */
    public static c f359542a;

    /* renamed from: b */
    public static final HashSet f359543b;

    static {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        f359543b = new HashSet();
        for (d0 d0Var : d0.values()) {
            f359543b.add(d0Var.name());
        }
        m2.j("MicroMsg.ExptMMKV", "get mulit expt enum cost time [%d]", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    public static c b() {
        if (f359542a == null) {
            f359542a = new c();
        }
        return f359542a;
    }

    public final boolean a() {
        if (a3.q()) {
            return true;
        }
        m2.o("MicroMsg.ExptMMKV", "%s only mm process can write expt info", d());
        return false;
    }

    public String c(d0 d0Var, String str, boolean z16) {
        return qy1.d.g().j(d0Var.name(), str, z16, true);
    }

    public final String d() {
        return hashCode() + "";
    }
}
