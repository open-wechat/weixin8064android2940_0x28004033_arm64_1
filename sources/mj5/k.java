package mj5;

/* loaded from: classes14.dex */
public class k extends e {

    /* renamed from: b */
    public final /* synthetic */ m f305654b;

    public k(m mVar) {
        this.f305654b = mVar;
    }

    @Override // mj5.e
    public void g(String[] strArr) {
        if (strArr == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "data", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1", "visitEnd"));
        }
        this.f305654b.f305656a.f305663e = strArr;
    }
}
