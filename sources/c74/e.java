package c74;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f20239d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ e[] f20240e;

    static {
        e eVar = new e("VIEW_DESTROY", 0);
        f20239d = eVar;
        e[] eVarArr = {eVar, new e("PRELOAD_FINISH", 1)};
        f20240e = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f20240e.clone();
    }
}
