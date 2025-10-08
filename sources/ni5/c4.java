package ni5;

import java.lang.ref.SoftReference;

/* loaded from: classes14.dex */
public class c4 extends e4 implements di5.a {

    /* renamed from: e, reason: collision with root package name */
    public final di5.a f311635e;

    /* renamed from: f, reason: collision with root package name */
    public volatile SoftReference f311636f;

    public c4(Object obj, di5.a aVar) {
        if (aVar == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal", "<init>"));
        }
        this.f311636f = null;
        this.f311635e = aVar;
        if (obj != null) {
            this.f311636f = new SoftReference(obj);
        }
    }

    @Override // di5.a
    public Object invoke() {
        Object obj;
        SoftReference softReference = this.f311636f;
        Object obj2 = e4.f311649d;
        if (softReference != null && (obj = softReference.get()) != null) {
            if (obj == obj2) {
                return null;
            }
            return obj;
        }
        Object objInvoke = this.f311635e.invoke();
        if (objInvoke != null) {
            obj2 = objInvoke;
        }
        this.f311636f = new SoftReference(obj2);
        return objInvoke;
    }
}
