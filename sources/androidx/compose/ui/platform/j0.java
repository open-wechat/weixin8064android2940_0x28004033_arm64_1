package androidx.compose.ui.platform;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;

/* loaded from: classes12.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public static final j0 f6279a = new j0();

    public final void a(View view, l2.p pVar) {
        PointerIcon systemIcon;
        kotlin.jvm.internal.o.g(view, "view");
        if (pVar instanceof l2.a) {
            Context context = view.getContext();
            ((l2.a) pVar).getClass();
            systemIcon = PointerIcon.getSystemIcon(context, 0);
        } else {
            systemIcon = PointerIcon.getSystemIcon(view.getContext(), 1000);
        }
        if (kotlin.jvm.internal.o.b(view.getPointerIcon(), systemIcon)) {
            return;
        }
        view.setPointerIcon(systemIcon);
    }
}
