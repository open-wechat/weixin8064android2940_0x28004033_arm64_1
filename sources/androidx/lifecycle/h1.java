package androidx.lifecycle;

/* loaded from: classes9.dex */
public class h1 implements f1 {

    /* renamed from: a, reason: collision with root package name */
    public static h1 f7305a;

    @Override // androidx.lifecycle.f1
    public c1 a(Class cls) {
        try {
            return (c1) cls.newInstance();
        } catch (IllegalAccessException e16) {
            throw new RuntimeException("Cannot create an instance of " + cls, e16);
        } catch (InstantiationException e17) {
            throw new RuntimeException("Cannot create an instance of " + cls, e17);
        }
    }
}
