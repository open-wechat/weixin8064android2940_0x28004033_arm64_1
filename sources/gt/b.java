package gt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f255611d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f255612e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b[] f255613f;

    static {
        b bVar = new b("Thumb", 0);
        f255611d = bVar;
        b bVar2 = new b("Data", 1);
        f255612e = bVar2;
        b[] bVarArr = {bVar, bVar2};
        f255613f = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f255613f.clone();
    }
}
