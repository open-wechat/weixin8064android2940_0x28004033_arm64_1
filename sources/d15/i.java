package d15;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public interface i {
    default void a(Context context, View view, FrameLayout parent, v performer) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(performer, "performer");
        m2.j("ViewFluentPerformer", "onDetachPerformView", null);
    }

    View b(Context context, FrameLayout frameLayout, v vVar);
}
