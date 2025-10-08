package gb1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f237070d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f237071e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b[] f237072f;

    static {
        b bVar = new b("FitToLayout", 0);
        f237070d = bVar;
        b bVar2 = new b("FitToMax", 1);
        f237071e = bVar2;
        b[] bVarArr = {bVar, bVar2};
        f237072f = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f237072f.clone();
    }
}
