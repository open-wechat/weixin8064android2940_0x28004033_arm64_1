package rc5;

import java.io.File;
import java.io.FileInputStream;

/* loaded from: classes11.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static Boolean f344360a;

    /* renamed from: b, reason: collision with root package name */
    public static final Object f344361b = new Object();

    public static boolean a() {
        boolean zBooleanValue;
        Throwable th6;
        FileInputStream fileInputStream;
        synchronized (f344361b) {
            if (f344360a == null) {
                Boolean boolValueOf = null;
                if (new File("/sys/fs/selinux/enforce").exists()) {
                    try {
                        fileInputStream = new FileInputStream("/sys/fs/selinux/enforce");
                        try {
                            boolValueOf = Boolean.valueOf(fileInputStream.read() == 49);
                        } catch (Exception unused) {
                        } catch (Throwable th7) {
                            th6 = th7;
                            b.a(fileInputStream);
                            throw th6;
                        }
                    } catch (Exception unused2) {
                        fileInputStream = null;
                    } catch (Throwable th8) {
                        th6 = th8;
                        fileInputStream = null;
                    }
                    b.a(fileInputStream);
                }
                if (boolValueOf == null) {
                    boolValueOf = Boolean.FALSE;
                }
                f344360a = boolValueOf;
            }
            zBooleanValue = f344360a.booleanValue();
        }
        return zBooleanValue;
    }
}
