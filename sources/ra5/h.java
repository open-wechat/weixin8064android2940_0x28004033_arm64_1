package ra5;

/* loaded from: classes12.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public int f343853a;

    /* renamed from: b, reason: collision with root package name */
    public int f343854b;

    /* renamed from: c, reason: collision with root package name */
    public long f343855c;

    public h(int i16, int i17, long j16, int i18, kotlin.jvm.internal.i iVar) {
        i16 = (i18 & 1) != 0 ? 0 : i16;
        i17 = (i18 & 2) != 0 ? 0 : i17;
        j16 = (i18 & 4) != 0 ? 0L : j16;
        this.f343853a = i16;
        this.f343854b = i17;
        this.f343855c = j16;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof h) {
                h hVar = (h) obj;
                if (this.f343853a == hVar.f343853a) {
                    if (this.f343854b == hVar.f343854b) {
                        if (this.f343855c == hVar.f343855c) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i16 = ((this.f343853a * 31) + this.f343854b) * 31;
        long j16 = this.f343855c;
        return i16 + ((int) (j16 ^ (j16 >>> 32)));
    }

    public String toString() {
        return "ProfileRecorder(startCount=" + this.f343853a + ", successCount=" + this.f343854b + ", costAvg=" + this.f343855c + ")";
    }
}
