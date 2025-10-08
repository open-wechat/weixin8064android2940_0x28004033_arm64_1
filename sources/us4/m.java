package us4;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.w;
import androidx.lifecycle.y;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: a */
    public static final x0 f375432a = new l();

    public static final x0 a(View view) {
        kotlin.jvm.internal.o.g(view, "<this>");
        if (!(view.getContext() instanceof y)) {
            return f375432a;
        }
        Object context = view.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        androidx.lifecycle.o lifecycle = ((y) context).getLifecycle();
        kotlin.jvm.internal.o.f(lifecycle, "getLifecycle(...)");
        return w.a(lifecycle);
    }

    public static final x0 b(AppCompatActivity appCompatActivity) {
        kotlin.jvm.internal.o.g(appCompatActivity, "<this>");
        androidx.lifecycle.o lifecycle = appCompatActivity.getLifecycle();
        kotlin.jvm.internal.o.f(lifecycle, "getLifecycle(...)");
        return w.a(lifecycle);
    }
}
