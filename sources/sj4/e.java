package sj4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public static final e f356833e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f356834f;

    /* renamed from: g, reason: collision with root package name */
    public static final e f356835g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ e[] f356836h;

    /* renamed from: d, reason: collision with root package name */
    public final int f356837d;

    static {
        e eVar = new e("ACTION_CACHE_VALID_NOT_NEED_DOWNLOAD", 0, 1);
        f356833e = eVar;
        e eVar2 = new e("ACTION_CACHE_EXPIRE_AND_DOWNLOAD", 1, 2);
        f356834f = eVar2;
        e eVar3 = new e("ACTION_NO_CACHE_AND_DOWNLOAD", 2, 3);
        f356835g = eVar3;
        e[] eVarArr = {eVar, eVar2, eVar3};
        f356836h = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16, int i17) {
        this.f356837d = i17;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f356836h.clone();
    }
}
