package cl0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f24607d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f24608e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ b[] f24609f;

    static {
        b bVar = new b("Active", 0);
        f24607d = bVar;
        b bVar2 = new b("DeActive", 1);
        f24608e = bVar2;
        b[] bVarArr = {bVar, bVar2};
        f24609f = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f24609f.clone();
    }
}
