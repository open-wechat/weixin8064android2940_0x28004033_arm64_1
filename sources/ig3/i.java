package ig3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ i[] f269963d;

    static {
        i[] iVarArr = {new i("Hidden", 0, 0), new i("ShowApp", 1, 1), new i("Wxa", 2, 2)};
        f269963d = iVarArr;
        wh5.b.a(iVarArr);
    }

    public i(String str, int i16, int i17) {
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f269963d.clone();
    }
}
