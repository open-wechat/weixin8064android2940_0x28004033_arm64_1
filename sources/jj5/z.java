package jj5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class z {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ z[] f280431d;

    static {
        z[] zVarArr = {new z("SOURCE", 0), new z("BINARY", 1)};
        f280431d = zVarArr;
        wh5.b.a(zVarArr);
    }

    public z(String str, int i16) {
    }

    public static z valueOf(String str) {
        return (z) Enum.valueOf(z.class, str);
    }

    public static z[] values() {
        return (z[]) f280431d.clone();
    }
}
