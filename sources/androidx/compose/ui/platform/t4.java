package androidx.compose.ui.platform;

import android.os.Build;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes12.dex */
public final class t4 {
    public t4(kotlin.jvm.internal.i iVar) {
    }

    public final void a(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        try {
            if (!v4.f6456w) {
                v4.f6456w = true;
                if (Build.VERSION.SDK_INT < 28) {
                    v4.f6454u = View.class.getDeclaredMethod("updateDisplayListIfDirty", new Class[0]);
                    v4.f6455v = View.class.getDeclaredField("mRecreateDisplayList");
                } else {
                    v4.f6454u = (Method) Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass()).invoke(View.class, "updateDisplayListIfDirty", new Class[0]);
                    v4.f6455v = (Field) Class.class.getDeclaredMethod("getDeclaredField", String.class).invoke(View.class, "mRecreateDisplayList");
                }
                Method method = v4.f6454u;
                if (method != null) {
                    method.setAccessible(true);
                }
                Field field = v4.f6455v;
                if (field != null) {
                    field.setAccessible(true);
                }
            }
            Field field2 = v4.f6455v;
            if (field2 != null) {
                field2.setBoolean(view, true);
            }
            Method method2 = v4.f6454u;
            if (method2 != null) {
                method2.invoke(view, new Object[0]);
            }
        } catch (Throwable unused) {
            v4.f6457x = true;
        }
    }
}
