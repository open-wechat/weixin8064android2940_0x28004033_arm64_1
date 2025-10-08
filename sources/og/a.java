package og;

import ki5.l;
import ki5.v;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f319430a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.a f319431b;

    /* renamed from: c, reason: collision with root package name */
    public final l f319432c;

    public a(di5.a receiver, l backingProperty) {
        o.g(receiver, "receiver");
        o.g(backingProperty, "backingProperty");
        this.f319430a = null;
        this.f319431b = receiver;
        this.f319432c = backingProperty;
    }

    public final Object a(Object obj, v property) {
        o.g(property, "property");
        Object objInvoke = this.f319430a;
        if (objInvoke == null) {
            di5.a aVar = this.f319431b;
            o.d(aVar);
            objInvoke = aVar.invoke();
        }
        return this.f319432c.get(objInvoke);
    }

    public final void b(Object obj, v property, Object obj2) {
        o.g(property, "property");
        Object objInvoke = this.f319430a;
        if (objInvoke == null) {
            di5.a aVar = this.f319431b;
            o.d(aVar);
            objInvoke = aVar.invoke();
        }
        this.f319432c.F(objInvoke, obj2);
    }
}
