package ti1;

import com.tencent.mm.pointers.PInt;
import nt0.b2;
import nt0.d2;
import yt.u2;

/* loaded from: classes7.dex */
public class j1 implements d2 {
    public j1(l1 l1Var) {
    }

    public boolean a(String str, String str2, PInt pInt) {
        if (!b2.E(str)) {
            return false;
        }
        ((xt.o) ((u2) bv4.n0.c(u2.class))).getClass();
        if (bu0.z.f(str)) {
            if (cu0.r.o(str2)) {
                pInt.value = 5;
                return true;
            }
            pInt.value = 4;
            return true;
        }
        if (bu0.z.g(str)) {
            pInt.value = 3;
            return true;
        }
        ((xt.o) ((u2) bv4.n0.c(u2.class))).getClass();
        if (bu0.z.i(str)) {
            pInt.value = 0;
            return true;
        }
        if (bu0.z.l(str)) {
            pInt.value = 6;
            return true;
        }
        pInt.value = 7;
        return true;
    }
}
