package vl4;

/* loaded from: classes13.dex */
public class o extends tl4.t {

    /* renamed from: f, reason: collision with root package name */
    public final boolean f384385f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f384386g;

    public o(int i16, int i17, boolean z16, boolean z17) {
        super(i16, i17);
        this.f384385f = z16;
        this.f384386g = z17;
    }

    public int c() {
        return Math.abs(this.f365718e - this.f365717d);
    }

    public boolean d(tl4.t tVar) {
        if (tVar == null) {
            return false;
        }
        if (!tVar.a()) {
            return Math.max(this.f365717d, tVar.f365717d) < Math.min(this.f365718e, tVar.f365718e);
        }
        int i16 = tVar.f365717d;
        int i17 = this.f365717d;
        return (i16 >= i17 && tVar.f365718e < this.f365718e) || ((i16 >= i17 && tVar.f365718e <= this.f365718e) && this.f384386g);
    }
}
