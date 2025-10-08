package d05;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.m1;

/* loaded from: classes2.dex */
public final class u {

    /* renamed from: a */
    public static final u f207372a = new u();

    public final b a(Class t16) throws IllegalAccessException, InstantiationException {
        kotlin.jvm.internal.o.g(t16, "t");
        z zVar = z.f207384a;
        Object obj = z.f207386c.get(t16.getName());
        Class cls = obj instanceof Class ? (Class) obj : null;
        if (cls != null) {
            cls.isInterface();
            Object objNewInstance = cls.newInstance();
            kotlin.jvm.internal.o.f(objNewInstance, "newInstance(...)");
            return (b) objNewInstance;
        }
        throw new RuntimeException(this + " never import any instance.");
    }

    public final v b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        z zVar = z.f207384a;
        if (context instanceof AppCompatActivity) {
            return zVar.a((AppCompatActivity) context);
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    public final v c(AppCompatActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        return z.f207384a.a(activity);
    }

    public final v d(Fragment fragment) {
        kotlin.jvm.internal.o.g(fragment, "fragment");
        return z.f207384a.b(fragment);
    }

    public final v e(Class ownerClazz) {
        kotlin.jvm.internal.o.g(ownerClazz, "ownerClazz");
        bv4.m owner = bv4.m.class.isAssignableFrom(ownerClazz) ? bv4.n0.c(ownerClazz) : null;
        if (!(owner instanceof m1)) {
            throw new RuntimeException(owner + ": " + ownerClazz + " cannot create ViewModelProvider failed.");
        }
        z zVar = z.f207384a;
        kotlin.jvm.internal.o.g(owner, "owner");
        if (owner instanceof m1) {
            return new v((m1) owner, new y(owner));
        }
        throw new RuntimeException(owner + ": " + ownerClazz + " cannot create ViewModelProvider failed.");
    }
}
