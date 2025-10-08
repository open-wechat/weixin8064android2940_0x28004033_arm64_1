package p55;

/* loaded from: classes12.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f324473a = new e();

    public final int a(Class cls) {
        kotlin.jvm.internal.o.g(cls, "cls");
        d dVar = (d) cls.getAnnotation(d.class);
        if (dVar != null) {
            return dVar.value();
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null) {
            return a(superclass);
        }
        return 1;
    }
}
