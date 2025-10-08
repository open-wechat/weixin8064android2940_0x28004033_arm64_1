package ho0;

/* loaded from: classes4.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final fo0.a f263612a;

    /* renamed from: b, reason: collision with root package name */
    public final int f263613b;

    /* renamed from: c, reason: collision with root package name */
    public final int f263614c;

    /* renamed from: d, reason: collision with root package name */
    public final int f263615d;

    public x(fo0.a audioEncodeFormat, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(audioEncodeFormat, "audioEncodeFormat");
        this.f263612a = audioEncodeFormat;
        this.f263613b = i16;
        this.f263614c = i17;
        this.f263615d = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f263612a == xVar.f263612a && this.f263613b == xVar.f263613b && this.f263614c == xVar.f263614c && this.f263615d == xVar.f263615d;
    }

    public int hashCode() {
        return (((((this.f263612a.hashCode() * 31) + Integer.hashCode(this.f263613b)) * 31) + Integer.hashCode(this.f263614c)) * 31) + Integer.hashCode(this.f263615d);
    }

    public String toString() {
        return "AudioDataFormat(audioEncodeFormat=" + this.f263612a + ", sampleFormat=" + this.f263613b + ", sampleRate=" + this.f263614c + ", channelCount=" + this.f263615d + ')';
    }

    public /* synthetic */ x(fo0.a aVar, int i16, int i17, int i18, int i19, kotlin.jvm.internal.i iVar) {
        this((i19 & 1) != 0 ? fo0.a.f232255e : aVar, (i19 & 2) != 0 ? 2 : i16, (i19 & 4) != 0 ? 16000 : i17, (i19 & 8) != 0 ? 1 : i18);
    }
}
