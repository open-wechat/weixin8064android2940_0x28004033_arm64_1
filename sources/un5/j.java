package un5;

/* loaded from: classes14.dex */
public final class j {

    /* renamed from: a */
    public static final j f374470a = new j();

    /* renamed from: b */
    public static final Object f374471b = new g();

    /* renamed from: c */
    public static final Object f374472c = new h();

    public boolean a(rn5.m mVar, Object obj) {
        if (obj == f374471b) {
            mVar.d();
            return true;
        }
        if (obj == f374472c) {
            mVar.a(null);
            return false;
        }
        if (obj == null) {
            throw new IllegalArgumentException("The lite notification can not be null");
        }
        if (obj.getClass() == i.class) {
            mVar.onError(((i) obj).f374469d);
            return true;
        }
        mVar.a(obj);
        return false;
    }
}
