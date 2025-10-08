package cf5;

import io.flutter.embedding.android.KeyboardMap;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

/* loaded from: classes11.dex */
public abstract class j {
    public static void a(f fVar, File file, long j16, i iVar) throws Throwable {
        BufferedInputStream bufferedInputStream;
        f fVar2 = new f(fVar);
        fVar2.a(0);
        fVar2.b(file.length());
        fVar2.f23510g = file.length();
        if (j16 < 0 || j16 > KeyboardMap.kValueMask) {
            throw new IllegalArgumentException("Bad CRC32: " + j16);
        }
        fVar2.f23509f = j16;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            iVar.c(new f(fVar2));
            byte[] bArr = new byte[4096];
            while (true) {
                int i16 = bufferedInputStream.read(bArr);
                if (i16 == -1) {
                    iVar.b();
                    bufferedInputStream.close();
                    return;
                }
                iVar.write(bArr, 0, i16);
            }
        } catch (Throwable th7) {
            th = th7;
            bufferedInputStream2 = bufferedInputStream;
            if (bufferedInputStream2 != null) {
                bufferedInputStream2.close();
            }
            throw th;
        }
    }

    public static void b(h hVar, f fVar, i iVar) throws Throwable {
        InputStream inputStreamC;
        try {
            inputStreamC = hVar.c(fVar);
        } catch (Throwable th6) {
            th = th6;
            inputStreamC = null;
        }
        try {
            iVar.c(new f(fVar));
            byte[] bArr = new byte[4096];
            while (true) {
                int i16 = inputStreamC.read(bArr);
                if (i16 == -1) {
                    iVar.b();
                    inputStreamC.close();
                    return;
                }
                iVar.write(bArr, 0, i16);
            }
        } catch (Throwable th7) {
            th = th7;
            if (inputStreamC != null) {
                inputStreamC.close();
            }
            throw th;
        }
    }
}
