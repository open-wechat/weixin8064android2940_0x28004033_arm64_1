package gm2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final b f254554d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f254555e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f254556f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b[] f254557g;

    static {
        b bVar = new b("Undefined", 0);
        f254554d = bVar;
        b bVar2 = new b("UniComment", 1);
        f254555e = bVar2;
        b bVar3 = new b("FinderComment", 2);
        f254556f = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        f254557g = bVarArr;
        wh5.b.a(bVarArr);
    }

    public b(String str, int i16) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f254557g.clone();
    }
}
