package rt2;

/* loaded from: classes5.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final String f349468a;

    /* renamed from: b, reason: collision with root package name */
    public final long f349469b;

    /* renamed from: c, reason: collision with root package name */
    public final String f349470c;

    /* renamed from: d, reason: collision with root package name */
    public long f349471d;

    /* renamed from: e, reason: collision with root package name */
    public int f349472e;

    public j(String ticket, long j16, String str, long j17, int i16, int i17, kotlin.jvm.internal.i iVar) {
        str = (i17 & 4) != 0 ? "" : str;
        j17 = (i17 & 8) != 0 ? 0L : j17;
        i16 = (i17 & 16) != 0 ? 0 : i16;
        kotlin.jvm.internal.o.g(ticket, "ticket");
        this.f349468a = ticket;
        this.f349469b = j16;
        this.f349470c = str;
        this.f349471d = j17;
        this.f349472e = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.o.b(this.f349468a, jVar.f349468a) && this.f349469b == jVar.f349469b && kotlin.jvm.internal.o.b(this.f349470c, jVar.f349470c) && this.f349471d == jVar.f349471d && this.f349472e == jVar.f349472e;
    }

    public int hashCode() {
        int iHashCode = ((this.f349468a.hashCode() * 31) + Long.hashCode(this.f349469b)) * 31;
        String str = this.f349470c;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.f349471d)) * 31) + Integer.hashCode(this.f349472e);
    }

    public String toString() {
        return "AlbumQueryMediaItemSessionReportData(ticket=" + this.f349468a + ", queryStartTime=" + this.f349469b + ", queryFolderName=" + this.f349470c + ", queryFinishTime=" + this.f349471d + ", queryItemCount=" + this.f349472e + ')';
    }
}
