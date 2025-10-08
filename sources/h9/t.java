package h9;

/* loaded from: classes8.dex */
public final class t extends x {

    /* renamed from: b, reason: collision with root package name */
    public final String f260040b;

    /* renamed from: c, reason: collision with root package name */
    public final m0 f260041c;

    /* renamed from: d, reason: collision with root package name */
    public final int f260042d = 8000;

    /* renamed from: e, reason: collision with root package name */
    public final int f260043e = 8000;

    public t(String str, m0 m0Var) {
        this.f260040b = str;
        this.f260041c = m0Var;
    }

    @Override // h9.x
    public b0 a(a0 a0Var) {
        return new s(this.f260040b, null, this.f260041c, this.f260042d, this.f260043e, false, a0Var);
    }
}
