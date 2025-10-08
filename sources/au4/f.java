package au4;

import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class f implements e {

    /* renamed from: a, reason: collision with root package name */
    public final di5.a f9366a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.a f9367b;

    public f(di5.a getOldTime, di5.a getNewTime) {
        o.g(getOldTime, "getOldTime");
        o.g(getNewTime, "getNewTime");
        this.f9366a = getOldTime;
        this.f9367b = getNewTime;
    }

    @Override // au4.e
    public boolean a() {
        long jLongValue = ((Number) this.f9366a.invoke()).longValue();
        di5.a aVar = this.f9367b;
        ((Number) aVar.invoke()).longValue();
        return jLongValue == 0 || ((Number) aVar.invoke()).longValue() > jLongValue;
    }
}
