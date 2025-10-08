package v55;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;

/* loaded from: classes6.dex */
public abstract class u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f378979a = {null, null};

    public static String a(Context context) {
        FileInputStream fileInputStream;
        String[] strArr = f378979a;
        if (strArr[0] == null) {
            synchronized (strArr) {
                if (strArr[0] == null) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        String processName = Application.getProcessName();
                        if (!TextUtils.isEmpty(processName)) {
                            strArr[0] = processName;
                            return processName;
                        }
                    }
                    try {
                        Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", new Class[0]);
                        declaredMethod.setAccessible(true);
                        String str = (String) declaredMethod.invoke(null, new Object[0]);
                        if (!TextUtils.isEmpty(str)) {
                            strArr[0] = str;
                            return str;
                        }
                    } catch (Throwable unused) {
                    }
                    try {
                        fileInputStream = new FileInputStream("/proc/self/cmdline");
                    } catch (Throwable unused2) {
                    }
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(256);
                        byte[] bArr = new byte[256];
                        while (true) {
                            int i16 = fileInputStream.read(bArr);
                            if (i16 <= 0) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i16);
                        }
                        String string = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                        if (TextUtils.isEmpty(string)) {
                            fileInputStream.close();
                            throw new IllegalStateException("Fail to get current process name.");
                        }
                        String[] strArr2 = f378979a;
                        String strTrim = string.trim();
                        strArr2[0] = strTrim;
                        fileInputStream.close();
                        return strTrim;
                    } finally {
                    }
                }
            }
        }
        return strArr[0];
    }

    public static String b(Context context) {
        String[] strArr = f378979a;
        if (strArr[1] == null) {
            synchronized (strArr) {
                if (strArr[1] == null) {
                    String strA = a(context);
                    int iIndexOf = strA.indexOf(58);
                    strArr[1] = iIndexOf >= 0 ? strA.substring(iIndexOf) : "";
                }
            }
        }
        return strArr[1];
    }
}
