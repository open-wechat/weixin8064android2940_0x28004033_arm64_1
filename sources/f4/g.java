package f4;

/* loaded from: classes12.dex */
public class g extends f {

    /* renamed from: c, reason: collision with root package name */
    public final Object f225782c;

    public g(int i16) {
        super(i16);
        this.f225782c = new Object();
    }

    @Override // f4.f
    public Object a() {
        Object objA;
        synchronized (this.f225782c) {
            objA = super.a();
        }
        return objA;
    }

    @Override // f4.f
    public boolean b(Object obj) {
        boolean zB;
        synchronized (this.f225782c) {
            zB = super.b(obj);
        }
        return zB;
    }
}
