package dn5;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes11.dex */
public class h implements a {
    public final g a(Context context, String[] strArr, String str, f fVar) throws IOException {
        String[] strArr2;
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr3 = applicationInfo.splitSourceDirs;
        int i16 = 0;
        int i17 = 1;
        if (strArr3 == null || strArr3.length == 0) {
            strArr2 = new String[]{applicationInfo.sourceDir};
        } else {
            strArr2 = new String[strArr3.length + 1];
            strArr2[0] = applicationInfo.sourceDir;
            System.arraycopy(strArr3, 0, strArr2, 1, strArr3.length);
        }
        int length = strArr2.length;
        ZipFile zipFile = null;
        int i18 = 0;
        while (i18 < length) {
            String str2 = strArr2[i18];
            int i19 = i16;
            while (true) {
                int i26 = i19 + 1;
                if (i19 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), i17);
                    break;
                } catch (IOException unused) {
                    i19 = i26;
                }
            }
            if (zipFile != null) {
                int i27 = i16;
                while (true) {
                    int i28 = i27 + 1;
                    if (i27 < 5) {
                        int length2 = strArr.length;
                        int i29 = i16;
                        while (i29 < length2) {
                            String str3 = ShareConstants.SO_PATH + File.separatorChar + strArr[i29] + File.separatorChar + str;
                            fVar.d("Looking for %s in APK %s...", str3, str2);
                            ZipEntry entry = zipFile.getEntry(str3);
                            if (entry != null) {
                                return new g(zipFile, entry);
                            }
                            i29++;
                            i16 = 0;
                        }
                        i27 = i28;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i18++;
            i16 = 0;
            i17 = 1;
        }
        return null;
    }

    public final void b(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
