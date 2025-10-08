package k53;

/* loaded from: classes3.dex */
public final class c implements h {

    /* renamed from: a, reason: collision with root package name */
    public final t f286341a;

    /* renamed from: b, reason: collision with root package name */
    public final float f286342b;

    /* renamed from: c, reason: collision with root package name */
    public final float f286343c;

    public c(t trigger, float f16, float f17) {
        kotlin.jvm.internal.o.g(trigger, "trigger");
        this.f286341a = trigger;
        this.f286342b = f16;
        this.f286343c = f17;
    }

    @Override // k53.h
    public t a() {
        return this.f286341a;
    }

    @Override // k53.h
    public void b(j53.b gesture, j53.e pageGesture) {
        kotlin.jvm.internal.o.g(gesture, "gesture");
        kotlin.jvm.internal.o.g(pageGesture, "pageGesture");
        t tVar = t.f286394t;
        float f16 = this.f286343c;
        float f17 = this.f286342b;
        t tVar2 = this.f286341a;
        if (tVar2 == tVar) {
            pageGesture.a(f17, f16);
        }
        if (tVar2 == t.f286395u) {
            pageGesture.a(f17, f16);
        }
        if (tVar2 == t.f286396v) {
            pageGesture.b();
        }
    }
}
