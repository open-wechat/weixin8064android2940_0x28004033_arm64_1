package d05;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.l1;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class z {

    /* renamed from: a */
    public static final z f207384a = new z();

    /* renamed from: b */
    public static final ConcurrentHashMap f207385b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final ConcurrentHashMap f207386c = new ConcurrentHashMap();

    /* renamed from: d */
    public static final Field f207387d;

    static {
        Field declaredField = l1.class.getDeclaredField("a");
        declaredField.setAccessible(true);
        f207387d = declaredField;
    }

    public final v a(AppCompatActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        return new v(activity, new x(activity));
    }

    public final v b(Fragment fragment) {
        kotlin.jvm.internal.o.g(fragment, "fragment");
        return new v(fragment, new w(fragment));
    }
}
