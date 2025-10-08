package ai5;

import java.io.File;
import java.io.IOException;

/* loaded from: classes6.dex */
public class e extends IOException {
    public e(File file, File file2, String str) {
        kotlin.jvm.internal.o.g(file, "file");
        StringBuilder sb6 = new StringBuilder(file.toString());
        if (file2 != null) {
            sb6.append(" -> " + file2);
        }
        if (str != null) {
            sb6.append(": ".concat(str));
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        super(string);
    }
}
