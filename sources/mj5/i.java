package mj5;

/* loaded from: classes14.dex */
public class i extends e {

    /* renamed from: b */
    public final /* synthetic */ j f305652b;

    public i(j jVar) {
        this.f305652b = jVar;
    }

    @Override // mj5.e
    public void g(String[] strArr) {
        if (strArr == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1", "visitEnd"));
        }
        this.f305652b.f305653a.f305667i = strArr;
    }
}
