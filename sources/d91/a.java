package d91;

import di5.l;
import gi5.d;
import ki5.v;
import kotlin.jvm.internal.o;
import oh5.e0;

/* loaded from: classes8.dex */
public final class a implements d {

    /* renamed from: a, reason: collision with root package name */
    public final String f209185a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f209186b;

    /* renamed from: c, reason: collision with root package name */
    public final l f209187c;

    /* renamed from: d, reason: collision with root package name */
    public Object f209188d;

    public a(String name, boolean z16, l setter) {
        o.g(name, "name");
        o.g(setter, "setter");
        this.f209185a = name;
        this.f209186b = z16;
        this.f209187c = setter;
    }

    @Override // gi5.c
    public Object a(Object obj, v property) {
        Object obj2;
        o.g(property, "property");
        synchronized (this) {
            obj2 = this.f209188d;
            if (obj2 == null) {
                throw new e0("'" + this.f209185a + "' is not initialized yet");
            }
        }
        return obj2;
    }
}
