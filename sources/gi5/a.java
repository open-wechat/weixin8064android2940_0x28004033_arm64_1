package gi5;

import ki5.v;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class a implements d {

    /* renamed from: a, reason: collision with root package name */
    public Object f247279a;

    @Override // gi5.c
    public Object a(Object obj, v property) {
        o.g(property, "property");
        Object obj2 = this.f247279a;
        if (obj2 != null) {
            return obj2;
        }
        throw new IllegalStateException("Property " + property.getName() + " should be initialized before get.");
    }

    public String toString() {
        String str;
        StringBuilder sb6 = new StringBuilder("NotNullProperty(");
        if (this.f247279a != null) {
            str = "value=" + this.f247279a;
        } else {
            str = "value not initialized yet";
        }
        sb6.append(str);
        sb6.append(')');
        return sb6.toString();
    }
}
