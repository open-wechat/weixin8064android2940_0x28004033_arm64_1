package vh0;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final String f381739a;

    /* renamed from: b, reason: collision with root package name */
    public final String f381740b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f381741c;

    public q(String sdkUserId, String roomId, boolean z16) {
        kotlin.jvm.internal.o.g(sdkUserId, "sdkUserId");
        kotlin.jvm.internal.o.g(roomId, "roomId");
        this.f381739a = sdkUserId;
        this.f381740b = roomId;
        this.f381741c = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.o.b(this.f381739a, qVar.f381739a) && kotlin.jvm.internal.o.b(this.f381740b, qVar.f381740b) && this.f381741c == qVar.f381741c;
    }

    public int hashCode() {
        return (((this.f381739a.hashCode() * 31) + this.f381740b.hashCode()) * 31) + Boolean.hashCode(this.f381741c);
    }

    public String toString() {
        return "LiveTRTCRoomInfo(sdkUserId=" + this.f381739a + ", roomId=" + this.f381740b + ", isAnchor=" + this.f381741c + ')';
    }
}
