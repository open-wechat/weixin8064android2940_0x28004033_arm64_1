package we3;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import rg0.j1;
import sn0.g0;

@cv4.b
/* loaded from: classes7.dex */
public class x extends bv4.w implements jp1.t {
    public void aa(boolean z16, String str, long j16, boolean z17, boolean z18, String str2) {
        if (j1.a()) {
            if (!str.matches("\\d+")) {
                n nVar = (n) n0.c(n.class);
                nVar.requireAccountInitialized();
                if (nVar.f391484u != null) {
                    n nVar2 = (n) n0.c(n.class);
                    nVar2.requireAccountInitialized();
                    nVar2.f391484u.a(new q(this, z16, str, j16, z17, z18));
                    return;
                }
                return;
            }
            if (ff3.k.f228714a.c(4, g0.ch(str2, Long.parseLong(str)).V0()) != 0) {
                if (z16 || !z17 || ((n) n0.c(n.class)).Fa() == null) {
                    return;
                }
                ((n) n0.c(n.class)).Fa().I3(String.format("%s_%s", Long.valueOf(j16), 4));
                return;
            }
            n nVar3 = (n) n0.c(n.class);
            nVar3.requireAccountInitialized();
            if (nVar3.f391484u != null) {
                n nVar4 = (n) n0.c(n.class);
                nVar4.requireAccountInitialized();
                nVar4.f391484u.a(new q(this, z16, str, j16, z17, z18));
            }
        }
    }

    public void da(String str, long j16, boolean z16, String str2) {
        if (j1.a()) {
            if (!str.matches("\\d+")) {
                n nVar = (n) n0.c(n.class);
                nVar.requireAccountInitialized();
                if (nVar.f391484u != null) {
                    n nVar2 = (n) n0.c(n.class);
                    nVar2.requireAccountInitialized();
                    nVar2.f391484u.a(new r(this, str, j16, z16, str2));
                    return;
                }
                return;
            }
            i8 i8VarCh = g0.ch(str2, Long.parseLong(str));
            if (i8VarCh == null || i8VarCh.getMsgId() == 0 || i8VarCh.J0() != 0) {
                return;
            }
            if (ff3.k.f228714a.c(4, i8VarCh.V0()) == 0) {
                n nVar3 = (n) n0.c(n.class);
                nVar3.requireAccountInitialized();
                if (nVar3.f391484u != null) {
                    n nVar4 = (n) n0.c(n.class);
                    nVar4.requireAccountInitialized();
                    nVar4.f391484u.a(new r(this, str, j16, z16, str2));
                    return;
                }
                return;
            }
            ((n) n0.c(n.class)).Fa().getClass();
            String str3 = i8VarCh.P0() + "_4";
            n nVar5 = (n) n0.c(n.class);
            nVar5.requireAccountInitialized();
            nVar5.A.N3(str3);
            bf3.i.e(i8VarCh);
            m2.j("MicroMsg.C2CPreDownloadPLC", "c2c pre download: file msg open, msgId:" + i8VarCh.getMsgId(), null);
        }
    }

    public void fa(long j16, String str, boolean z16, boolean z17) {
        if (j1.a()) {
            n nVar = (n) n0.c(n.class);
            nVar.requireAccountInitialized();
            if (nVar.f391484u != null) {
                n nVar2 = (n) n0.c(n.class);
                nVar2.requireAccountInitialized();
                nVar2.f391484u.a(new t(this, j16, str, z16, z17));
            }
        }
    }

    public void ga(String str, int i16) {
        if (j1.a()) {
            n nVar = (n) n0.c(n.class);
            nVar.requireAccountInitialized();
            if (nVar.f391484u != null) {
                n nVar2 = (n) n0.c(n.class);
                nVar2.requireAccountInitialized();
                nVar2.f391484u.a(new w(this, str, i16));
            }
        }
    }
}
