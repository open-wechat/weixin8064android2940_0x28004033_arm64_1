package la;

/* loaded from: classes14.dex */
public abstract class d implements h {

    /* renamed from: a, reason: collision with root package name */
    public final Object f296933a;

    /* renamed from: b, reason: collision with root package name */
    public final int f296934b;

    /* renamed from: c, reason: collision with root package name */
    public final h f296935c;

    public d(Object obj, int i16, h hVar) {
        this.f296933a = obj;
        this.f296934b = i16;
        this.f296935c = hVar;
    }

    @Override // la.h
    public h b() {
        return this.f296935c;
    }

    @Override // la.h
    public int c() {
        return this.f296934b;
    }

    @Override // la.h
    public Object getKey() {
        return this.f296933a;
    }
}
