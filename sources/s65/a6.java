package s65;

/* loaded from: classes13.dex */
public final class a6 implements x65.f {

    /* renamed from: a */
    public final /* synthetic */ f6 f352342a;

    public a6(f6 f6Var) {
        this.f352342a = f6Var;
    }

    @Override // x65.f
    public final void a(int i16) {
        f6 f6Var = this.f352342a;
        if (f6Var.f352473u.getCurMode() != 3) {
            f6Var.f352472t.setTextColor(i16);
        } else {
            f6Var.f352473u.setTag(Integer.valueOf(i16));
            f6Var.f352472t.setTextBackground(i16);
        }
    }
}
