package h21;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class u2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ u2[] f258382d;

    static {
        u2[] u2VarArr = {new u2("EXPOSE", 0), new u2("CLICK_CLOSE", 1)};
        f258382d = u2VarArr;
        wh5.b.a(u2VarArr);
    }

    public u2(String str, int i16) {
    }

    public static u2 valueOf(String str) {
        return (u2) Enum.valueOf(u2.class, str);
    }

    public static u2[] values() {
        return (u2[]) f258382d.clone();
    }
}
