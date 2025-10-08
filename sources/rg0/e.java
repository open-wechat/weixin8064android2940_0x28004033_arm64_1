package rg0;

import java.io.File;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f345485a = new e();

    public static /* synthetic */ boolean b(e eVar, File file, int i16, int i17, int i18, Object obj) {
        if ((i18 & 2) != 0) {
            i16 = 0;
        }
        if ((i18 & 4) != 0) {
            i17 = 0;
        }
        return eVar.a(file, i16, i17);
    }

    public final boolean a(File file, int i16, int i17) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return true;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile() && !file2.getName().equals(".nomedia")) {
                return false;
            }
            if (file2.isDirectory() && (i17 >= i16 || !f345485a.a(file2, i16, i17 + 1))) {
                return false;
            }
        }
        return true;
    }

    public final boolean c(File file) {
        return (b(this, new File(file, "image2"), 3, 0, 4, null) && b(this, new File(file, "video"), 3, 0, 4, null) && b(this, new File(file, "voice2"), 3, 0, 4, null) && b(this, new File(file, "record"), 3, 0, 4, null) && b(this, new File(file, "attachment"), 3, 0, 4, null)) ? false : true;
    }
}
