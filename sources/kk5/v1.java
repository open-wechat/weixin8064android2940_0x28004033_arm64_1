package kk5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class v1 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ v1[] f291221d;

    static {
        v1[] v1VarArr = {new v1("CHECK_ONLY_LOWER", 0), new v1("CHECK_SUBTYPE_AND_LOWER", 1), new v1("SKIP_LOWER", 2)};
        f291221d = v1VarArr;
        wh5.b.a(v1VarArr);
    }

    public v1(String str, int i16) {
    }

    public static v1 valueOf(String str) {
        return (v1) Enum.valueOf(v1.class, str);
    }

    public static v1[] values() {
        return (v1[]) f291221d.clone();
    }
}
