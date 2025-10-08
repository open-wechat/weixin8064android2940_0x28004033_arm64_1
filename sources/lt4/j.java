package lt4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class j {

    /* renamed from: e, reason: collision with root package name */
    public static final j f300487e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ j[] f300488f;

    /* renamed from: d, reason: collision with root package name */
    public final String f300489d;

    static {
        j jVar = new j("And", 0, "&");
        f300487e = jVar;
        j[] jVarArr = {jVar, new j("Or", 1, "|")};
        f300488f = jVarArr;
        wh5.b.a(jVarArr);
    }

    public j(String str, int i16, String str2) {
        this.f300489d = str2;
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f300488f.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f300489d;
    }
}
