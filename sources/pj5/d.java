package pj5;

import uj5.w;

/* loaded from: classes14.dex */
public class d extends e {

    /* renamed from: c, reason: collision with root package name */
    public final w[] f327800c;

    /* JADX WARN: Illegal instructions before constructor call */
    public d(int i16, w[] wVarArr) {
        if (wVarArr == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "enumEntries", "kotlin/reflect/jvm/internal/impl/metadata/deserialization/Flags$EnumLiteFlagField", "bitWidth"));
        }
        int i17 = 1;
        int length = wVarArr.length - 1;
        if (length != 0) {
            for (int i18 = 31; i18 >= 0; i18--) {
                if (((1 << i18) & length) != 0) {
                    i17 = 1 + i18;
                }
            }
            throw new IllegalStateException("Empty enum: " + wVarArr.getClass());
        }
        super(i16, i17, null);
        this.f327800c = wVarArr;
    }

    @Override // pj5.e
    public Object c(int i16) {
        int i17 = (1 << this.f327802b) - 1;
        int i18 = this.f327801a;
        int i19 = (i16 & (i17 << i18)) >> i18;
        for (w wVar : this.f327800c) {
            if (wVar.getNumber() == i19) {
                return wVar;
            }
        }
        return null;
    }
}
