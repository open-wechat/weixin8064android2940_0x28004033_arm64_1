package pj5;

/* loaded from: classes14.dex */
public class c extends e {
    public c(int i16) {
        super(i16, 1, null);
    }

    @Override // pj5.e
    /* renamed from: d */
    public Boolean c(int i16) {
        Boolean boolValueOf = Boolean.valueOf((i16 & (1 << this.f327801a)) != 0);
        if (boolValueOf != null) {
            return boolValueOf;
        }
        throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$BooleanFlagField", "get"));
    }

    public int e(Boolean bool) {
        if (bool.booleanValue()) {
            return 1 << this.f327801a;
        }
        return 0;
    }
}
