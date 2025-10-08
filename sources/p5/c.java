package p5;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public abstract class c {

    /* renamed from: a */
    public final t0.b f324401a;

    /* renamed from: b */
    public final t0.b f324402b;

    /* renamed from: c */
    public final t0.b f324403c;

    public c(t0.b bVar, t0.b bVar2, t0.b bVar3) {
        this.f324401a = bVar;
        this.f324402b = bVar2;
        this.f324403c = bVar3;
    }

    public abstract c a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        t0.b bVar = this.f324403c;
        Class cls2 = (Class) bVar.getOrDefault(name, null);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        bVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException, SecurityException {
        t0.b bVar = this.f324401a;
        Method method = (Method) bVar.getOrDefault(str, null);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, c.class.getClassLoader()).getDeclaredMethod("read", c.class);
        bVar.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        String name = cls.getName();
        t0.b bVar = this.f324402b;
        Method method = (Method) bVar.getOrDefault(name, null);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, c.class);
        bVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i16);

    public int f(int i16, int i17) {
        return !e(i17) ? i16 : ((d) this).f324405e.readInt();
    }

    public Parcelable g(Parcelable parcelable, int i16) {
        if (!e(i16)) {
            return parcelable;
        }
        return ((d) this).f324405e.readParcelable(d.class.getClassLoader());
    }

    public e h() {
        String string = ((d) this).f324405e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (e) c(string).invoke(null, a());
        } catch (ClassNotFoundException e16) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e16);
        } catch (IllegalAccessException e17) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e17);
        } catch (NoSuchMethodException e18) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e18);
        } catch (InvocationTargetException e19) {
            if (e19.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e19.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e19);
        }
    }

    public abstract void i(int i16);

    public void j(int i16, int i17) {
        i(i17);
        ((d) this).f324405e.writeInt(i16);
    }

    public void k(Parcelable parcelable, int i16) {
        i(i16);
        ((d) this).f324405e.writeParcelable(parcelable, 0);
    }

    public void l(e eVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (eVar == null) {
            ((d) this).f324405e.writeString(null);
            return;
        }
        try {
            ((d) this).f324405e.writeString(b(eVar.getClass()).getName());
            c cVarA = a();
            try {
                d(eVar.getClass()).invoke(null, eVar, cVarA);
                d dVar = (d) cVarA;
                int i16 = dVar.f324409i;
                if (i16 >= 0) {
                    int i17 = dVar.f324404d.get(i16);
                    Parcel parcel = dVar.f324405e;
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i17);
                    parcel.writeInt(iDataPosition - i17);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e16) {
                throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e16);
            } catch (IllegalAccessException e17) {
                throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e17);
            } catch (NoSuchMethodException e18) {
                throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e18);
            } catch (InvocationTargetException e19) {
                if (!(e19.getCause() instanceof RuntimeException)) {
                    throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e19);
                }
                throw ((RuntimeException) e19.getCause());
            }
        } catch (ClassNotFoundException e26) {
            throw new RuntimeException(eVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e26);
        }
    }
}
