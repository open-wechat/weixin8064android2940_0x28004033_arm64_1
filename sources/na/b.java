package na;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import s.e;
import t0.n;
import u3.g;
import u3.j;

/* loaded from: classes11.dex */
public class b {

    /* renamed from: h */
    public static final List f309467h = Arrays.asList("com.google.firebase.auth.FirebaseAuth", "com.google.firebase.iid.FirebaseInstanceId");

    /* renamed from: i */
    public static final List f309468i = Collections.singletonList("com.google.firebase.crash.FirebaseCrash");

    /* renamed from: j */
    public static final List f309469j = Arrays.asList("com.google.android.gms.measurement.AppMeasurement");

    /* renamed from: k */
    public static final List f309470k = Arrays.asList(new String[0]);

    /* renamed from: l */
    public static final Set f309471l = Collections.emptySet();

    /* renamed from: m */
    public static final Object f309472m = new Object();

    /* renamed from: n */
    public static final Map f309473n = new t0.b();

    /* renamed from: a */
    public final Context f309474a;

    /* renamed from: b */
    public final String f309475b;

    /* renamed from: c */
    public final c f309476c;

    /* renamed from: d */
    public final ra.d f309477d;

    /* renamed from: e */
    public final AtomicBoolean f309478e = new AtomicBoolean(false);

    /* renamed from: f */
    public final AtomicBoolean f309479f = new AtomicBoolean();

    /* renamed from: g */
    public final List f309480g;

