package h00;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f257205d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f257206e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f257207f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ e[] f257208g;

    static {
        e eVar = new e("SUCCESS", 0);
        f257205d = eVar;
        e eVar2 = new e("CANCEL", 1);
        f257206e = eVar2;
        e eVar3 = new e("ERROR", 2);
        f257207f = eVar3;
        e[] eVarArr = {eVar, eVar2, eVar3};
        f257208g = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f257208g.clone();
    }
}
