package gk1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ j[] f247866d;

    static {
        j[] jVarArr = {new j("CELL_TYPE_NATIVE", 0, 1), new j("CELL_TYPE_H5", 1, 2), new j("CELL_TYPE_WXA", 2, 3)};
        f247866d = jVarArr;
        wh5.b.a(jVarArr);
    }

    public j(String str, int i16, int i17) {
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f247866d.clone();
    }
}
