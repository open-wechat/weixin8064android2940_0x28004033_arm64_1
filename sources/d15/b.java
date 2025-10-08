package d15;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f207473d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f207474e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b[] f207475f;

    static {
        b bVar = new b("ENTER", 0);
        f207473d = bVar;
        b bVar2 = new b("EXIT", 1);
        f207474e = bVar2;
        b[] bVarArr = {bVar, bVar2};
        f207475f = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f207475f.clone();
    }
}
