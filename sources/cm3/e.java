package cm3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ e[] f25268d;

    static {
        e[] eVarArr = {new e("PREPARE", 0), new e("PLAY", 1), new e("PAUSE", 2), new e("NOT_INIT", 3)};
        f25268d = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f25268d.clone();
    }
}
