package s65;

/* loaded from: classes13.dex */
public final class h5 implements x65.f {

    /* renamed from: a */
    public final /* synthetic */ q5 f352496a;

    public h5(q5 q5Var) {
        this.f352496a = q5Var;
    }

    @Override // x65.f
    public final void a(int i16) {
        q5 q5Var = this.f352496a;
        String str = q5Var.f352602x;
        q5Var.f352473u.getCurMode();
        if (q5Var.f352473u.getCurMode() != 3) {
            q5Var.f352472t.setTextColor(i16);
        } else {
            q5Var.f352473u.setTag(Integer.valueOf(i16));
            q5Var.f352472t.setTextBackground(i16);
        }
    }
}
