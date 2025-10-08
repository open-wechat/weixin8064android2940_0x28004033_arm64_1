package py0;

/* loaded from: classes14.dex */
public class d implements qy0.b {

    /* renamed from: a, reason: collision with root package name */
    public int f331806a;

    /* renamed from: b, reason: collision with root package name */
    public int f331807b;

    /* renamed from: c, reason: collision with root package name */
    public qy0.a f331808c;

    public d(int i16, int i17, qy0.a aVar) {
        this.f331808c = aVar;
        if (aVar == null) {
            this.f331808c = new c(this);
        }
        this.f331806a = i16;
        this.f331807b = i17;
    }

    @Override // qy0.b
    public String a(int i16) {
        Integer item = getItem(i16);
        return this.f331808c.a(item == null ? "" : item.toString());
    }

    @Override // qy0.b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i16) {
        if (i16 < 0 || i16 >= getItemsCount()) {
            return null;
        }
        return Integer.valueOf(this.f331806a + i16);
    }

    public int c() {
        return this.f331807b;
    }

    public int d() {
        return this.f331806a;
    }

    @Override // qy0.b
    public int getItemsCount() {
        return (this.f331807b - this.f331806a) + 1;
    }

    public d(int i16, int i17) {
        this.f331808c = new c(this);
        this.f331806a = i16;
        this.f331807b = i17;
    }
}
