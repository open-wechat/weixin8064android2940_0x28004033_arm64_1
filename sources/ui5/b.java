package ui5;

/* loaded from: classes14.dex */
public abstract class b implements a {

    /* renamed from: d, reason: collision with root package name */
    public final k f373282d;

    public b(k kVar) {
        if (kVar != null) {
            this.f373282d = kVar;
        } else {
            v(0);
            throw null;
        }
    }

    public static /* synthetic */ void v(int i16) {
        String str = i16 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i16 != 1 ? 3 : 2];
        if (i16 != 1) {
            objArr[0] = "annotations";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        }
        if (i16 != 1) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotatedImpl";
        } else {
            objArr[1] = "getAnnotations";
        }
        if (i16 != 1) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i16 == 1) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // ui5.a
    public k getAnnotations() {
        k kVar = this.f373282d;
        if (kVar != null) {
            return kVar;
        }
        v(1);
        throw null;
    }
}
