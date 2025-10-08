package androidx.compose.ui.platform;

import android.view.View;

/* loaded from: classes11.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final k0 f6286a = new k0();

    public final void a(View view, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        view.setFocusable(i16);
        view.setDefaultFocusHighlightEnabled(z16);
    }
}
