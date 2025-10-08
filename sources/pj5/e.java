package pj5;

/* loaded from: classes14.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f327801a;

    /* renamed from: b, reason: collision with root package name */
    public final int f327802b;

    public e(int i16, int i17, b bVar) {
        this.f327801a = i16;
        this.f327802b = i17;
    }

    public static c a(e eVar) {
        return new c(eVar.f327801a + eVar.f327802b);
    }

    public static c b() {
        return new c(0);
    }

    public abstract Object c(int i16);
}
