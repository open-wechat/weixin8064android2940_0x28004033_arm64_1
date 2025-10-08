package q7;

import java.io.File;
import java.io.FileFilter;

/* loaded from: classes8.dex */
public class a implements FileFilter {
    @Override // java.io.FileFilter
    public boolean accept(File file) {
        String name = file.getName();
        if (!name.startsWith("cpu")) {
            return false;
        }
        for (int i16 = 3; i16 < name.length(); i16++) {
            if (!Character.isDigit(name.charAt(i16))) {
                return false;
            }
        }
        return true;
    }
}
