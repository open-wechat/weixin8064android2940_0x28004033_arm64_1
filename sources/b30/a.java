package b30;

import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import ec3.h;
import f60.u;
import java.util.ArrayList;
import pa0.a4;
import u01.w0;
import u01.x0;
import urgen.ur_C563.UR_379F;
import vj.f9;
import y20.i;

@cv4.b
/* loaded from: classes9.dex */
public final class a extends w implements z20.e {

    /* renamed from: d, reason: collision with root package name */
    public boolean f11493d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f11494e = new Object();

    public w0 aa() {
        int i16 = x0.f368759d;
        return (w0) UR_379F.UR_1332();
    }

    public void da() {
        if (this.f11493d) {
            return;
        }
        ((s01.f) ((i) n0.c(i.class))).aa();
        ((h) ((u) n0.c(u.class))).Fa();
        ((h) ((u) n0.c(u.class))).Ca();
        ArrayList arrayList = new ArrayList();
        ((a4) ((f9) n0.c(f9.class))).getClass();
        if (z84.c.f442847a.b()) {
            arrayList.add(10);
        }
        arrayList.add(11);
        w0 w0VarAa = ((a) ((z20.e) n0.c(z20.e.class))).aa();
        StringBuilder sb6 = new StringBuilder("initAffSync businessTypeList: %s, reddotSyncManager: ");
        sb6.append(w0VarAa != null ? Integer.valueOf(w0VarAa.hashCode()) : null);
        m2.j("MicroMsg.AffRedDotFeatureService", sb6.toString(), ph5.n0.e0(arrayList, ",", null, null, 0, null, null, 62, null));
        if (w0VarAa != null) {
            synchronized (this.f11494e) {
                if (this.f11493d) {
                    m2.s("MicroMsg.AffRedDotFeatureService", "initAffSync has init and ignore", null);
                } else {
                    this.f11493d = true;
                    UR_379F.UR_75EC(((x0) w0VarAa).getCppPointer(), ph5.n0.P0(arrayList));
                }
            }
        }
    }
}
