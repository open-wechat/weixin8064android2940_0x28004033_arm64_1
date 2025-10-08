package urgen.ur_C563;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import kotlin.Metadata;
import lv0.b0;
import nt0.w1;
import r53.i3;
import rg0.j1;
import s53.h0;
import wq4.pw2;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0007J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0007\u00a8\u0006\f"}, d2 = {"Lurgen/ur_C563/URS_91DC;", "", "", "UR_8D02", "", "open", "value", "functionId", "Loh5/f0;", "UR_CCBA", "<init>", "()V", "plugin-ilink_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class URS_91DC {
    public static final URS_91DC INSTANCE = new URS_91DC();

    private URS_91DC() {
    }

    public static final long UR_8D02() {
        return w1.j();
    }

    public static final void UR_CCBA(boolean z16, long j16, long j17) {
        long j18 = w1.j();
        long j19 = z16 ? j18 & (~j16) : j18 | j16;
        m2.j("MicroMsg.ExtStatus2JavaStatic", "switchStateChange open: " + z16 + ", value: " + j16 + ", functionId: " + j17 + ", extStatus2: " + j19, null);
        int i16 = z16 ? 1 : 2;
        j1.u().d().x(y2.USERINFO_EXT_STATUS2_LONG_SYNC, Long.valueOf(j19));
        pw2 pw2Var = new pw2();
        pw2Var.f407714d = (int) j17;
        pw2Var.f407715e = i16;
        ((b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new h0(23, pw2Var));
    }
}
