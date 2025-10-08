package mj5;

/* loaded from: classes14.dex */
public class f extends e {

    /* renamed from: b */
    public final /* synthetic */ h f305649b;

    public f(h hVar) {
        this.f305649b = hVar;
    }

    @Override // mj5.e
    public void g(String[] strArr) {
        if (strArr == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1", "visitEnd"));
        }
        this.f305649b.f305651a.f305663e = strArr;
    }
}
