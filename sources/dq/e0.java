package dq;

/* loaded from: classes10.dex */
public final class e0 extends u0 {

    /* renamed from: b, reason: collision with root package name */
    public final int f215326b;

    public e0(int i16) {
        super(8);
        this.f215326b = i16;
    }

    @Override // dq.u0
    public boolean a(Object obj) {
        if (equals(obj) && (obj instanceof e0)) {
            if (this.f215326b == ((e0) obj).f215326b) {
                return true;
            }
        }
        return false;
    }
}
