package lq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f299244d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f299245e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b[] f299246f;

    static {
        b bVar = new b("Normal", 0);
        f299244d = bVar;
        b bVar2 = new b("Highlighted", 1);
        f299245e = bVar2;
        b[] bVarArr = {bVar, bVar2, new b("Disabled", 2)};
        f299246f = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f299246f.clone();
    }
}
