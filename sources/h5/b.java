package h5;

import android.os.Bundle;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public boolean f259102b;

    /* renamed from: c, reason: collision with root package name */
    public Bundle f259103c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f259104d;

    /* renamed from: e, reason: collision with root package name */
    public a f259105e;

    /* renamed from: a, reason: collision with root package name */
    public final n0.h f259101a = new n0.h();

    /* renamed from: f, reason: collision with root package name */
    public boolean f259106f = true;

    public final Bundle a(String key) {
        o.g(key, "key");
        if (!this.f259104d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
        }
        Bundle bundle = this.f259103c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(key) : null;
        Bundle bundle3 = this.f259103c;
        if (bundle3 != null) {
            bundle3.remove(key);
        }
        Bundle bundle4 = this.f259103c;
        boolean z16 = false;
        if (bundle4 != null && !bundle4.isEmpty()) {
            z16 = true;
        }
        if (!z16) {
            this.f259103c = null;
        }
        return bundle2;
    }

    public final void b(String key, d provider) {
        o.g(key, "key");
        o.g(provider, "provider");
        if (!(((d) this.f259101a.e(key, provider)) == null)) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }

    public final void c(Class clazz) throws NoSuchMethodException, SecurityException {
        o.g(clazz, "clazz");
        if (!this.f259106f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
        }
        a aVar = this.f259105e;
        if (aVar == null) {
            aVar = new a(this);
        }
        this.f259105e = aVar;
        try {
            clazz.getDeclaredConstructor(new Class[0]);
            a aVar2 = this.f259105e;
            if (aVar2 != null) {
                aVar2.f259100a.add(clazz.getName());
            }
        } catch (NoSuchMethodException e16) {
            throw new IllegalArgumentException("Class " + clazz.getSimpleName() + " must have default constructor in order to be automatically recreated", e16);
        }
    }
}
