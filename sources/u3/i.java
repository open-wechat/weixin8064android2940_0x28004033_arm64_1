package u3;

import android.content.Context;
import java.util.concurrent.Executor;

/* loaded from: classes12.dex */
public abstract class i {
    public static Executor a(Context context) {
        return context.getMainExecutor();
    }
}
