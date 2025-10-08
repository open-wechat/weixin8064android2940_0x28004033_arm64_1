package mk5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b[] f305697d;

    static {
        b[] bVarArr = {new b("ERROR_CLASS", 0, "<Error class: %s>"), new b("ERROR_FUNCTION", 1, "<Error function>"), new b("ERROR_SCOPE", 2, "<Error scope>"), new b("ERROR_MODULE", 3, "<Error module>"), new b("ERROR_PROPERTY", 4, "<Error property>"), new b("ERROR_TYPE", 5, "[Error type: %s]"), new b("PARENT_OF_ERROR_SCOPE", 6, "<Fake parent for error lexical scope>")};
        f305697d = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16, String str2) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f305697d.clone();
    }
}
