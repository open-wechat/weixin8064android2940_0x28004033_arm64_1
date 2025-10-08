package b3;

import android.content.Context;
import android.os.Build;

/* loaded from: classes12.dex */
public abstract class m {
    public static final g a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new k(new a(context), new b(Build.VERSION.SDK_INT >= 31 ? context.getResources().getConfiguration().fontWeightAdjustment : 0), null, null, null, 28, null);
    }
}
