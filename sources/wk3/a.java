package wk3;

import com.tencent.mm.platformtools.SpellMap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;

/* loaded from: classes10.dex */
public abstract class a {
    public static double a(String str, String str2, int i16, int i17) {
        try {
            return new BigDecimal(x8.F(str.trim(), 0.0d) == 0.0d ? "0" : str.trim()).divide(new BigDecimal(str2.trim()), i16, i17).doubleValue();
        } catch (Exception e16) {
            m2.n("MicroMsg.BankRemitUtil", e16, "", new Object[0]);
            return 0.0d;
        }
    }

    public static char b(String str, char c16, boolean z16) throws UnsupportedEncodingException {
        String strA = SpellMap.a(str.charAt(0));
        return !x8.K0(strA) ? z16 ? strA.toUpperCase().charAt(0) : strA.charAt(0) : c16;
    }

    public static double c(String str, String str2) {
        try {
            double dF = x8.F(str, 0.0d);
            double dF2 = x8.F(str2, 0.0d);
            if (dF == 0.0d) {
                str = "0";
            }
            BigDecimal bigDecimal = new BigDecimal(str);
            if (dF2 == 0.0d) {
                str2 = "0";
            }
            return bigDecimal.multiply(new BigDecimal(str2)).doubleValue();
        } catch (Exception e16) {
            m2.n("MicroMsg.BankRemitUtil", e16, "", new Object[0]);
            return 0.0d;
        }
    }
}
