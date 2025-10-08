package pa3;

import android.text.TextUtils;
import ca3.t;
import iv0.r;

/* loaded from: classes9.dex */
public abstract class d {
    public static boolean a(r rVar) {
        return (rVar == null || TextUtils.isEmpty(rVar.F) || !"hls".equalsIgnoreCase(rVar.F)) ? false : true;
    }

    public static boolean b(int i16) {
        if (i16 != 0 && i16 != 1 && i16 != 4 && i16 != 5 && i16 != 14) {
            switch (i16) {
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                    break;
                default:
                    ca3.e eVarL = t.l();
                    return eVarL != null && eVarL.f(i16);
            }
        }
        return true;
    }
}
