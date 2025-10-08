package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.m;
import androidx.lifecycle.v;
import androidx.lifecycle.w0;
import androidx.lifecycle.y;
import h5.c;
import h5.f;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0007"}, d2 = {"Landroidx/savedstate/Recreator;", "Landroidx/lifecycle/v;", "Lh5/f;", "owner", "<init>", "(Lh5/f;)V", "h5/a", "savedstate_release"}, k = 1, mv = {1, 6, 0})
/* loaded from: classes11.dex */
public final class Recreator implements v {

    /* renamed from: d, reason: collision with root package name */
    public final f f8004d;

    public Recreator(f owner) {
        o.g(owner, "owner");
        this.f8004d = owner;
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y source, m event) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        o.g(source, "source");
        o.g(event, "event");
        if (event != m.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        source.getLifecycle().c(this);
        f fVar = this.f8004d;
        Bundle bundleA = fVar.getSavedStateRegistry().a("androidx.savedstate.Restarter");
        if (bundleA == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleA.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        for (String str : stringArrayList) {
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str, false, Recreator.class.getClassLoader()).asSubclass(c.class);
                o.f(clsAsSubclass, "{\n                Class.\u2026class.java)\n            }");
                try {
                    Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    try {
                        Object objNewInstance = declaredConstructor.newInstance(new Object[0]);
                        o.f(objNewInstance, "{\n                constr\u2026wInstance()\n            }");
                        ((w0) ((c) objNewInstance)).a(fVar);
                    } catch (Exception e16) {
                        throw new RuntimeException("Failed to instantiate " + str, e16);
                    }
                } catch (NoSuchMethodException e17) {
                    throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e17);
                }
            } catch (ClassNotFoundException e18) {
                throw new RuntimeException("Class " + str + " wasn't found", e18);
            }
        }
    }
}
