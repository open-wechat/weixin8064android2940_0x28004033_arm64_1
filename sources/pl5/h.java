package pl5;

/* loaded from: classes14.dex */
public class h extends c1 {

    /* renamed from: d, reason: collision with root package name */
    public final rl5.j f328473d;

    /* renamed from: e, reason: collision with root package name */
    public final bm5.m f328474e;

    /* renamed from: f, reason: collision with root package name */
    public final String f328475f;

    /* renamed from: g, reason: collision with root package name */
    public final String f328476g;

    public h(rl5.j jVar, String str, String str2) {
        this.f328473d = jVar;
        this.f328475f = str;
        this.f328476g = str2;
        this.f328474e = bm5.v.b(new g(this, jVar.f346893f[1], jVar));
    }

    @Override // pl5.c1
    public long a() {
        try {
            String str = this.f328476g;
            if (str != null) {
                return Long.parseLong(str);
            }
            return -1L;
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    @Override // pl5.c1
    public n0 b() {
        String str = this.f328475f;
        if (str == null) {
            return null;
        }
        try {
            return n0.a(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @Override // pl5.c1
    public bm5.m c() {
        return this.f328474e;
    }
}
