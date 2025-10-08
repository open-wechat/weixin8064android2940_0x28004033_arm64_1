package wi;

import di5.l;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.c0;

/* loaded from: classes11.dex */
public final class g {

    /* renamed from: a */
    public final int f392167a;

    /* renamed from: b */
    public final di5.a f392168b;

    /* renamed from: c */
    public final l f392169c;

    /* renamed from: d */
    public final oh5.g f392170d;

    public g(int i16, di5.a createObject, l lVar) {
        o.g(createObject, "createObject");
        this.f392167a = i16;
        this.f392168b = createObject;
        this.f392169c = lVar;
        this.f392170d = oh5.h.b(oh5.i.f319903d, f.f392166d);
    }

    public final List a() {
        return (List) this.f392170d.getValue();
    }

    public final Object b() {
        Object objInvoke;
        synchronized (a()) {
            objInvoke = a().isEmpty() ? this.f392168b.invoke() : a().remove(c0.h(a()));
        }
        return objInvoke;
    }
}
