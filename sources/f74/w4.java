package f74;

import android.util.ArrayMap;
import android.util.Base64;
import gf5.a20;
import gf5.fz;
import gf5.kb0;
import gf5.ux;
import gf5.wz;

/* loaded from: classes9.dex */
public abstract class w4 {
    public static final String a(kb0 tingItem) {
        kotlin.jvm.internal.o.g(tingItem, "tingItem");
        if (tingItem.d() == null) {
            return "";
        }
        try {
            fz fzVarD = tingItem.d();
            if (fzVarD != null) {
                ArrayMap arrayMap = fzVarD.N;
                fzVarD.f240148g = new ux();
                Boolean bool = Boolean.TRUE;
                arrayMap.put(4, bool);
                fzVarD.f240147f = new a20();
                arrayMap.put(3, bool);
                fzVarD.C = new wz();
                arrayMap.put(101, bool);
            } else {
                fzVarD = null;
            }
            if (fzVarD == null) {
                return "";
            }
            String strEncodeToString = Base64.encodeToString(fzVarD.toByteArray(), 2);
            kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
            return strEncodeToString;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TingListenItemUtils", e16, "encodeTingListenItem exception", new Object[0]);
            return "";
        }
    }

    public static final fz b(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 2);
            if (bArrDecode != null) {
                return new fz().parseFrom(bArrDecode);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TingListenItemUtils", e16, "parseTingListenItem exception", new Object[0]);
        }
        return null;
    }
}
