package fy2;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import yj.g;

/* loaded from: classes9.dex */
public abstract class e {
    public static int a(String str, String str2, String str3, String str4) {
        int i16;
        yj.b bVarB;
        yj.a aVar;
        if (str != null && str2 != null && str3 != null) {
            try {
                File file = new File(str);
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
                File file2 = new File(str3);
                w6.v(w6.s(str3));
                File file3 = new File(str2);
                if (!file.exists() || !file3.exists()) {
                    m2.e("MicroMsg.Tinker.MergeBsDiffApk", "MicroMsg.MergePatchApk: file not found in merge(): oldFile.exists()=%s , newFile.exists()=%s , patch.exists()=%s ", Boolean.valueOf(file.exists()), Boolean.valueOf(file2.exists()), Boolean.valueOf(file3.exists()));
                    randomAccessFile.close();
                    return -1;
                }
                if (a3.f181960a.getApplicationInfo().targetSdkVersion > 29 || (bVarB = yj.b.b(str)) == null || (aVar = bVarB.f437124a) == null) {
                    i16 = 0;
                } else {
                    i16 = aVar.f437123a + 8;
                    m2.j("MicroMsg.Tinker.MergeBsDiffApk", "MicroMsg.MergePatchApk:extLen = %d", Integer.valueOf(i16));
                }
                if ((i16 != 0 ? g.b(randomAccessFile, file2, file3, i16) : ne5.a.a(randomAccessFile, file2, file3, 0)) != 1) {
                    m2.j("MicroMsg.Tinker.MergeBsDiffApk", "MicroMsg.MergePatchApk:merge failed in patchLessMemory()", null);
                    randomAccessFile.close();
                    return -1;
                }
                randomAccessFile.close();
                if (str4.equalsIgnoreCase(w6.q(str3))) {
                    return 0;
                }
                m2.j("MicroMsg.Tinker.MergeBsDiffApk", "newApkMd5:%s file md5:%s", str4, w6.q(str3));
                return -2;
            } catch (Exception e16) {
                m2.n("MicroMsg.Tinker.MergeBsDiffApk", e16, "merge apk failed.", new Object[0]);
            }
        }
        return -1;
    }

    public static int b(String str, String str2, String str3, String str4) throws IOException {
        int i16;
        yj.b bVarB;
        yj.a aVar;
        if (str == null || str2 == null || str3 == null) {
            return -5;
        }
        try {
            File file = new File(str);
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            File file2 = new File(str3);
            w6.v(w6.s(str3));
            File file3 = new File(str2);
            if (!file.exists() || !file3.exists()) {
                m2.e("MicroMsg.Tinker.MergeBsDiffApk", "MicroMsg.MergePatchApk: file not found in merge(): oldFile.exists()=%s , newFile.exists()=%s , patch.exists()=%s ", Boolean.valueOf(file.exists()), Boolean.valueOf(file2.exists()), Boolean.valueOf(file3.exists()));
                randomAccessFile.close();
                return -1;
            }
            if (a3.f181960a.getApplicationInfo().targetSdkVersion > 29 || (bVarB = yj.b.b(str)) == null || (aVar = bVarB.f437124a) == null) {
                i16 = 0;
            } else {
                i16 = aVar.f437123a + 8;
                m2.j("MicroMsg.Tinker.MergeBsDiffApk", "MicroMsg.MergePatchApk:extLen = %d", Integer.valueOf(i16));
            }
            if ((i16 != 0 ? g.b(randomAccessFile, file2, file3, i16) : ne5.a.a(randomAccessFile, file2, file3, 0)) != 1) {
                m2.j("MicroMsg.Tinker.MergeBsDiffApk", "MicroMsg.MergePatchApk:merge failed in patchLessMemory()", null);
                randomAccessFile.close();
                return -2;
            }
            randomAccessFile.close();
            if (str4.equalsIgnoreCase(w6.q(str3))) {
                return 0;
            }
            m2.j("MicroMsg.Tinker.MergeBsDiffApk", "newApkMd5:%s file md5:%s", str4, w6.q(str3));
            return -3;
        } catch (Exception e16) {
            m2.n("MicroMsg.Tinker.MergeBsDiffApk", e16, "merge apk failed.", new Object[0]);
            return -4;
        }
    }
}
