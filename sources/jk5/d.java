package jk5;

/* loaded from: classes14.dex */
public final class d extends u {
    public d(String str, k kVar, z zVar) {
        super(str, kVar, zVar);
    }

    @Override // jk5.u
    public t f(String str, Object obj) {
        if (str != null) {
            return new t(null, true);
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", oa.b.SOURCE, "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1", "recursionDetectedDefault"));
    }
}
