package hr4;

/* loaded from: classes11.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public int f264602a;

    /* renamed from: b, reason: collision with root package name */
    public final x f264603b;

    public k(x xVar) {
        this.f264603b = xVar;
        this.f264602a = Math.max(xVar.getInt("crash_count", 0), 0);
    }

    public k(int i16, x xVar) {
        this.f264602a = i16;
        this.f264603b = xVar;
    }
}
