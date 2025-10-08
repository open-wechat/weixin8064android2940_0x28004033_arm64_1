package urgen.ur_E2DE;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z;
import gf5.t6;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.w1;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007\u00a8\u0006\u0005"}, d2 = {"Lurgen/ur_E2DE/URS_F857;", "", "()V", "UR_A95B", "", "plugin-ilink_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class URS_F857 {
    public static final URS_F857 INSTANCE = new URS_F857();

    private URS_F857() {
    }

    public static final byte[] UR_A95B() {
        t6 t6Var = new t6();
        String str = z.f182616a;
        t6Var.f244534d = false;
        boolean[] zArr = t6Var.f244536f;
        zArr[1] = true;
        if (a3.q()) {
            t6Var.f244535e = w1.s();
            zArr[2] = true;
        }
        byte[] byteArray = t6Var.toByteArray();
        o.d(byteArray);
        return byteArray;
    }
}
