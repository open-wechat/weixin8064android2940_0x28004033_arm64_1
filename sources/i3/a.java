package i3;

import android.content.Context;

/* loaded from: classes12.dex */
public abstract class a {
    public static final f a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new g(context.getResources().getDisplayMetrics().density, context.getResources().getConfiguration().fontScale);
    }
}
