package dv0;

/* loaded from: classes7.dex */
public final class c1 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f216267a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f216268b;

    /* renamed from: c, reason: collision with root package name */
    public long f216269c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f216270d;

    public c1(boolean z16, boolean z17, long j16, boolean z18, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 1) != 0 ? false : z16;
        z17 = (i16 & 2) != 0 ? false : z17;
        j16 = (i16 & 4) != 0 ? -1L : j16;
        z18 = (i16 & 8) != 0 ? true : z18;
        this.f216267a = z16;
        this.f216268b = z17;
        this.f216269c = j16;
        this.f216270d = z18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return this.f216267a == c1Var.f216267a && this.f216268b == c1Var.f216268b && this.f216269c == c1Var.f216269c && this.f216270d == c1Var.f216270d;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.f216267a) * 31) + Boolean.hashCode(this.f216268b)) * 31) + Long.hashCode(this.f216269c)) * 31) + Boolean.hashCode(this.f216270d);
    }

    public String toString() {
        return "MsgRevokeStatus(isSendingMsgCgi=" + this.f216267a + ", isRevokeBeforeSendingMsg=" + this.f216268b + ", revokeStartTime=" + this.f216269c + ", isRevokeAfterSend=" + this.f216270d + ')';
    }
}
