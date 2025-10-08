package u64;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f370292d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f370293e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f370294f;

    /* renamed from: g, reason: collision with root package name */
    public static final e f370295g;

    /* renamed from: h, reason: collision with root package name */
    public static final e f370296h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ e[] f370297i;

    static {
        e eVar = new e("Unknown", 0);
        f370292d = eVar;
        e eVar2 = new e("Started", 1);
        f370293e = eVar2;
        e eVar3 = new e("Pause", 2);
        f370294f = eVar3;
        e eVar4 = new e("Stop", 3);
        f370295g = eVar4;
        e eVar5 = new e("Seeking", 4);
        f370296h = eVar5;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5};
        f370297i = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f370297i.clone();
    }
}
