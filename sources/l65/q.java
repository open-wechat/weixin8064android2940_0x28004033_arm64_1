package l65;

/* loaded from: classes5.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final int f296219a;

    /* renamed from: b, reason: collision with root package name */
    public final int f296220b;

    /* renamed from: c, reason: collision with root package name */
    public final int f296221c;

    /* renamed from: d, reason: collision with root package name */
    public final int f296222d;

    public q(int i16, int i17, int i18, int i19) {
        this.f296219a = i16;
        this.f296220b = i17;
        this.f296221c = i18;
        this.f296222d = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f296219a == qVar.f296219a && this.f296220b == qVar.f296220b && this.f296221c == qVar.f296221c && this.f296222d == qVar.f296222d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f296219a) * 31) + Integer.hashCode(this.f296220b)) * 31) + Integer.hashCode(this.f296221c)) * 31) + Integer.hashCode(this.f296222d);
    }

    public String toString() {
        return "VideoClipInfo(width=" + this.f296219a + ", height=" + this.f296220b + ", rotate=" + this.f296221c + ", durationMs=" + this.f296222d + ')';
    }
}
