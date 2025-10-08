package j2;

import android.view.KeyEvent;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public abstract class c {
    public static final long a(KeyEvent key) {
        o.g(key, "$this$key");
        return g.a(key.getKeyCode());
    }

    public static final int b(KeyEvent type) {
        o.g(type, "$this$type");
        int action = type.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }
}
