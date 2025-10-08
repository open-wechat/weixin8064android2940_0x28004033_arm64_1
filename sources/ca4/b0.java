package ca4;

/* loaded from: classes11.dex */
public class b0 {

    /* renamed from: a, reason: collision with root package name */
    public String f21357a;

    /* renamed from: b, reason: collision with root package name */
    public long f21358b;

    /* renamed from: c, reason: collision with root package name */
    public long f21359c;

    public Object clone() {
        b0 b0Var = new b0();
        b0Var.f21357a = this.f21357a;
        b0Var.f21358b = this.f21358b;
        b0Var.f21359c = this.f21359c;
        return b0Var;
    }

    public String toString() {
        return "UIObject{ui='" + this.f21357a + "', duration=" + (this.f21359c - this.f21358b) + '}';
    }
}
