package androidx.compose.ui.platform;

import android.view.View;

/* loaded from: classes12.dex */
public abstract class u4 {
    public static final long a(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return view.getUniqueDrawingId();
    }
}
