package f73;

/* loaded from: classes11.dex */
public class d1 {

    /* renamed from: a, reason: collision with root package name */
    public String f226378a;

    /* renamed from: b, reason: collision with root package name */
    public final int f226379b;

    /* renamed from: c, reason: collision with root package name */
    public long f226380c;

    /* renamed from: d, reason: collision with root package name */
    public long f226381d;

    /* renamed from: e, reason: collision with root package name */
    public long f226382e;

    /* renamed from: f, reason: collision with root package name */
    public long f226383f;

    public d1(String str, int i16) {
        this.f226378a = str;
        this.f226379b = i16;
    }

    public String toString() {
        return String.format("SubDirResult hash(%d) root[%d][%s], canceled[%b], dirCount[%d], fileCount[%d], totalSize[%d], fileLenInvalidCount[%d]", Integer.valueOf(hashCode()), Integer.valueOf(this.f226379b), this.f226378a, Boolean.FALSE, Long.valueOf(this.f226380c), Long.valueOf(this.f226381d), Long.valueOf(this.f226382e), Long.valueOf(this.f226383f));
    }
}
