package xq;

import android.util.Log;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import s.e;

/* loaded from: classes10.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f426190a = new TreeSet();

    /* renamed from: b, reason: collision with root package name */
    public static final List f426191b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public static final Map f426192c = new ConcurrentHashMap(64);

    /* renamed from: d, reason: collision with root package name */
    public static final a f426193d = new a("load-lib-spin");

    /* renamed from: e, reason: collision with root package name */
    public static final Method[] f426194e;

    /* renamed from: f, reason: collision with root package name */
    public static final ThreadLocal f426195f;

    /* renamed from: g, reason: collision with root package name */
    public static final ThreadLocal f426196g;

    static {
        Pattern.compile("lib([^\\s/]+?)\\.so");
        f426194e = new Method[]{null};
        f426195f = new ThreadLocal();
        f426196g = new ThreadLocal();
    }

    public static void a(String str, String str2, ClassLoader classLoader) {
        List list = f426191b;
        synchronized (list) {
            Iterator it = ((ArrayList) list).iterator();
            if (it.hasNext()) {
                e.a(it.next());
                throw null;
            }
        }
    }

    public static void b(int i16, String str, String str2, Object... objArr) {
        ThreadLocal threadLocal = f426195f;
        Boolean bool = (Boolean) threadLocal.get();
        if (bool != null && bool.booleanValue()) {
            if (objArr == null || objArr.length == 0) {
                Log.println(i16, str, str2);
                return;
            } else {
                Log.println(i16, str, String.format(str2, objArr));
                return;
            }
        }
        threadLocal.set(Boolean.TRUE);
        if (i16 == 0) {
            rc.c.d(str, str2, objArr);
        } else if (i16 == 1) {
            rc.c.a(str, str2, objArr);
        } else if (i16 == 2) {
            rc.c.c(str, str2, objArr);
        } else if (i16 == 3) {
            rc.c.e(str, str2, objArr);
        } else if (i16 == 4) {
            rc.c.b(str, str2, objArr);
        }
        threadLocal.set(Boolean.FALSE);
    }
}
