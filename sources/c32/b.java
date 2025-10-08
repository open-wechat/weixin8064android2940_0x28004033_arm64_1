package c32;

import ah0.v;
import android.app.Activity;
import android.os.Build;
import android.view.ViewParent;
import android.view.Window;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import tb2.e;
import vh0.p;
import wk5.i0;
import wq4.jp1;
import x52.nl;
import zd2.x0;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f19368a = new b();

    public static final void a(b bVar, Activity activity) {
        Field field;
        bVar.getClass();
        if (activity.getWindow() == null) {
            return;
        }
        ViewParent parent = activity.getWindow().getDecorView().getParent();
        if (parent != null) {
            HashMap map = c.f19369a;
            try {
                HashMap map2 = c.f19369a;
                String strConcat = parent.getClass().getName().concat("_mAdded");
                Object obj = map2.get(strConcat);
                if (obj == null) {
                    try {
                        Field declaredField = parent.getClass().getDeclaredField("mAdded");
                        declaredField.setAccessible(true);
                        obj = declaredField;
                    } catch (Exception unused) {
                        obj = null;
                    }
                    map2.put(strConcat, obj);
                }
                field = (Field) obj;
            } catch (Exception unused2) {
            }
            Object obj2 = field != null ? field.get(parent) : null;
            if (o.b(obj2 instanceof Boolean ? (Boolean) obj2 : null, Boolean.TRUE)) {
                m2.j("PhoneWindowLeakFixed", "fixPhoneWindowMemoryLeak, viewRootImpl is added, ignore", null);
                return;
            }
        }
        bVar.c(activity, "mContext");
        bVar.c(activity, "mOnWindowDismissedCallback");
        m2.j("PhoneWindowLeakFixed", "fixPhoneWindowMemoryLeak complete, " + activity + ", " + parent, null);
    }

    public final void b(Activity activity) {
        p pVar;
        jp1 jp1Var;
        e eVar = e.f363001m;
        long j16 = (eVar == null || (jp1Var = ((x0) eVar.a(x0.class)).f444317q) == null) ? 0L : jp1Var.getLong(0);
        if (((Number) nl.f420497l6.p()).intValue() == 1) {
            ni0.b bVarC = ni0.b.T1.c(j16);
            if ((bVarC == null || (pVar = bVarC.D) == null || !pVar.f()) ? false : true) {
                return;
            }
            String str = Build.MANUFACTURER;
            boolean z16 = i0.n("xiaomi", str, true) || i0.n("huawei", str, true) || i0.n("redmi", str, true) || i0.n("samsung", str, true);
            if (!z16 || activity == null) {
                return;
            }
            v.T(30000L, new a(new WeakReference(activity), z16, j16));
        }
    }

    public final void c(Activity activity, String fieldName) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Field field;
        try {
            Window window = activity.getWindow();
            if (window == null) {
                return;
            }
            HashMap map = c.f19369a;
            o.g(fieldName, "fieldName");
            HashMap map2 = c.f19369a;
            String strConcat = "android.view.Window_".concat(fieldName);
            Object obj = map2.get(strConcat);
            Object obj2 = obj;
            if (obj == null) {
                try {
                    Field declaredField = Class.forName("android.view.Window").getDeclaredField(fieldName);
                    declaredField.setAccessible(true);
                    field = declaredField;
                } catch (Exception unused) {
                    field = null;
                }
                map2.put(strConcat, field);
                obj2 = field;
            }
            Field field2 = (Field) obj2;
            if ((field2 != null ? field2.get(window) : null) != activity || field2 == null) {
                return;
            }
            field2.set(window, null);
        } catch (Exception e16) {
            m2.e("PhoneWindowLeakFixed_" + fieldName, "reset window field fail, " + e16, null);
        }
    }
}
