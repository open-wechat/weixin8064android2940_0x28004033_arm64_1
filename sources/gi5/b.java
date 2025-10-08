package gi5;

import ki5.v;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public abstract class b implements d {

    /* renamed from: a, reason: collision with root package name */
    public Object f247280a;

    public b(Object obj) {
        this.f247280a = obj;
    }

    @Override // gi5.c
    public Object a(Object obj, v property) {
        o.g(property, "property");
        return this.f247280a;
    }

    public void b(v property, Object obj, Object obj2) {
        o.g(property, "property");
    }

    public boolean c(v property, Object obj, Object obj2) {
        o.g(property, "property");
        return true;
    }

    public void d(Object obj, v property, Object obj2) {
        o.g(property, "property");
        Object obj3 = this.f247280a;
        if (c(property, obj3, obj2)) {
            this.f247280a = obj2;
            b(property, obj3, obj2);
        }
    }

    public String toString() {
        return "ObservableProperty(value=" + this.f247280a + ')';
    }
}
