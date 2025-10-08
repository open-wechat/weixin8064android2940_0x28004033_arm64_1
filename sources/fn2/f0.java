package fn2;

/* loaded from: classes5.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f232096a;

    /* renamed from: b, reason: collision with root package name */
    public int f232097b;

    /* renamed from: c, reason: collision with root package name */
    public String f232098c;

    /* renamed from: d, reason: collision with root package name */
    public long f232099d;

    public f0(String mediaId) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        this.f232096a = mediaId;
        this.f232098c = "";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f0) && kotlin.jvm.internal.o.b(this.f232096a, ((f0) obj).f232096a);
    }

    public int hashCode() {
        return this.f232096a.hashCode();
    }

    public String toString() {
        return "ReportTaskInfo(mediaId=" + this.f232096a + ')';
    }
}
