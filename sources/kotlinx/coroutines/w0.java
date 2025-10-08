package kotlinx.coroutines;

/* loaded from: classes12.dex */
public final class w0 extends th5.a {

    /* renamed from: e, reason: collision with root package name */
    public static final v0 f293339e = new v0(null);

    /* renamed from: d, reason: collision with root package name */
    public final String f293340d;

    public w0(String str) {
        super(f293339e);
        this.f293340d = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w0) && kotlin.jvm.internal.o.b(this.f293340d, ((w0) obj).f293340d);
    }

    public int hashCode() {
        return this.f293340d.hashCode();
    }

    public String toString() {
        return "CoroutineName(" + this.f293340d + ')';
    }
}
