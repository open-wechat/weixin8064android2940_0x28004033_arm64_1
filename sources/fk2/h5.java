package fk2;

/* loaded from: classes9.dex */
public final class h5 {

    /* renamed from: a, reason: collision with root package name */
    public final String f230355a;

    /* renamed from: b, reason: collision with root package name */
    public long f230356b;

    /* renamed from: c, reason: collision with root package name */
    public long f230357c;

    /* renamed from: d, reason: collision with root package name */
    public long f230358d;

    /* renamed from: e, reason: collision with root package name */
    public long f230359e;

    /* renamed from: f, reason: collision with root package name */
    public long f230360f;

    public h5(String sourceUI) {
        kotlin.jvm.internal.o.g(sourceUI, "sourceUI");
        this.f230355a = sourceUI;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h5) && kotlin.jvm.internal.o.b(this.f230355a, ((h5) obj).f230355a);
    }

    public int hashCode() {
        return this.f230355a.hashCode();
    }

    public String toString() {
        return "sourceUI = " + this.f230355a + ", clickEnter = " + this.f230356b + ", onCreate = " + this.f230357c + ", onStart = " + this.f230358d + ", onResume = " + this.f230359e + ", firstFrame = " + this.f230360f;
    }
}
