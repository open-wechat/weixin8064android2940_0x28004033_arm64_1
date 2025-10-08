package tc;

import android.text.TextUtils;
import java.io.File;

/* loaded from: classes10.dex */
public abstract class k {
    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            rc.c.e("WxaLiteApp.FileUtil", "deleteFolder fail. path is null.", new Object[0]);
            return false;
        }
        File file = new File(str);
        if (!file.exists()) {
            return true;
        }
        if (file.isFile()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    a(file2.getPath());
                } else {
                    file2.delete();
                }
            }
        }
        file.delete();
        return true;
    }
}
