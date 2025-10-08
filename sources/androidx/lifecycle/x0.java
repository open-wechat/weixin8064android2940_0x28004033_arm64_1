package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes11.dex */
public final class x0 extends g1 {

    /* renamed from: f, reason: collision with root package name */
    public static final Class[] f7335f = {Application.class, v0.class};

    /* renamed from: g, reason: collision with root package name */
    public static final Class[] f7336g = {v0.class};

    /* renamed from: a, reason: collision with root package name */
    public final Application f7337a;

    /* renamed from: b, reason: collision with root package name */
    public final f1 f7338b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f7339c;

    /* renamed from: d, reason: collision with root package name */
    public final o f7340d;

    /* renamed from: e, reason: collision with root package name */
    public final h5.b f7341e;

    public x0(Application application, h5.f fVar, Bundle bundle) {
        f1 f1Var;
        this.f7341e = fVar.getSavedStateRegistry();
        this.f7340d = fVar.getLifecycle();
        this.f7339c = bundle;
        this.f7337a = application;
        if (application != null) {
            if (e1.f7296c == null) {
                e1.f7296c = new e1(application);
            }
            f1Var = e1.f7296c;
        } else {
            if (h1.f7305a == null) {
                h1.f7305a = new h1();
            }
            f1Var = h1.f7305a;
        }
        this.f7338b = f1Var;
    }

    @Override // androidx.lifecycle.f1
    public c1 a(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return b(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.g1
    public c1 b(String str, Class cls) throws SecurityException, IOException {
        v0 v0Var;
        boolean zIsAssignableFrom = a.class.isAssignableFrom(cls);
        Constructor<?> constructor = null;
        Application application = this.f7337a;
        if (!zIsAssignableFrom || application == null) {
            Class[] clsArr = f7336g;
            for (Constructor<?> constructor2 : cls.getConstructors()) {
                if (Arrays.equals(clsArr, constructor2.getParameterTypes())) {
                    constructor = constructor2;
                    break;
                }
            }
        } else {
            Class[] clsArr2 = f7335f;
            for (Constructor<?> constructor22 : cls.getConstructors()) {
                if (Arrays.equals(clsArr2, constructor22.getParameterTypes())) {
                    constructor = constructor22;
                    break;
                }
            }
        }
        if (constructor == null) {
            return this.f7338b.a(cls);
        }
        h5.b bVar = this.f7341e;
        Bundle bundleA = bVar.a(str);
        Class[] clsArr3 = v0.f7330e;
        Bundle bundle = this.f7339c;
        if (bundleA == null && bundle == null) {
            v0Var = new v0();
        } else {
            HashMap map = new HashMap();
            if (bundle != null) {
                for (String str2 : bundle.keySet()) {
                    map.put(str2, bundle.get(str2));
                }
            }
            if (bundleA == null) {
                v0Var = new v0(map);
            } else {
                ArrayList parcelableArrayList = bundleA.getParcelableArrayList("keys");
                ArrayList parcelableArrayList2 = bundleA.getParcelableArrayList("values");
                if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
                    throw new IllegalStateException("Invalid bundle passed as restored state");
                }
                for (int i16 = 0; i16 < parcelableArrayList.size(); i16++) {
                    map.put((String) parcelableArrayList.get(i16), parcelableArrayList2.get(i16));
                }
                v0Var = new v0(map);
            }
        }
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, v0Var);
        if (savedStateHandleController.f7265e) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        savedStateHandleController.f7265e = true;
        o oVar = this.f7340d;
        oVar.a(savedStateHandleController);
        v0 v0Var2 = savedStateHandleController.f7266f;
        bVar.b(savedStateHandleController.f7264d, v0Var2.f7334d);
        SavedStateHandleController.a(bVar, oVar);
        try {
            c1 c1Var = (!zIsAssignableFrom || application == null) ? (c1) constructor.newInstance(v0Var2) : (c1) constructor.newInstance(application, v0Var2);
            c1Var.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", savedStateHandleController);
            return c1Var;
        } catch (IllegalAccessException e16) {
            throw new RuntimeException("Failed to access " + cls, e16);
        } catch (InstantiationException e17) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e17);
        } catch (InvocationTargetException e18) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e18.getCause());
        }
    }
}
