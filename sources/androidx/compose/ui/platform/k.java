package androidx.compose.ui.platform;

import android.content.Context;

/* loaded from: classes11.dex */
public final class k implements i {
    public k(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        Object systemService = context.getSystemService("accessibility");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        }
    }
}
