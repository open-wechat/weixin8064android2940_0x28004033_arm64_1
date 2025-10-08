package wf5;

/* loaded from: classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f391781a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f391782b;

    public a(boolean z16, boolean z17) {
        this.f391781a = z16;
        this.f391782b = z17;
    }

    public static a a() {
        return new a(false, false);
    }

    public static a b() {
        return new a(true, false);
    }

    public String toString() {
        return "CommandResult{success=" + this.f391781a + ", shouldKillAllProcess=" + this.f391782b + '}';
    }
}
