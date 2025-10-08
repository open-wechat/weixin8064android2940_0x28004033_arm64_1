package mj5;

/* loaded from: classes14.dex */
public class g extends e {

    /* renamed from: b */
    public final /* synthetic */ h f305650b;

    public g(h hVar) {
        this.f305650b = hVar;
    }

    @Override // mj5.e
    public void g(String[] strArr) {
        if (strArr == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2", "visitEnd"));
        }
        this.f305650b.f305651a.f305664f = strArr;
    }
}
