package if3;

import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import java.security.NoSuchAlgorithmException;
import sn0.g0;
import ug0.o;
import we3.n;

@cv4.b
/* loaded from: classes7.dex */
public final class k extends o implements q70.l {
    public final void Ca(long j16, String str, int i16) {
        i8 i8VarN = g0.U0.n(str, j16);
        if (i8VarN == null || i8VarN.getMsgId() <= 0 || ff3.k.f228714a.c(i16, i8VarN.V0()) == 0) {
            return;
        }
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        nVar.B.d(j16, i16, i8VarN.P0());
    }

    public String Fa(long j16, String str, int i16) throws NoSuchAlgorithmException {
        if (!ug0.g.class.isAssignableFrom(m.class)) {
            throw new IllegalArgumentException(getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(getViewModel(), new ug0.e(this)).a(m.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        String strI3 = ((m) ((ug0.g) c1VarA)).I3(i16);
        if (x8.K0(strI3)) {
            m2.e("MicroMsg.PreloadMediaMoveFSC", "get root path error", null);
            return "";
        }
        if (!w6.k(strI3)) {
            w6.v(strI3);
        }
        if (str == null || wk5.n0.K(str)) {
            m2.s("MicroMsg.PreloadMediaMoveFSC", "talker is null", null);
            return strI3 + j16;
        }
        byte[] bytes = str.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String str2 = strI3 + rj.k.g(bytes);
        if (!w6.k(str2)) {
            w6.v(str2);
        }
        return str2 + '/' + j16;
    }

    public final boolean Ia(long j16, String str, int i16) {
        i8 i8VarN = g0.U0.n(str, j16);
        if (i8VarN == null || i8VarN.getMsgId() <= 0 || ff3.k.f228714a.c(i16, i8VarN.V0()) == 0) {
            return false;
        }
        ff3.c cVarFa = ((n) n0.c(n.class)).Fa();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i8VarN.P0());
        sb6.append('_');
        sb6.append(i16);
        String msgItemId = sb6.toString();
        cVarFa.getClass();
        kotlin.jvm.internal.o.g(msgItemId, "msgItemId");
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        jf3.a aVarM3 = nVar.A.M3(msgItemId);
        if (aVarM3 != null) {
            return aVarM3.P0() == 2 || (aVarM3.P0() == 1 && aVarM3.Q0() != aVarM3.I0()) || (aVarM3.P0() == 4 && aVarM3.Q0() != aVarM3.I0());
        }
        return false;
    }

    public void Ka(long j16, String str) {
        ((m) ug0.g.f372751e.a(this, m.class)).getClass();
    }

    public void Ma(String str, long j16, int i16) {
        ((m) ug0.g.f372751e.a(this, m.class)).getClass();
    }
}
