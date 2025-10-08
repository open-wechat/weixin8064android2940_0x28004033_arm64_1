package bf5;

import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/* loaded from: classes11.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public String f15072a;

    /* renamed from: b, reason: collision with root package name */
    public String f15073b;

    public b(String str, String str2) {
        this.f15072a = str;
        this.f15073b = str2;
    }

    public static b a(File file) throws Throwable {
        String property;
        InputStream fileInputStream;
        Properties properties = new Properties();
        String property2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    properties.load(fileInputStream);
                    property = properties.getProperty("md5");
                    try {
                        property2 = properties.getProperty("times");
                    } catch (IOException e16) {
                        e = e16;
                        ShareTinkerLog.e("Tinker.UpgradePatchRetry", "fail to readRetryProperty:" + e, new Object[0]);
                        se5.a.a(fileInputStream);
                        return new b(property, property2);
                    }
                } catch (IOException e17) {
                    e = e17;
                    property = null;
                }
            } catch (IOException e18) {
                e = e18;
                property = null;
                fileInputStream = null;
            } catch (Throwable th6) {
                th = th6;
                se5.a.a(property2);
                throw th;
            }
            se5.a.a(fileInputStream);
            return new b(property, property2);
        } catch (Throwable th7) {
            th = th7;
            property2 = fileInputStream;
            se5.a.a(property2);
            throw th;
        }
    }

    public static void b(File file, b bVar) throws Throwable {
        if (bVar == null) {
            return;
        }
        File parentFile = file.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        Properties properties = new Properties();
        properties.put("md5", bVar.f15072a);
        properties.put("times", bVar.f15073b);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                try {
                    properties.store(fileOutputStream2, (String) null);
                    se5.a.a(fileOutputStream2);
                } catch (Exception e16) {
                    e = e16;
                    fileOutputStream = fileOutputStream2;
                    ShareTinkerLog.printErrStackTrace("Tinker.UpgradePatchRetry", e, "retry write property fail", new Object[0]);
                    se5.a.a(fileOutputStream);
                } catch (Throwable th6) {
                    th = th6;
                    fileOutputStream = fileOutputStream2;
                    se5.a.a(fileOutputStream);
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Exception e17) {
            e = e17;
        }
    }
}
