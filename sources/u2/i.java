package u2;

/* loaded from: classes12.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final di5.a f369047a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.a f369048b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f369049c;

    public i(di5.a value, di5.a maxValue, boolean z16) {
        kotlin.jvm.internal.o.g(value, "value");
        kotlin.jvm.internal.o.g(maxValue, "maxValue");
        this.f369047a = value;
        this.f369048b = maxValue;
        this.f369049c = z16;
    }

    public String toString() {
        return "ScrollAxisRange(value=" + ((Number) this.f369047a.invoke()).floatValue() + ", maxValue=" + ((Number) this.f369048b.invoke()).floatValue() + ", reverseScrolling=" + this.f369049c + ')';
    }
}
