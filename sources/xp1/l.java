package xp1;

/* loaded from: classes13.dex */
public class l extends vp1.p {

    /* renamed from: f, reason: collision with root package name */
    public final boolean f425804f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f425805g;

    public l(int i16, int i17, boolean z16, boolean z17) {
        super(i16, i17);
        this.f425804f = z16;
        this.f425805g = z17;
    }

    public int b() {
        return Math.abs(this.f385346e - this.f385345d);
    }

    public boolean c(vp1.p pVar) {
        if (pVar == null) {
            return false;
        }
        if (!pVar.a()) {
            return Math.max(this.f385345d, pVar.f385345d) < Math.min(this.f385346e, pVar.f385346e);
        }
        int i16 = pVar.f385345d;
        int i17 = this.f385345d;
        return (i16 >= i17 && pVar.f385346e < this.f385346e) || ((i16 >= i17 && pVar.f385346e <= this.f385346e) && this.f425805g);
    }
}
