package to2;

import android.app.Application;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final d0 f366182a = new d0();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f366183b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final Map f366184c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final Object f366185d;

    /* renamed from: e, reason: collision with root package name */
    public static final String f366186e;

    static {
        Context applicationContext = a3.f181960a.getApplicationContext();
        kotlin.jvm.internal.o.e(applicationContext, "null cannot be cast to non-null type android.app.Application");
        Application application = (Application) applicationContext;
        if (androidx.lifecycle.e1.f7296c == null) {
            androidx.lifecycle.e1.f7296c = new androidx.lifecycle.e1(application);
        }
        kotlin.jvm.internal.o.f(androidx.lifecycle.e1.f7296c, "getInstance(...)");
        f366185d = new Object();
        f366186e = "FinderGlobalVMStore";
    }

    public final androidx.lifecycle.c1 a(String key, Class modelClass, androidx.lifecycle.f1 f1Var) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        synchronized (f366185d) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) f366183b;
            Object l1Var = linkedHashMap.get(key);
            if (l1Var == null) {
                l1Var = new androidx.lifecycle.l1();
                linkedHashMap.put(key, l1Var);
            }
            androidx.lifecycle.l1 l1Var2 = (androidx.lifecycle.l1) l1Var;
            String str = modelClass.getCanonicalName() + '_' + key;
            if (f1Var == null) {
                f1Var = (androidx.lifecycle.f1) ((LinkedHashMap) f366184c).get(str);
            }
            if (f1Var == null) {
                com.tencent.mm.sdk.platformtools.m2.j(f366186e, "getViewModel is defaultFactory combinedKey:" + str, null);
                return null;
            }
            com.tencent.mm.sdk.platformtools.m2.j(f366186e, "getViewModel combinedKey:" + str, null);
            return new androidx.lifecycle.j1(l1Var2, f1Var).b(str, modelClass);
        }
    }
}
