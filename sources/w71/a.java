package w71;

import android.text.TextUtils;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public abstract class a {
    public static String[] a(String[] strArr) throws IOException {
        byte[] bArrDecode;
        String[] strArr2 = new String[strArr.length];
        for (int i16 = 0; i16 < strArr.length; i16++) {
            String str = strArr[i16];
            if (str == null || !str.startsWith("data:image/")) {
                strArr2[i16] = strArr[i16];
            } else {
                String str2 = strArr[i16];
                String strO = "";
                if (!TextUtils.isEmpty(str2)) {
                    String strTrim = str2.substring(str2.indexOf("base64,") + 7).trim();
                    OutputStream outputStreamI = null;
                    try {
                        bArrDecode = Base64.decode(strTrim, 0);
                    } catch (Exception e16) {
                        m2.n("", e16, "writeToFile", new Object[0]);
                        bArrDecode = null;
                    }
                    if (bArrDecode != null && bArrDecode.length != 0) {
                        r6 r6Var = new r6(a3.f181960a.getCacheDir(), "preview_" + System.currentTimeMillis() + "_" + strTrim.hashCode());
                        try {
                            outputStreamI = w6.I(r6Var);
                            outputStreamI.write(bArrDecode);
                            try {
                                outputStreamI.close();
                            } catch (IOException unused) {
                            }
                            strO = r6Var.o();
                        } catch (Exception unused2) {
                            if (outputStreamI != null) {
                                try {
                                    outputStreamI.close();
                                } catch (IOException unused3) {
                                }
                            }
                        } catch (Throwable th6) {
                            if (outputStreamI != null) {
                                try {
                                    outputStreamI.close();
                                } catch (IOException unused4) {
                                }
                            }
                            throw th6;
                        }
                    }
                }
                strArr2[i16] = strO;
            }
        }
        return strArr2;
    }

    public static String[] b(String[] strArr, String[] strArr2) {
        String str;
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < strArr.length; i16++) {
            String str2 = strArr[i16];
            if (str2 != null && (str = strArr2[i16]) != null && !str2.equals(str)) {
                arrayList.add(strArr[i16]);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }
}
