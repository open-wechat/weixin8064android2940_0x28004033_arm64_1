package jr4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ f[] f283254d;

    static {
        f[] fVarArr = {new f("Default", 0, 0), new f("Finder_MentionEntrance", 1, 1), new f("Finder_Entrance", 2, 2), new f("Other_Left", 3, 3), new f("Other_Right", 4, 4)};
        f283254d = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16, int i17) {
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f283254d.clone();
    }
}
