package un5;

/* loaded from: classes14.dex */
public final class g0 implements rn5.j {

    /* renamed from: a, reason: collision with root package name */
    public final int f374468a;

    public g0(int i16) {
        if (i16 >= 0) {
            this.f374468a = i16;
        } else {
            throw new IllegalArgumentException("limit >= 0 required but it was " + i16);
        }
    }

    @Override // tn5.e
    public Object call(Object obj) {
        rn5.r rVar = (rn5.r) obj;
        f0 f0Var = new f0(this, rVar);
        if (this.f374468a == 0) {
            rVar.d();
            f0Var.c();
        }
        rVar.e(f0Var);
        return f0Var;
    }
}
