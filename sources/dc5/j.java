package dc5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ j[] f210113d;

    static {
        j[] jVarArr = {new j("FIND_SOURCE", 0, 1), new j("CLOSE_GUIDE_SOURCE", 1, 2), new j("MESSAGE_SQUARE", 2, 3), new j("OTHER_SQUARE", 3, 4), new j("LIVE_END", 4, 6), new j("LIVE_END_SCROLL", 5, 7)};
        f210113d = jVarArr;
        wh5.b.a(jVarArr);
    }

    public j(String str, int i16, int i17) {
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f210113d.clone();
    }
}
