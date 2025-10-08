package js;

import bv4.n0;
import com.tencent.mm.vfs.r6;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import rg0.j1;

/* loaded from: classes6.dex */
public final class b {
    public b(kotlin.jvm.internal.i iVar) {
    }

    public final String a(g73.f fileMsgInfo) throws NoSuchAlgorithmException {
        String str;
        kotlin.jvm.internal.o.g(fileMsgInfo, "fileMsgInfo");
        int i16 = fileMsgInfo.f236587d;
        byte[] bytes = (fileMsgInfo.getLong(i16 + 0) + '-' + fileMsgInfo.getString(i16 + 3)).getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr2 = new char[32];
            int i17 = 0;
            for (int i18 = 0; i18 < 16; i18++) {
                byte b16 = bArrDigest[i18];
                int i19 = i17 + 1;
                cArr2[i17] = cArr[(b16 >>> 4) & 15];
                i17 = i19 + 1;
                cArr2[i19] = cArr[b16 & 15];
            }
            str = new String(cArr2);
        } catch (Exception unused) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        ((gs.g) ((hs.z) n0.c(hs.z.class))).getClass();
        return new r6(vj0.b.i0(j1.b().j() + "_AppMsgFileFeatureService"), str).o();
    }
}
