package h21;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class w2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ w2[] f258406d;

    static {
        w2[] w2VarArr = {new w2("STATUS_CHANGED", 0), new w2("HEIGHT_CHANGED", 1), new w2("OPEN", 2), new w2("CLOSE", 3), new w2("RElEASE", 4), new w2("RESUME", 5), new w2("PAUSE", 6)};
        f258406d = w2VarArr;
        wh5.b.a(w2VarArr);
    }

    public w2(String str, int i16) {
    }

    public static w2 valueOf(String str) {
        return (w2) Enum.valueOf(w2.class, str);
    }

    public static w2[] values() {
        return (w2[]) f258406d.clone();
    }
}
