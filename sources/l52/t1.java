package l52;

/* loaded from: classes13.dex */
public final class t1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f295985a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f295986b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f295987c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f295988d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f295989e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f295990f;

    public t1(boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, boolean z27, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 1) != 0 ? true : z16;
        z17 = (i16 & 2) != 0 ? true : z17;
        z18 = (i16 & 4) != 0 ? true : z18;
        z19 = (i16 & 8) != 0 ? true : z19;
        z26 = (i16 & 16) != 0 ? true : z26;
        z27 = (i16 & 32) != 0 ? true : z27;
        this.f295985a = z16;
        this.f295986b = z17;
        this.f295987c = z18;
        this.f295988d = z19;
        this.f295989e = z26;
        this.f295990f = z27;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        return this.f295985a == t1Var.f295985a && this.f295986b == t1Var.f295986b && this.f295987c == t1Var.f295987c && this.f295988d == t1Var.f295988d && this.f295989e == t1Var.f295989e && this.f295990f == t1Var.f295990f;
    }

    public int hashCode() {
        return (((((((((Boolean.hashCode(this.f295985a) * 31) + Boolean.hashCode(this.f295986b)) * 31) + Boolean.hashCode(this.f295987c)) * 31) + Boolean.hashCode(this.f295988d)) * 31) + Boolean.hashCode(this.f295989e)) * 31) + Boolean.hashCode(this.f295990f);
    }

    public String toString() {
        return "LiveMinimizeState(isPlaying=" + this.f295985a + ", enablePlayButton=" + this.f295986b + ", showPlayButton=" + this.f295987c + ", showDeleteButton=" + this.f295988d + ", isShowAudioAnimation=" + this.f295989e + ", isShowPlayModeButton=" + this.f295990f + ')';
    }
}
