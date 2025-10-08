package mj5;

/* loaded from: classes14.dex */
public class l extends e {

    /* renamed from: b */
    public final /* synthetic */ m f305655b;

    public l(m mVar) {
        this.f305655b = mVar;
    }

    @Override // mj5.e
    public void g(String[] strArr) {
        if (strArr == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2", "visitEnd"));
        }
        this.f305655b.f305656a.f305664f = strArr;
    }
}
