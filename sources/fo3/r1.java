package fo3;

/* loaded from: classes12.dex */
public final class r1 implements d2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s1 f232463a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d2 f232464b;

    public r1(s1 s1Var, d2 d2Var) {
        this.f232463a = s1Var;
        this.f232464b = d2Var;
    }

    @Override // fo3.d2
    public void a(int i16, int i17) {
        s1 s1Var = this.f232463a;
        Integer num = (Integer) s1Var.f232474f.get(Integer.valueOf(i16));
        if (num != null) {
            s1Var.f232472d = num.intValue();
        }
        this.f232464b.a(i16, i17);
    }

    @Override // fo3.d2
    public void b(int i16) {
        this.f232464b.b(i16);
    }
}
