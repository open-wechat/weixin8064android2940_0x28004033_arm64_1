package ni5;

/* loaded from: classes11.dex */
public abstract class f4 {
    public static c4 a(di5.a aVar) {
        if (aVar != null) {
            return new c4(null, aVar);
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties", "lazySoft"));
    }
}
