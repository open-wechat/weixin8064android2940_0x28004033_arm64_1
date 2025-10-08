package qf3;

import android.graphics.Bitmap;
import bv4.w;
import com.tencent.mm.sdk.platformtools.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import pv0.o;

@cv4.b
/* loaded from: classes.dex */
public final class e extends w implements t70.e {
    public String aa(String str, String str2) throws Throwable {
        if (!w6.k(str2)) {
            return null;
        }
        String str3 = str2 + '_' + w6.q(str2);
        int iA = l.a(str2);
        o oVarH = o.h();
        String strD = oVarH != null ? oVarH.d(str, str3) : null;
        if (strD == null) {
            return null;
        }
        r6 r6Var = new r6(z7.a(strD));
        if (r6Var.m() && r6Var.x() && r6Var.z() > 0) {
            return strD;
        }
        if (!x.s(str2, 1080, 1080, Bitmap.CompressFormat.JPEG, 80, strD)) {
            m2.e("MicroMsg.ProfileUtilsFeature", "createThumbNail big pic fail", null);
            return null;
        }
        if (iA == 0 || x.u0(strD, iA, Bitmap.CompressFormat.JPEG, 80, strD)) {
            return strD;
        }
        m2.e("MicroMsg.ProfileUtilsFeature", "rotate big pic fail", null);
        return null;
    }
}
