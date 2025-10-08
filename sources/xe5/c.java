package xe5;

import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import com.tencent.tinker.loader.shareutil.ShareTinkerInternals;
import com.tencent.tinker.loader.shareutil.ShareTinkerLog;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes11.dex */
public abstract class c {
    public static boolean a(ZipFile zipFile, ZipEntry zipEntry, File file, String str, boolean z16) throws Throwable {
        BufferedInputStream bufferedInputStream;
        BufferedOutputStream bufferedOutputStream;
        int i16 = 0;
        boolean zVerifyDexFileMd5 = false;
        while (i16 < 2 && !zVerifyDexFileMd5) {
            i16++;
            ShareTinkerLog.i("Tinker.BasePatchInternal", "try Extracting " + file.getPath(), new Object[0]);
            BufferedOutputStream bufferedOutputStream2 = null;
            try {
                if (file.exists()) {
                    file.delete();
                }
                bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(zipEntry));
                try {
                    bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                bufferedInputStream = null;
            }
            try {
                if (ShareTinkerInternals.isNewerOrEqualThanVersion(33, true)) {
                    file.setReadOnly();
                }
                byte[] bArr = new byte[4096];
                while (true) {
                    int i17 = bufferedInputStream.read(bArr);
                    if (i17 <= 0) {
                        break;
                    }
                    bufferedOutputStream.write(bArr, 0, i17);
                }
                se5.a.a(bufferedOutputStream);
                se5.a.a(bufferedInputStream);
                zVerifyDexFileMd5 = str != null ? z16 ? SharePatchFileUtil.verifyDexFileMd5(file, str) : SharePatchFileUtil.verifyFileMd5(file, str) : true;
                ShareTinkerLog.i("Tinker.BasePatchInternal", "isExtractionSuccessful: %b", Boolean.valueOf(zVerifyDexFileMd5));
                if (!zVerifyDexFileMd5 && (!file.delete() || file.exists())) {
                    ShareTinkerLog.e("Tinker.BasePatchInternal", "Failed to delete corrupted dex " + file.getPath(), new Object[0]);
                }
            } catch (Throwable th8) {
                th = th8;
                bufferedOutputStream2 = bufferedOutputStream;
                se5.a.a(bufferedOutputStream2);
                se5.a.a(bufferedInputStream);
                throw th;
            }
        }
        return zVerifyDexFileMd5;
    }

    public static int b(int i16) {
        if (i16 == 3) {
            return -3;
        }
        if (i16 == 5) {
            return -4;
        }
        return i16 == 6 ? -8 : 0;
    }
}
