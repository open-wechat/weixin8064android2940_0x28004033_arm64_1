package wo3;

import androidx.lifecycle.c1;
import bv4.n0;
import com.tencent.mm.repairer.config.recovery.RepairerConfigRecoverPage;
import com.tencent.mm.repairer.config.recovery.RepairerConfigTimeLimitToRecover;
import rg0.j1;
import so3.r;
import so3.y;
import ug0.h;
import ug0.k;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a */
    public static final d f394115a = new d();

    /* renamed from: b */
    public static final boolean f394116b;

    /* renamed from: c */
    public static final long f394117c;

    /* renamed from: d */
    public static uo3.a f394118d;

    static {
        f394116b = qy1.d.g().c(new RepairerConfigRecoverPage()) == 1;
        f394117c = qy1.d.g().c(new RepairerConfigTimeLimitToRecover()) * 1000 * 60;
    }

    public final Long a(String str, int i16) {
        c1 c1VarA;
        ((r) ((qr.c1) n0.c(qr.c1.class))).requireAccountInitialized();
        if (str != null) {
            synchronized (k.f372755i) {
                j1.b().c();
                if (!k.class.isAssignableFrom(to3.a.class)) {
                    throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                }
                c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new h()).a(to3.a.class);
            }
            to3.b bVarL3 = ((to3.d) ((to3.a) c1VarA).C3(to3.d.class)).L3(i16 + '_' + str);
            if (bVarL3 != null) {
                return Long.valueOf(bVarL3.field_updateTime);
            }
        }
        return null;
    }

    public final void b() {
        ((y) n0.c(y.class)).da();
        f394118d = null;
    }
}
