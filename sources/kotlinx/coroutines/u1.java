package kotlinx.coroutines;

/* loaded from: classes12.dex */
public final class u1 implements j2 {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f293328d;

    public u1(boolean z16) {
        this.f293328d = z16;
    }

    @Override // kotlinx.coroutines.j2
    public boolean a() {
        return this.f293328d;
    }

    @Override // kotlinx.coroutines.j2
    public g3 d() {
        return null;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("Empty{");
        sb6.append(this.f293328d ? "Active" : "New");
        sb6.append('}');
        return sb6.toString();
    }
}
