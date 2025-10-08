package g5;

/* loaded from: classes11.dex */
public class e implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final int f236088d;

    /* renamed from: e, reason: collision with root package name */
    public final int f236089e;

    /* renamed from: f, reason: collision with root package name */
    public final String f236090f;

    /* renamed from: g, reason: collision with root package name */
    public final String f236091g;

    public e(int i16, int i17, String str, String str2) {
        this.f236088d = i16;
        this.f236089e = i17;
        this.f236090f = str;
        this.f236091g = str2;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        e eVar = (e) obj;
        int i16 = this.f236088d - eVar.f236088d;
        return i16 == 0 ? this.f236089e - eVar.f236089e : i16;
    }
}
