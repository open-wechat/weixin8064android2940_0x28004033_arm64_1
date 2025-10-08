package mu0;

/* loaded from: classes10.dex */
public class v implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final int f306963d;

    /* renamed from: e, reason: collision with root package name */
    public final int f306964e;

    /* renamed from: f, reason: collision with root package name */
    public final int f306965f;

    /* renamed from: g, reason: collision with root package name */
    public final int f306966g;

    /* renamed from: h, reason: collision with root package name */
    public final int f306967h;

    /* renamed from: i, reason: collision with root package name */
    public int f306968i;

    /* renamed from: m, reason: collision with root package name */
    public final int f306969m;

    public v(int i16, int i17, int i18, int i19, int i26, int i27, int i28) {
        this.f306963d = i16;
        this.f306964e = i17;
        this.f306965f = i18;
        this.f306966g = i19;
        this.f306967h = i26;
        this.f306968i = i27;
        this.f306969m = i28;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj != null && (obj instanceof v)) {
            return this.f306963d - ((v) obj).f306963d;
        }
        return 0;
    }
}
