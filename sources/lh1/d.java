package lh1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import kh1.i;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class d implements i {

    /* renamed from: a, reason: collision with root package name */
    public final String f298099a;

    public d(String absolutePath) {
        o.g(absolutePath, "absolutePath");
        this.f298099a = absolutePath;
    }

    @Override // kh1.i
    public String a(String str) {
        return ((str == null || str.length() == 0) || o.b(str, "Direct")) ? "Direct" : str;
    }

    @Override // kh1.i
    public boolean b(String baseDirPath, String fileName) {
        o.g(baseDirPath, "baseDirPath");
        o.g(fileName, "fileName");
        try {
            kh1.a aVar = kh1.a.f289460a;
            return w6.k(aVar.b(this.f298099a, aVar.b(baseDirPath, fileName)));
        } catch (FileNotFoundException e16) {
            m2.s("DirectDiskDeviceDelegate", "openInputStream: %s", e16.toString());
            return false;
        } catch (SecurityException e17) {
            m2.s("DirectDiskDeviceDelegate", "openInputStream: %s", e17.toString());
            return false;
        }
    }

    @Override // kh1.i
    public InputStream c(String baseDirPath, String fileName) throws InterruptedException {
        String strB;
        o.g(baseDirPath, "baseDirPath");
        o.g(fileName, "fileName");
        for (int i16 = 1; i16 < 4; i16++) {
            try {
                kh1.a aVar = kh1.a.f289460a;
                strB = aVar.b(this.f298099a, aVar.b(baseDirPath, fileName));
            } catch (FileNotFoundException e16) {
                m2.s("DirectDiskDeviceDelegate", "openInputStream: %s", e16.toString());
            } catch (SecurityException e17) {
                m2.s("DirectDiskDeviceDelegate", "openInputStream: %s", e17.toString());
            }
            if (w6.k(strB)) {
                return new FileInputStream(strB);
            }
            m2.j("DirectDiskDeviceDelegate", "[openInputStream] Path=" + strB + " is not exist, tryCount=" + i16, null);
            try {
                Thread.sleep(100L);
            } catch (InterruptedException unused) {
            }
        }
        return null;
    }

    @Override // kh1.i
    public OutputStream d(String baseDirPath, String fileName) throws InterruptedException {
        String strB;
        String strB2;
        o.g(baseDirPath, "baseDirPath");
        o.g(fileName, "fileName");
        for (int i16 = 1; i16 < 4; i16++) {
            try {
                kh1.a aVar = kh1.a.f289460a;
                strB = aVar.b(this.f298099a, baseDirPath);
                strB2 = aVar.b(strB, fileName);
            } catch (FileNotFoundException e16) {
                m2.s("DirectDiskDeviceDelegate", "openOutputStream: " + e16 + ", tryCount=" + i16, null);
            } catch (SecurityException e17) {
                m2.s("DirectDiskDeviceDelegate", "openOutputStream: " + e17 + ", tryCount=" + i16, null);
            }
            if (w6.k(strB) || w6.v(strB)) {
                return new FileOutputStream(strB2);
            }
            m2.j("DirectDiskDeviceDelegate", "[openOutputStream] Path=" + strB + " is not exist and can't create, tryCount=" + i16, null);
            try {
                Thread.sleep(100L);
            } catch (InterruptedException unused) {
            }
        }
        return null;
    }
}
