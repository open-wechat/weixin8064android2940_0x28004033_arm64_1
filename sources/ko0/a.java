package ko0;

/* loaded from: classes12.dex */
public final class a implements r {

    /* renamed from: a, reason: collision with root package name */
    public final String f291749a;

    /* renamed from: b, reason: collision with root package name */
    public final long f291750b;

    /* renamed from: c, reason: collision with root package name */
    public final float f291751c;

    /* renamed from: d, reason: collision with root package name */
    public final n f291752d;

    /* renamed from: e, reason: collision with root package name */
    public final o f291753e;

    public a(String voiceID, long j16, float f16, n audioParams, o postRequestParams) {
        kotlin.jvm.internal.o.g(voiceID, "voiceID");
        kotlin.jvm.internal.o.g(audioParams, "audioParams");
        kotlin.jvm.internal.o.g(postRequestParams, "postRequestParams");
        this.f291749a = voiceID;
        this.f291750b = j16;
        this.f291751c = f16;
        this.f291752d = audioParams;
        this.f291753e = postRequestParams;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.o.b(this.f291749a, aVar.f291749a) && this.f291750b == aVar.f291750b && Float.compare(this.f291751c, aVar.f291751c) == 0 && kotlin.jvm.internal.o.b(this.f291752d, aVar.f291752d) && kotlin.jvm.internal.o.b(this.f291753e, aVar.f291753e);
    }

    public int hashCode() {
        return (((((((this.f291749a.hashCode() * 31) + Long.hashCode(this.f291750b)) * 31) + Float.hashCode(this.f291751c)) * 31) + this.f291752d.hashCode()) * 31) + this.f291753e.hashCode();
    }

    public String toString() {
        return "ASRPartTaskRequest(voiceID=" + this.f291749a + ", timeOffsetMs=" + this.f291750b + ", speed=" + this.f291751c + ", audioParams=" + this.f291752d + ", postRequestParams=" + this.f291753e + ')';
    }
}
