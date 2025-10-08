package fs2;

/* loaded from: classes9.dex */
public class h implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public o f233063d;

    /* renamed from: e, reason: collision with root package name */
    public int f233064e = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f233065f = -1;

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return this.f233064e - ((h) obj).f233064e;
    }

    public boolean h() {
        return (this.f233064e == -1 || this.f233065f == -1) ? false : true;
    }

    public String toString() {
        Object[] objArr = new Object[3];
        o oVar = this.f233063d;
        objArr[0] = oVar == null ? "" : oVar.a().replaceAll("\u200b", ",");
        objArr[1] = Integer.valueOf(this.f233064e);
        objArr[2] = Integer.valueOf(this.f233065f);
        return String.format("FTSQueryHLRequest.Item %s %d %d", objArr);
    }
}
