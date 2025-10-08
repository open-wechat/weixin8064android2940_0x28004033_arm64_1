package ew1;

import com.tencent.mm.jni.utils.UtilsJni;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f224348a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static byte[] f224349b;

    /* renamed from: c, reason: collision with root package name */
    public static byte[] f224350c;

    /* renamed from: d, reason: collision with root package name */
    public static byte[] f224351d;

    public final String a(String filePath, boolean z16) throws IOException {
        byte[][] bArrAesGcmEncryptWithNonce;
        o.g(filePath, "filePath");
        try {
            InputStream inputStreamF = w6.F(filePath);
            o.f(inputStreamF, "openRead(...)");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            for (int i16 = inputStreamF.read(); i16 != -1; i16 = inputStreamF.read()) {
                byteArrayOutputStream.write(i16);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            o.f(byteArray, "toByteArray(...)");
            if (z16) {
                UtilsJni.cryptGenRandom(32);
                UtilsJni.cryptGenRandom(12);
                bArrAesGcmEncryptWithNonce = UtilsJni.AesGcmEncryptWithNonce(f224349b, f224350c, null, byteArray);
                byte[] bArr = bArrAesGcmEncryptWithNonce[1];
            } else {
                f224350c = UtilsJni.cryptGenRandom(12);
                byte[] bArrCryptGenRandom = UtilsJni.cryptGenRandom(32);
                f224349b = bArrCryptGenRandom;
                bArrAesGcmEncryptWithNonce = UtilsJni.AesGcmEncryptWithNonce(bArrCryptGenRandom, f224350c, null, byteArray);
                f224351d = bArrAesGcmEncryptWithNonce[1];
            }
            String strS = w6.s(filePath);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(strS);
            sb6.append("/enc_");
            z7 z7VarA = z7.a(filePath);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            String strSubstring = z7VarA.f199965f;
            int iLastIndexOf = strSubstring.lastIndexOf("/");
            if (iLastIndexOf >= 0) {
                strSubstring = strSubstring.substring(iLastIndexOf + 1);
            }
            sb6.append(strSubstring);
            String string = sb6.toString();
            OutputStream outputStreamL = w6.L(string, false);
            o.f(outputStreamL, "openWrite(...)");
            outputStreamL.write(bArrAesGcmEncryptWithNonce[0]);
            outputStreamL.flush();
            outputStreamL.close();
            w6.l(string);
            return string;
        } catch (FileNotFoundException unused) {
            return "";
        }
    }
}
