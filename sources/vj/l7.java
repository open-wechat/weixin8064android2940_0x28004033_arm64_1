package vj;

/* loaded from: classes10.dex */
public abstract class l7 {

    /* renamed from: a, reason: collision with root package name */
    public int f383170a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f383171b;

    /* renamed from: c, reason: collision with root package name */
    public String f383172c = "";

    /* renamed from: d, reason: collision with root package name */
    public final long f383173d = System.currentTimeMillis();

    /* renamed from: e, reason: collision with root package name */
    public boolean f383174e;

    public final String c() {
        if (this.f383172c.length() == 0) {
            this.f383172c = String.valueOf(System.currentTimeMillis());
        }
        return this.f383172c;
    }

    public final void d(int i16) {
        this.f383170a = i16;
    }
}
