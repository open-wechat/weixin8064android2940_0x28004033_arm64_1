package wg;

/* loaded from: classes10.dex */
public abstract class f implements g {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f391855a;

    public f(boolean z16) {
        this.f391855a = z16;
    }

    @Override // wg.h
    public boolean a(String event) {
        kotlin.jvm.internal.o.g(event, "event");
        throw new RuntimeException("Use #onStateChanged(BatteryState, String) instead");
    }

    @Override // wg.g
    public boolean b(c batteryState, int i16) {
        kotlin.jvm.internal.o.g(batteryState, "batteryState");
        return !this.f391855a;
    }

    @Override // wg.g
    public boolean c(c batteryState, String event) {
        kotlin.jvm.internal.o.g(batteryState, "batteryState");
        kotlin.jvm.internal.o.g(event, "event");
        return !this.f391855a;
    }

    @Override // wg.g
    public boolean d(c batteryState, boolean z16) {
        kotlin.jvm.internal.o.g(batteryState, "batteryState");
        return !this.f391855a;
    }

    @Override // wg.h
    public boolean e(c batteryState, long j16) {
        kotlin.jvm.internal.o.g(batteryState, "batteryState");
        return !this.f391855a;
    }

    @Override // wg.g
    public boolean f(c batteryState) {
        kotlin.jvm.internal.o.g(batteryState, "batteryState");
        return !this.f391855a;
    }

    @Override // wg.g
    public boolean g(c batteryState, int i16) {
        kotlin.jvm.internal.o.g(batteryState, "batteryState");
        return !this.f391855a;
    }
}
