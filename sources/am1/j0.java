package am1;

/* loaded from: classes12.dex */
public final class j0 extends k0 {

    /* renamed from: n */
    public final oh5.g f4364n;

    /* renamed from: o */
    public final oh5.g f4365o;

    /* renamed from: p */
    public final oh5.g f4366p;

    public j0(String str, int i16) {
        super(str, i16, null);
        this.f4364n = oh5.h.a(i0.f4359d);
        this.f4365o = oh5.h.a(h0.f4354d);
        this.f4366p = oh5.h.a(new g0(this));
    }

    @Override // am1.x
    public int h() {
        return ((Number) ((oh5.n) this.f4366p).getValue()).intValue();
    }

    @Override // am1.x
    public CharSequence[] i() {
        return (CharSequence[]) ((oh5.n) this.f4365o).getValue();
    }

    @Override // am1.x
    public CharSequence j() {
        return (CharSequence) ((oh5.n) this.f4364n).getValue();
    }
}