    public b(Context context, String str, c cVar) throws ClassNotFoundException {
        List<String> listEmptyList;
        ServiceInfo serviceInfo;
        new CopyOnWriteArrayList();
        this.f309480g = new CopyOnWriteArrayList();
        new CopyOnWriteArrayList();
        Context context2 = (Context) Preconditions.checkNotNull(context);
        this.f309474a = context2;
        this.f309475b = Preconditions.checkNotEmpty(str);
        this.f309476c = (c) Preconditions.checkNotNull(cVar);
        Bundle bundle = null;
        try {
            PackageManager packageManager = context2.getPackageManager();
            if (packageManager != null && (serviceInfo = packageManager.getServiceInfo(new ComponentName(context2, (Class<?>) ComponentDiscoveryService.class), 128)) != null) {
                bundle = serviceInfo.metaData;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (bundle == null) {
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (String str2 : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str2)) && str2.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str2.substring(31));
                }
            }
            listEmptyList = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (String str3 : listEmptyList) {
            try {
                Class<?> cls = Class.forName(str3);
                if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                    arrayList2.add((ComponentRegistrar) cls.newInstance());
                } else {
                    String.format("Class %s is not an instance of %s", str3, "com.google.firebase.components.ComponentRegistrar");
                }
            } catch (ClassNotFoundException unused2) {
                String.format("Class %s is not an found.", str3);
            } catch (IllegalAccessException unused3) {
                String.format("Could not instantiate %s.", str3);
            } catch (InstantiationException unused4) {
                String.format("Could not instantiate %s.", str3);
            }
        }
        this.f309477d = new ra.d(arrayList2, Component.of(Context.class, this.f309474a), Component.of(b.class, this), Component.of(c.class, this.f309476c));
    }

    public static b a() {
        b bVar;
        synchronized (f309472m) {
            bVar = (b) ((n) f309473n).getOrDefault("[DEFAULT]", null);
            if (bVar == null) {
                String myProcessName = ProcessUtils.getMyProcessName();
                StringBuilder sb6 = new StringBuilder(String.valueOf(myProcessName).length() + 116);
                sb6.append("Default FirebaseApp is not initialized in this process ");
                sb6.append(myProcessName);
                sb6.append(". Make sure to call FirebaseApp.initializeApp(Context) first.");
                throw new IllegalStateException(sb6.toString());
            }
        }
        return bVar;
    }

    public static b b(Context context) {
        synchronized (f309472m) {
            if (((n) f309473n).containsKey("[DEFAULT]")) {
                return a();
            }
            c cVarA = c.a(context);
            if (cVarA == null) {
                return null;
            }
            return c(context, cVarA);
        }
    }

    public static b c(Context context, c cVar) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        b bVar;
        AtomicReference atomicReference = ta.a.f362756a;
        ta.a aVar = new ta.a(context);
        while (!atomicReference.compareAndSet(null, aVar) && atomicReference.get() == null) {
        }
        if (PlatformVersion.isAtLeastIceCreamSandwich() && (context.getApplicationContext() instanceof Application)) {
            BackgroundDetector.initialize((Application) context.getApplicationContext());
            BackgroundDetector.getInstance().addListener(new d());
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f309472m) {
            Object obj = f309473n;
            boolean z16 = !((n) obj).containsKey("[DEFAULT]");
            StringBuilder sb6 = new StringBuilder("[DEFAULT]".length() + 33);
            sb6.append("FirebaseApp name ");
            sb6.append("[DEFAULT]");
            sb6.append(" already exists!");
            Preconditions.checkState(z16, sb6.toString());
            Preconditions.checkNotNull(context, "Application context cannot be null.");
            bVar = new b(context, "[DEFAULT]", cVar);
            ((n) obj).put("[DEFAULT]", bVar);
        }
        AtomicReference atomicReference2 = ta.a.f362756a;
        bVar.f();
        return bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void e(Class cls, Object obj, Iterable iterable, boolean z16) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (z16) {
                try {
                } catch (ClassNotFoundException unused) {
                    if (f309471l.contains(str)) {
                        throw new IllegalStateException(String.valueOf(str).concat(" is missing, but is required. Check if it has been removed by Proguard."));
                    }
                    String.valueOf(str).concat(" is not linked. Skipping initialization.");
                } catch (IllegalAccessException e16) {
                    String strValueOf = String.valueOf(str);
                    Log.wtf("FirebaseApp", strValueOf.length() != 0 ? "Failed to initialize ".concat(strValueOf) : new String("Failed to initialize "), e16);
                } catch (NoSuchMethodException unused2) {
                    throw new IllegalStateException(String.valueOf(str).concat("#getInstance has been removed by Proguard. Add keep rule to prevent it."));
                } catch (InvocationTargetException e17) {
                    Log.wtf("FirebaseApp", "Firebase API initialization failure.", e17);
                }
                if (f309470k.contains(str)) {
                }
            }
            Method method = Class.forName(str).getMethod("getInstance", cls);
            int modifiers = method.getModifiers();
            if (Modifier.isPublic(modifiers) && Modifier.isStatic(modifiers)) {
                method.invoke(null, obj);
            }
        }
    }

    public static void onBackgroundStateChanged(boolean z16) {
        synchronized (f309472m) {
            ArrayList arrayList = new ArrayList(((t0.b) f309473n).values());
            int size = arrayList.size();
            int i16 = 0;
            while (i16 < size) {
                Object obj = arrayList.get(i16);
                i16++;
                b bVar = (b) obj;
                if (bVar.f309478e.get()) {
                    Iterator it = ((CopyOnWriteArrayList) bVar.f309480g).iterator();
                    if (it.hasNext()) {
                        e.a(it.next());
                        throw null;
                    }
                }
            }
        }
    }

    public final void d() {
        Preconditions.checkState(!this.f309479f.get(), "FirebaseApp was deleted");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        bVar.d();
        return this.f309475b.equals(bVar.f309475b);
    }

    public final void f() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Object obj = j.f369215a;
        Context context = this.f309474a;
        boolean zC = g.c(context);
        boolean z16 = true;
        if (zC) {
            AtomicReference atomicReference = a.f309465b;
            if (atomicReference.get() == null) {
                a aVar = new a(context);
                while (true) {
                    if (!atomicReference.compareAndSet(null, aVar)) {
                        if (atomicReference.get() != null) {
                            z16 = false;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                if (z16) {
                    context.registerReceiver(aVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        } else {
            boolean zIsDefaultApp = isDefaultApp();
            ra.d dVar = this.f309477d;
            for (Component component : dVar.f343664a) {
                int i16 = component.f26274c;
                if (!(i16 == 1)) {
                    if (!(i16 == 2) || !zIsDefaultApp) {
                    }
                }
                ra.a.get(dVar, (Class) component.f26272a.iterator().next());
            }
        }
        e(b.class, this, f309467h, zC);
        if (isDefaultApp()) {
            e(b.class, this, f309468i, zC);
            e(Context.class, context, f309469j, zC);
        }
    }

    public <T> T get(Class<T> cls) {
        d();
        ra.d dVar = this.f309477d;
        dVar.getClass();
        return (T) ra.a.get(dVar, cls);
    }

    public int hashCode() {
        return this.f309475b.hashCode();
    }

    public boolean isDefaultApp() {
        d();
        return "[DEFAULT]".equals(this.f309475b);
    }

    public String toString() {
        return Objects.toStringHelper(this).add(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, this.f309475b).add("options", this.f309476c).toString();
    }
}
