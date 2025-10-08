package ko0;

/* loaded from: classes12.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final c f291762a;

    /* renamed from: b, reason: collision with root package name */
    public final s f291763b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f291764c;

    public e(c task, s resultData, boolean z16) {
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(resultData, "resultData");
        this.f291762a = task;
        this.f291763b = resultData;
        this.f291764c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.o.b(this.f291762a, eVar.f291762a) && kotlin.jvm.internal.o.b(this.f291763b, eVar.f291763b) && this.f291764c == eVar.f291764c;
    }

    public int hashCode() {
        return (((this.f291762a.hashCode() * 31) + this.f291763b.hashCode()) * 31) + Boolean.hashCode(this.f291764c);
    }

    public String toString() {
        return "AudioTaskResult(task=" + this.f291762a + ", resultData=" + this.f291763b + ", isCancel=" + this.f291764c + ')';
    }
}
