package ch3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f23822d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f23823e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f23824f;

    /* renamed from: g, reason: collision with root package name */
    public static final e f23825g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ e[] f23826h;

    static {
        e eVar = new e("Stranger", 0);
        f23822d = eVar;
        e eVar2 = new e("Verifying", 1);
        f23823e = eVar2;
        e eVar3 = new e("Added", 2);
        f23824f = eVar3;
        e eVar4 = new e("NeedVerify", 3);
        f23825g = eVar4;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4};
        f23826h = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f23826h.clone();
    }
}
