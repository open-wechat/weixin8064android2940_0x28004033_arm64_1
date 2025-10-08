package urgen.ur_C563;

import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.kc;
import tq4.lf;
import vn.q;
import vn.w0;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007J\b\u0010\u0007\u001a\u00020\u0004H\u0007J\b\u0010\b\u001a\u00020\u0004H\u0007J\b\u0010\t\u001a\u00020\u0004H\u0007J\b\u0010\n\u001a\u00020\u000bH\u0007J\b\u0010\f\u001a\u00020\u000bH\u0007\u00a8\u0006\r"}, d2 = {"Lurgen/ur_C563/URS_E554;", "", "()V", "UR_0ACA", "", "UR_31C1", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "UR_BE04", "UR_D7DD", "UR_DB03", "UR_E305", "", "UR_F656", "plugin-ilink_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class URS_E554 {
    public static final URS_E554 INSTANCE = new URS_E554();

    private URS_E554() {
    }

    public static final String UR_0ACA() {
        return w0.k();
    }

    public static final String UR_31C1(String name) {
        o.g(name, "name");
        String strI = w6.i(q7.b(name), false);
        return strI == null ? "" : strI;
    }

    public static final String UR_BE04() {
        String REV = z.f182620e;
        o.f(REV, "REV");
        return REV;
    }

    public static final String UR_D7DD() {
        String DEVICE_TYPE = q.f384892a;
        o.f(DEVICE_TYPE, "DEVICE_TYPE");
        return DEVICE_TYPE;
    }

    public static final String UR_DB03() {
        String strI = w6.i(q7.b("aff_biz"), false);
        return strI == null ? "" : strI;
    }

    public static final long UR_E305() {
        return kc.c();
    }

    public static final long UR_F656() {
        return lf.f366626g;
    }
}
