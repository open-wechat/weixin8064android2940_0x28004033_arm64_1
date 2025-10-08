package ji;

import java.io.File;

/* loaded from: classes11.dex */
public abstract class l {
    public static final void a(File file) {
        if (file.exists()) {
            file.delete();
        }
    }
}
