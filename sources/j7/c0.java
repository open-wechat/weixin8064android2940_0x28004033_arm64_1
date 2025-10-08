package j7;

/* loaded from: classes14.dex */
public class c0 {

    /* renamed from: c, reason: collision with root package name */
    public static final c0 f277748c = new c0(a0.none, null);

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f277749d = new c0(a0.xMidYMid, b0.meet);

    /* renamed from: a, reason: collision with root package name */
    public final a0 f277750a;

    /* renamed from: b, reason: collision with root package name */
    public final b0 f277751b;

    public c0(a0 a0Var, b0 b0Var) {
        this.f277750a = a0Var;
        this.f277751b = b0Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c0.class != obj.getClass()) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f277750a == c0Var.f277750a && this.f277751b == c0Var.f277751b;
    }

    public String toString() {
        return this.f277750a + " " + this.f277751b;
    }
}
