package xw2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ e[] f427960d;

    static {
        e[] eVarArr = {new e("ON_DEFAULT", 0, 0), new e("ON_RESUME_UNKNOWN", 1, 1), new e("ON_RESUME_FROM_START_ACTIVITY", 2, 2), new e("ON_RESUME_FROM_NEW_INTENT", 3, 3), new e("ON_RESUME_FROM_MULTITASK", 4, 4), new e("ON_RESUME_FROM_APP_IN_MULTITASK", 5, 5), new e("ON_RESUME_FROM_APP_IN_SCREEN_OFF", 6, 6), new e("ON_RESUME_FROM_FLOATBALL", 7, 7), new e("ON_RESUME_FROM_SHORTCUT", 8, 8)};
        f427960d = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16, int i17) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f427960d.clone();
    }
}
