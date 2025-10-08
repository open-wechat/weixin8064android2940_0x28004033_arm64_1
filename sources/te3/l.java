package te3;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.wallet_core.ui.r1;
import kotlin.jvm.internal.o;
import nt0.g9;
import r53.b4;
import r53.i3;
import rg0.j1;
import wk5.i0;

/* loaded from: classes4.dex */
public final class l implements b4 {
    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008d  */
    @Override // r53.b4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Y(java.lang.String r11, java.util.Map r12, com.tencent.mm.modelbase.p0 r13) {
        /*
            Method dump skipped, instructions count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: te3.l.Y(java.lang.String, java.util.Map, com.tencent.mm.modelbase.p0):void");
    }

    public final void b(String str, String str2, String str3) {
        m2.j("MicroMsg.PocketMoneyNewXMLListener", "will insert sysmsg from:" + str, null);
        if (str != null) {
            if ((str.length() > 0 ? str : null) == null) {
                return;
            }
            if (str2.length() == 0) {
                m2.e("MicroMsg.PocketMoneyNewXMLListener", "content null, cannot to insert sysmsg!", null);
                return;
            }
            String strF = f(f(str2, str), str3);
            k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
            i8 i8Var = new i8();
            i8Var.p1(0);
            i8Var.G1(str);
            i8Var.C1(6);
            i8Var.g1(strF);
            i8Var.h1(g9.m(str, System.currentTimeMillis() / 1000));
            i8Var.setType(10000);
            i8Var.i1(i8Var.F0() | 8);
            long jKa = k8VarKa.Ka(i8Var);
            if (jKa <= 0) {
                m2.j("MicroMsg.PocketMoneyNewXMLListener", "failed to insert sysmsg", null);
                return;
            }
            m2.j("MicroMsg.PocketMoneyNewXMLListener", "sysmsg inserted: " + jKa, null);
        }
    }

    public final String f(String str, String str2) {
        if (str2 == null) {
            return str;
        }
        if ((str2.length() > 0 ? str2 : null) == null) {
            return str;
        }
        String str3 = "$" + str2 + '$';
        String strZ = r1.z(str2);
        o.f(strZ, "getDisplayName(...)");
        return i0.r(str, str3, strZ, false);
    }
}
