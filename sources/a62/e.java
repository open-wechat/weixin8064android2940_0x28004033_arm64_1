package a62;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f1403d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f1404e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f1405f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ e[] f1406g;

    static {
        e eVar = new e("UNINITIALIZED", 0);
        f1403d = eVar;
        e eVar2 = new e("SHOWING", 1);
        f1404e = eVar2;
        e eVar3 = new e("HIDE", 2);
        f1405f = eVar3;
        e[] eVarArr = {eVar, eVar2, eVar3};
        f1406g = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f1406g.clone();
    }
}
