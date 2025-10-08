package gp0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f255099d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ b[] f255100e;

    static {
        b bVar = new b("Filter", 0, 5);
        f255099d = bVar;
        b[] bVarArr = {bVar};
        f255100e = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16, int i17) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f255100e.clone();
    }
}
