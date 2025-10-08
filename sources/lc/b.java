package lc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f297392d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f297393e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f297394f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b[] f297395g;

    static {
        b bVar = new b("SUCCESS", 0);
        f297392d = bVar;
        b bVar2 = new b("CANCEL", 1);
        f297393e = bVar2;
        b bVar3 = new b("FAILURE", 2);
        f297394f = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        f297395g = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f297395g.clone();
    }
}
