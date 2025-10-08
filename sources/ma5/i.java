package ma5;

/* loaded from: classes10.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f303713a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f303714b = new byte[0];

    /* renamed from: c, reason: collision with root package name */
    public final d f303715c;

    public i(d dVar) {
        this.f303715c = dVar;
    }

    public Object a() {
        if (this.f303713a == null) {
            synchronized (this.f303714b) {
                if (this.f303713a == null) {
                    this.f303713a = this.f303715c.get();
                }
            }
        }
        return this.f303713a;
    }
}
