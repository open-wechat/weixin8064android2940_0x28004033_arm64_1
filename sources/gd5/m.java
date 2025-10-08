package gd5;

/* loaded from: classes15.dex */
public class m implements n {

    /* renamed from: a, reason: collision with root package name */
    public boolean f237618a = false;

    @Override // gd5.n
    public void a() {
        h.b("Soter.SoterDelegate", "soter: triggered OOM. using default imp, just record the flag", new Object[0]);
        this.f237618a = true;
    }

    @Override // gd5.n
    public boolean b() {
        return this.f237618a;
    }

    @Override // gd5.n
    public void reset() {
        this.f237618a = false;
    }
}
