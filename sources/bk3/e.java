package bk3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f16832d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ e[] f16833e;

    static {
        e eVar = new e("USE_STATUS", 0);
        f16832d = eVar;
        e[] eVarArr = {eVar};
        f16833e = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f16833e.clone();
    }
}
