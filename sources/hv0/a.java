package hv0;

import android.os.PowerManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.o;
import ql3.f;

/* loaded from: classes6.dex */
public abstract class a {
    public static final boolean a() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            Method method = PowerManager.class.getMethod("isScreenOn", new Class[0]);
            Object systemService = a3.f181960a.getSystemService("power");
            o.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            Object objInvoke = method.invoke((PowerManager) systemService, new Object[0]);
            o.e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            return ((Boolean) objInvoke).booleanValue();
        } catch (Exception e16) {
            f.INSTANCE.idkeyStat(99L, 45L, 1L, false);
            Boolean bool = Boolean.TRUE;
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.SyncService", "reflectScreenOn invoke ERROR use isScreenOn:%s e:%s", bool, c4.c(e16));
            return true;
        }
    }
}
