package dv0;

import android.text.TextUtils;
import com.tencent.mm.storage.i8;
import nt0.s9;
import r53.f3;
import r53.w3;
import yt.u2;

@cv4.b
/* loaded from: classes7.dex */
public class k1 extends bv4.w implements w3 {

    /* renamed from: d, reason: collision with root package name */
    public final j1 f216362d = new j1(null);

    /* renamed from: e, reason: collision with root package name */
    public f3 f216363e;

    public String aa(i8 i8Var) {
        String strC;
        f3 f3Var = this.f216363e;
        if (f3Var == null) {
            return null;
        }
        ((ti1.u0) f3Var).getClass();
        u2 u2Var = (u2) bv4.n0.c(u2.class);
        String strV0 = i8Var.V0();
        ((xt.o) u2Var).getClass();
        if (!bu0.z.f(strV0)) {
            return s9.f(i8Var);
        }
        String str = cu0.r.f206087a;
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf("<climsgid>");
        if (iIndexOf >= 0) {
            int i16 = iIndexOf + 10;
            int iIndexOf2 = str.indexOf("</climsgid>", i16 + 1);
            if (iIndexOf2 >= 0) {
                String strSubstring = str.substring(i16, iIndexOf2);
                if (TextUtils.isEmpty(cu0.r.f206088b) || !strSubstring.contains(cu0.r.f206088b)) {
                    strC = strSubstring + cu0.r.f206089c.incrementAndGet();
                } else {
                    strC = cu0.r.c(cu0.r.f206088b);
                }
                return str.substring(0, i16) + strC + str.substring(iIndexOf2);
            }
        }
        return str;
    }
}
