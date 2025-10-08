package vm5;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

/* loaded from: classes11.dex */
public class j implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public Object f384694d;

    /* renamed from: e, reason: collision with root package name */
    public final Class f384695e;

    /* renamed from: f, reason: collision with root package name */
    public final Iterator f384696f;

    public j(Class cls) {
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        this.f384695e = cls;
        this.f384696f = ServiceLoader.load(cls, systemClassLoader).iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        Iterator it = this.f384696f;
        while (this.f384694d == null) {
            try {
            } catch (ServiceConfigurationError e16) {
                if (!(e16.getCause() instanceof SecurityException)) {
                    throw e16;
                }
            }
            if (!it.hasNext()) {
                return false;
            }
            this.f384694d = it.next();
        }
        return true;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more elements for service ".concat(this.f384695e.getName()));
        }
        Object obj = this.f384694d;
        this.f384694d = null;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("service=".concat(this.f384695e.getName()));
    }
}
