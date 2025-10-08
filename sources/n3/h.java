package n3;

/* loaded from: classes15.dex */
public class h implements g {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f308571a;

    /* renamed from: b, reason: collision with root package name */
    public int f308572b;

    public h(int i16) {
        if (i16 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f308571a = new Object[i16];
    }
}
