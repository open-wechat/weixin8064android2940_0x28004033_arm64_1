package urgen.ur_0025;

import b84.c;
import b94.a5;
import b94.g4;
import bv4.n0;
import com.tencent.mm.repairer.config.ting.player.RepairerConfigTingFinderAudioPreferPlayMv;
import com.tencent.mm.repairer.config.ting.player.RepairerConfigTingPlayerTpTakeOverDownload;
import gf5.kb0;
import iw1.e0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.n;
import oy1.e;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\b\u0010\u0007\u001a\u00020\u0004H\u0007J\b\u0010\b\u001a\u00020\u0004H\u0007J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\b\u0010\u000b\u001a\u00020\u0004H\u0007J\b\u0010\f\u001a\u00020\u0004H\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u00a8\u0006\u000f"}, d2 = {"Lurgen/ur_0025/URS_22CB;", "", "()V", "UR_019A", "", "item", "", "UR_1E6B", "UR_5190", "UR_6ADC", "UR_7DC2", "UR_82F3", "UR_E175", "UR_ECA7", "", "plugin-ting_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class URS_22CB {
    public static final URS_22CB INSTANCE = new URS_22CB();

    private URS_22CB() {
    }

    public static final boolean UR_019A(byte[] item) {
        o.g(item, "item");
        kb0 kb0Var = (kb0) a5.d(item, new kb0());
        g gVar = g4.f13463a;
        return c.f13069a.b(kb0Var) == 3;
    }

    public static final boolean UR_1E6B() {
        return g4.a();
    }

    public static final boolean UR_5190() {
        g gVar = g4.f13463a;
        return (((e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigTingPlayerTpTakeOverDownload()) & 3) == 3;
    }

    public static final boolean UR_6ADC(byte[] item) {
        o.g(item, "item");
        kb0 kb0Var = (kb0) a5.d(item, new kb0());
        g gVar = g4.f13463a;
        return c.f13069a.b(kb0Var) == 3;
    }

    public static final boolean UR_7DC2(byte[] item) {
        o.g(item, "item");
        kb0 kb0Var = (kb0) a5.d(item, new kb0());
        g gVar = g4.f13463a;
        if (kb0Var.d().f240146e != 1) {
            return false;
        }
        if (!(c.f13069a.b(kb0Var) == 3)) {
            return false;
        }
        g gVar2 = g4.f13463a;
        return (((e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigTingPlayerTpTakeOverDownload()) & 3) == 3;
    }

    public static final boolean UR_82F3() {
        return ((Boolean) ((n) g4.f13463a).getValue()).booleanValue();
    }

    public static final boolean UR_E175() {
        return ((Boolean) ((n) g4.f13464b).getValue()).booleanValue();
    }

    public static final int UR_ECA7(byte[] item) {
        o.g(item, "item");
        kb0 kb0Var = (kb0) a5.d(item, new kb0());
        g gVar = g4.f13463a;
        if (kb0Var.d().f240146e == 4) {
            return ((((e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigTingFinderAudioPreferPlayMv()) == 1) && !g4.a()) ? 2 : 1;
        }
        return 1;
    }
}
