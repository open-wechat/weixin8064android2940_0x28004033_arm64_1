package v82;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f380202d;

    static {
        a[] aVarArr = {new a("LoadSoFail", 0, "loadSoFail"), new a("ResourceEmpty", 1, "ResourceEmpty"), new a("ParseResourceEmpty", 2, "ParseResourceEmpty"), new a("TimeOut", 3, "TimeOut")};
        f380202d = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, String str2) {
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f380202d.clone();
    }
}
