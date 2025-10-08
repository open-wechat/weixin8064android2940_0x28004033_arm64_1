package k5;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static volatile a f286295d;

    /* renamed from: e, reason: collision with root package name */
    public static final Object f286296e = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final Context f286299c;

    /* renamed from: b, reason: collision with root package name */
    public final Set f286298b = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    public final Map f286297a = new HashMap();

    public a(Context context) {
        this.f286299c = context.getApplicationContext();
    }

    public void a(Bundle bundle) throws ClassNotFoundException {
        Set set;
        String string = this.f286299c.getString(R.string.f45974i2);
        if (bundle != null) {
            try {
                HashSet hashSet = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    set = this.f286298b;
                    if (!zHasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (b.class.isAssignableFrom(cls)) {
                            ((HashSet) set).add(cls);
                        }
                    }
                }
                Iterator it5 = ((HashSet) set).iterator();
                while (it5.hasNext()) {
                    b((Class) it5.next(), hashSet);
                }
            } catch (ClassNotFoundException e16) {
                throw new c(e16);
            }
        }
    }

    public final Object b(Class cls, Set set) {
        if (m5.a.d()) {
            cls.getSimpleName();
        }
        if (set.contains(cls)) {
            throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
        }
        Map map = this.f286297a;
        if (((HashMap) map).containsKey(cls)) {
            return ((HashMap) map).get(cls);
        }
        set.add(cls);
        try {
            b bVar = (b) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            List<Class> listDependencies = bVar.dependencies();
            if (!listDependencies.isEmpty()) {
                for (Class cls2 : listDependencies) {
                    if (!((HashMap) map).containsKey(cls2)) {
                        b(cls2, set);
                    }
                }
            }
            Object objC0 = bVar.c0(this.f286299c);
            set.remove(cls);
            ((HashMap) map).put(cls, objC0);
            return objC0;
        } catch (Throwable th6) {
            throw new c(th6);
        }
    }
}
