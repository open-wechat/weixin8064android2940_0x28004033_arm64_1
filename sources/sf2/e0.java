package sf2;

/* loaded from: classes2.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public long f355318a;

    /* renamed from: b, reason: collision with root package name */
    public long f355319b;

    /* renamed from: c, reason: collision with root package name */
    public String f355320c;

    public e0(long j16, long j17, String remindFinderList, int i16, kotlin.jvm.internal.i iVar) {
        j16 = (i16 & 1) != 0 ? 0L : j16;
        j17 = (i16 & 2) != 0 ? 0L : j17;
        remindFinderList = (i16 & 4) != 0 ? "" : remindFinderList;
        kotlin.jvm.internal.o.g(remindFinderList, "remindFinderList");
        this.f355318a = j16;
        this.f355319b = j17;
        this.f355320c = remindFinderList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f355318a == e0Var.f355318a && this.f355319b == e0Var.f355319b && kotlin.jvm.internal.o.b(this.f355320c, e0Var.f355320c);
    }

    public int hashCode() {
        return (((Long.hashCode(this.f355318a) * 31) + Long.hashCode(this.f355319b)) * 31) + this.f355320c.hashCode();
    }

    public String toString() {
        return "FinderCommentAtReportData(clickChooseFinderCnt=" + this.f355318a + ", inputFinderCnt=" + this.f355319b + ", remindFinderList=" + this.f355320c + ')';
    }
}
