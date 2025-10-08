package l7;

import java.io.File;

/* loaded from: classes10.dex */
public abstract class v {
    public static boolean a(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return true;
        }
        if (file.isFile()) {
            return file.delete();
        }
        String[] list = file.list();
        if (list != null) {
            for (String str2 : list) {
                a(str + File.separator + str2);
            }
        }
        return file.delete();
    }
}
