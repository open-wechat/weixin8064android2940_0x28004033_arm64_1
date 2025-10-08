package r75;

import java.util.HashMap;

/* loaded from: classes11.dex */
public abstract class i implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public HashMap f343040a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f343041b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f343042c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final h f343043d = new h(this);

    @Override // r75.f0
    public d0 a() {
        return q1.f343074a;
    }

    @Override // r75.f0
    public z b() {
        return e1.f343024a;
    }

    @Override // r75.f0
    public g0 c() {
        return i1.f343044a;
    }

    @Override // r75.f0
    public y d() {
        return this.f343043d;
    }

    @Override // r75.f0
    public e0 e(int i16) {
        e0 e0VarF = f(i16);
        if (e0VarF != null) {
            return (e0) e0VarF.getClass().newInstance();
        }
        return null;
    }

    @Override // r75.f0
    public e0 f(int i16) {
        HashMap map = this.f343040a;
        if (map != null) {
            return (e0) map.get(Integer.valueOf(i16));
        }
        return null;
    }

    public final void g(int i16, e0 viewCreator) {
        kotlin.jvm.internal.o.g(viewCreator, "viewCreator");
        HashMap map = this.f343040a;
        if (map != null) {
        }
    }
}
