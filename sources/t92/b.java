package t92;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f362740d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f362741e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b[] f362742f;

    static {
        b bVar = new b("Top", 0);
        f362740d = bVar;
        b bVar2 = new b("Bottom", 1);
        f362741e = bVar2;
        b[] bVarArr = {bVar, bVar2};
        f362742f = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f362742f.clone();
    }
}
