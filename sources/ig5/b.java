package ig5;

import android.os.SystemClock;
import com.tencent.mapsdk.internal.rv;
import gg5.v;
import gg5.w3;
import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes6.dex */
public abstract class b {
    public static boolean a(String str, String str2) throws Throwable {
        w3.f("XWebDecompressor", "decompressDownloadZip, zipFile:" + str + ", destDir:" + str2);
        long jUptimeMillis = SystemClock.uptimeMillis();
        ZipFile zipFile = null;
        try {
            try {
                ZipFile zipFile2 = new ZipFile(str);
                try {
                    Enumeration<? extends ZipEntry> enumerationEntries = zipFile2.entries();
                    while (enumerationEntries.hasMoreElements()) {
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        String strEncode = URLEncoder.encode(zipEntryNextElement.getName(), rv.f32703b);
                        if (!strEncode.contains("../") && !strEncode.contains("..\\") && !zipEntryNextElement.isDirectory()) {
                            File file = new File(str2, strEncode);
                            if (file.exists()) {
                                file.delete();
                            } else {
                                File parentFile = file.getParentFile();
                                if (!parentFile.exists()) {
                                    parentFile.mkdirs();
                                }
                            }
                            v.f(zipFile2.getInputStream(zipEntryNextElement), file);
                            w3.f("XWebDecompressor", "decompress " + strEncode + " to " + file.getAbsolutePath());
                        }
                    }
                    v.l(zipFile2);
                    System.gc();
                    w3.f("XWebDecompressor", "decompressDownloadZip, costTime:" + (SystemClock.uptimeMillis() - jUptimeMillis) + " ms");
                    return true;
                } catch (IOException e16) {
                    e = e16;
                    zipFile = zipFile2;
                    w3.d("XWebDecompressor", "decompressDownloadZip, error", e);
                    v.l(zipFile);
                    return false;
                } catch (Throwable th6) {
                    th = th6;
                    zipFile = zipFile2;
                    v.l(zipFile);
                    throw th;
                }
            } catch (IOException e17) {
                e = e17;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }
}
