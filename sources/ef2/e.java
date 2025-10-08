package ef2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f220859d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f220860e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f220861f;

    /* renamed from: g, reason: collision with root package name */
    public static final e f220862g;

    /* renamed from: h, reason: collision with root package name */
    public static final e f220863h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ e[] f220864i;

    static {
        e eVar = new e("PORTRAIT", 0);
        f220859d = eVar;
        e eVar2 = new e("LANDSCAPE", 1);
        f220860e = eVar2;
        e eVar3 = new e("SQUARE", 2);
        f220861f = eVar3;
        e eVar4 = new e("MUSIC", 3);
        f220862g = eVar4;
        e eVar5 = new e("ERROR", 4);
        f220863h = eVar5;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5};
        f220864i = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f220864i.clone();
    }
}
