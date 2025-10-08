package u3;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.io.File;

/* loaded from: classes10.dex */
public abstract class e {
    public static File a(Context context) {
        return context.getCodeCacheDir();
    }

    public static Drawable b(Context context, int i16) {
        return context.getDrawable(i16);
    }

    public static File c(Context context) {
        return context.getNoBackupFilesDir();
    }
}
