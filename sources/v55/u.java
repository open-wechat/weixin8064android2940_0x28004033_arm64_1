package v55;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes7.dex */
public abstract class u {
    public static String a(i8 i8Var, w resType, boolean z16, boolean z17, int i16, Object obj) {
        boolean z18 = (i16 & 2) != 0 ? false : z16;
        boolean z19 = (i16 & 4) != 0 ? false : z17;
        kotlin.jvm.internal.o.g(i8Var, "<this>");
        kotlin.jvm.internal.o.g(resType, "resType");
        boolean z26 = i8Var.P0() == 0;
        return t.f378974a.m(n.a(i8Var), resType, i8Var.V0(), z26, z26 ? i8Var.getMsgId() : i8Var.P0(), null, z18, z19);
    }

    public static final String b(i8 i8Var, w resType) {
        kotlin.jvm.internal.o.g(i8Var, "<this>");
        kotlin.jvm.internal.o.g(resType, "resType");
        String strO = t.o(t.f378974a, n.a(i8Var), resType, i8Var.V0(), true, i8Var.getMsgId(), null, false, false, 96, null);
        if (w6.k(strO)) {
            String strA = a(i8Var, resType, false, true, 2, null);
            if (!kotlin.jvm.internal.o.b(strO, strA)) {
                m2.j("MicroMsg.C2CPath", "move c2c temp file, src[" + strO + "] -> dst[" + strA + "], businessType: " + n.a(i8Var) + ", resType: " + resType + ", talker: " + i8Var.V0() + ", localId: " + i8Var.getMsgId() + ", svrId: " + i8Var.P0() + ", ret: " + w6.y(strO, strA, true), null);
                return strA;
            }
        }
        return strO;
    }
}
