package tc2;

import iq1.m;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a implements m {

    /* renamed from: d, reason: collision with root package name */
    public final long f363586d;

    public a(long j16) {
        this.f363586d = j16;
    }

    @Override // iq1.m
    public Object a(Continuation continuation) {
        return ni0.b.T1.b(this.f363586d);
    }

    @Override // iq1.m
    public void b() {
    }

    @Override // iq1.m
    public void c(Object obj) {
        ni0.b value = (ni0.b) obj;
        o.g(value, "value");
    }

    @Override // iq1.m
    public /* bridge */ /* synthetic */ Object getKey() {
        return "LiveVisitorCoreLoader";
    }
}
