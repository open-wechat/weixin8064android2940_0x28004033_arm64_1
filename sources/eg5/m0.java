package eg5;

import android.content.Context;
import com.tencent.xweb.n1;
import com.tencent.xweb.z2;
import gg5.t0;
import gg5.w3;
import gg5.x3;
import java.util.HashMap;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class m0 {

    /* renamed from: a, reason: collision with root package name */
    public static final l0 f221258a = new h0();

    /* renamed from: b, reason: collision with root package name */
    public static final k0 f221259b = new hg5.p();

    public static boolean a() {
        if (x3.f247091b == null) {
            w3.g("XWebUpdater", "checkUpdateTimeThreshold, init xweb environment first");
            return false;
        }
        long j16 = x3.h("UPDATEINFOTAG").getLong("last_check_update_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jL = gg5.m0.l();
        w3.f("XWebUpdater", "checkUpdateTimeThreshold, timeThreshold=" + jL + ", lastCheckTime=" + j16 + ", currentTime=" + jCurrentTimeMillis);
        if (z2.f(XWalkEnvironment.f321769c) <= 0 || Math.abs(jCurrentTimeMillis - j16) >= jL) {
            return true;
        }
        w3.g("XWebUpdater", "checkUpdateTimeThreshold, check too fast");
        return false;
    }

    public static void b(Context context, HashMap map) {
        n1 n1Var = t0.f247072c;
        if (n1Var != null) {
            n1Var.b(577L, 180L, 1L);
        }
        w3.f("XWebUpdater", "startCheck, start check plugin update");
        k0 k0Var = f221259b;
        hg5.p pVar = (hg5.p) k0Var;
        pVar.f261533a = "";
        pVar.f261534b = null;
        ((hg5.p) k0Var).c(context, map);
    }
}
