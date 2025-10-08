package gb0;

import android.database.Cursor;
import aw0.b3;
import aw0.m2;
import aw0.u2;
import aw0.z2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.mm6;
import wq4.u26;

@cv4.b
/* loaded from: classes7.dex */
public class i1 extends bv4.w implements hb0.v0, hb0.k0 {
    public Cursor aa(String str, String[] strArr) {
        if (x8.K0(str)) {
            return null;
        }
        u2 u2VarYa = m2.ya();
        u2VarYa.getClass();
        try {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(u2.o(z2.a(str), strArr));
            sb6.append(" where ");
            sb6.append(z2.a(str));
            sb6.append(".filename = '");
            String str2 = "" + str;
            x8.n(str2);
            sb6.append(str2);
            sb6.append("'");
            return u2VarYa.f10016a.a(sb6.toString(), null, 2);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.VideoInfoStorage", e16, "getByFileName error[%s]", e16.toString());
            return null;
        }
    }

    public boolean da(String str, String str2, int i16, String str3, String str4, int i17, String str5, int i18, u26 u26Var, String str6, long j16, String str7, String str8, String str9, boolean z16, long j17, mm6 mm6Var, String str10) {
        return b3.q(str, str2, i16, str3, str4, i17, str5, i18, u26Var, str6, new g73.a(j16, str7), str8, str9, z16, j17, mm6Var, str10);
    }
}
