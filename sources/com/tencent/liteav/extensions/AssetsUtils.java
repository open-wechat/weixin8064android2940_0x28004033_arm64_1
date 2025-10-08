package com.tencent.liteav.extensions;

import android.content.res.AssetManager;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.util.LiteavLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes8.dex */
public class AssetsUtils {
    public static boolean copyAssetFile(String str, String str2) throws IOException {
        AssetManager applicationAssets = ContextUtils.getApplicationAssets();
        try {
            File file = new File(str2);
            if (!file.exists()) {
                file.mkdirs();
            }
            byte[] bArr = new byte[1024];
            InputStream inputStreamOpen = applicationAssets.open(str);
            File file2 = new File(str2 + File.separator + str + ".tmp");
            if (!file2.exists()) {
                file2.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            while (true) {
                int i16 = inputStreamOpen.read(bArr);
                if (i16 == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i16);
            }
            fileOutputStream.flush();
            inputStreamOpen.close();
            fileOutputStream.close();
            if (file2.renameTo(new File(str2 + File.separator + str))) {
                return true;
            }
            file2.delete();
            return false;
        } catch (IOException e16) {
            LiteavLog.i("virtual-background", "copyAssetFile error: " + e16.getMessage());
            return false;
        }
    }

    public static boolean hasAssetFile(String str) throws IOException {
        try {
            InputStream inputStreamOpen = ContextUtils.getApplicationAssets().open(str);
            boolean z16 = inputStreamOpen != null;
            inputStreamOpen.close();
            return z16;
        } catch (IOException e16) {
            LiteavLog.i("virtual-background", "hasAssetFile error: " + e16.getMessage());
            return false;
        }
    }
}
