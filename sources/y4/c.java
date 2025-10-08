package y4;

import android.view.Choreographer;
import android.view.ViewTreeObserver;
import java.lang.reflect.Field;

/* loaded from: classes11.dex */
public abstract class c implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public static final b f429415d = new b(null);

    /* renamed from: e, reason: collision with root package name */
    public static final Field f429416e;

    static {
        Field declaredField = Choreographer.class.getDeclaredField("mLastFrameTimeNanos");
        kotlin.jvm.internal.o.f(declaredField, "getDeclaredField(...)");
        f429416e = declaredField;
        declaredField.setAccessible(true);
    }
}
