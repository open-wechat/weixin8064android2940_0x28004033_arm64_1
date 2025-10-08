package n73;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import rg0.j1;

/* loaded from: classes8.dex */
public abstract class l {
    public static void a(String str, String str2, byte[] bArr) {
        int iA;
        if (TextUtils.isEmpty(str) || bArr == null) {
            m2.e("MicroMsg.MsgSynchronizeUtil", "appendFile dir:%s fileName:%s ", str, str2);
            return;
        }
        int i16 = 3;
        while (true) {
            int i17 = i16 - 1;
            if (i16 <= 0) {
                return;
            }
            long jF = zf1.l.f(str + str2);
            try {
                z7 z7VarA = z7.a(str);
                String str3 = z7VarA.f199965f;
                if (str3 != null) {
                    String strK = e8.k(str3, false, false);
                    if (!str3.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                b3 b3Var = a3.f199467a;
                z2 z2VarO = b3Var.o(z7VarA, null);
                if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                    z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
                    if (z2VarO2.a()) {
                        z2VarO2.f199952a.t(z2VarO2.f199953b);
                    }
                }
                String str4 = str + "/" + str2;
                r6 r6Var = new r6(str4);
                if (!r6Var.m()) {
                    r6Var.k();
                }
                iA = w6.a(str4, bArr);
            } catch (Exception e16) {
                m2.n("MicroMsg.MsgSynchronizeUtil", e16, "", new Object[0]);
                iA = -1;
            }
            long jF2 = zf1.l.f(str + str2);
            if (iA == 0 && jF2 >= bArr.length) {
                return;
            }
            m2.e("MicroMsg.MsgSynchronizeUtil", "appendFile retry:%d append:%d  old:%d  new:%d  data:%d", Integer.valueOf(i17), Integer.valueOf(iA), Long.valueOf(jF), Long.valueOf(jF2), Integer.valueOf(bArr.length));
            i16 = i17;
        }
    }

    public static String b() {
        return j1.u().h() + "msgsynchronize/";
    }

    public static String c() {
        try {
            String str = j1.u().h() + "msgsynchronize.zip";
            r6 r6Var = new r6(str);
            if (!r6Var.m()) {
                r6Var.k();
            }
            return str;
        } catch (Exception e16) {
            m2.n("MicroMsg.MsgSynchronizeUtil", e16, "", new Object[0]);
            return "";
        }
    }
}
