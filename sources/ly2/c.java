package ly2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes11.dex */
public abstract class c {
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    public static Properties a(File file) {
        ZipFile zipFile;
        InputStream inputStream;
        ZipFile zipFile2 = null;
        if (file != null && file.isFile()) {
            ?? r16 = (file.length() > 0L ? 1 : (file.length() == 0L ? 0 : -1));
            try {
                if (r16 != 0) {
                    try {
                        zipFile = new ZipFile(file);
                    } catch (IOException e16) {
                        e = e16;
                        zipFile = null;
                    } catch (Throwable th6) {
                        th = th6;
                        SharePatchFileUtil.closeZip(zipFile2);
                        throw th;
                    }
                    try {
                        ZipEntry entry = zipFile.getEntry(ShareConstants.PACKAGE_META_FILE);
                        if (entry == null) {
                            SharePatchFileUtil.closeZip(zipFile);
                            return null;
                        }
                        try {
                            inputStream = zipFile.getInputStream(entry);
                        } catch (Throwable th7) {
                            th = th7;
                            inputStream = null;
                        }
                        try {
                            Properties properties = new Properties();
                            properties.load(inputStream);
                            SharePatchFileUtil.closeQuietly(inputStream);
                            SharePatchFileUtil.closeZip(zipFile);
                            return properties;
                        } catch (Throwable th8) {
                            th = th8;
                            SharePatchFileUtil.closeQuietly(inputStream);
                            throw th;
                        }
                    } catch (IOException e17) {
                        e = e17;
                        e.getMessage();
                        SharePatchFileUtil.closeZip(zipFile);
                        return null;
                    }
                }
            } catch (Throwable th9) {
                th = th9;
                zipFile2 = r16;
            }
        }
        return null;
    }

    public static boolean b(String str) {
        if (!x8.K0(str) && str.length() == 10) {
            try {
                int iIntValue = Integer.decode(str).intValue() & 255;
                return iIntValue >= 0 && iIntValue <= 31;
            } catch (Exception e16) {
                m2.n("Tinker.TinkerUtils", e16, "checkAplhVersion failed.", new Object[0]);
            }
        }
        return false;
    }
}
