package fc5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f227797d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f227798e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f227799f;

    /* renamed from: g, reason: collision with root package name */
    public static final e f227800g;

    /* renamed from: h, reason: collision with root package name */
    public static final e f227801h;

    /* renamed from: i, reason: collision with root package name */
    public static final e f227802i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ e[] f227803m;

    static {
        e eVar = new e("FIND_PAGE_EXPOSE_PRELOAD", 0);
        f227797d = eVar;
        e eVar2 = new e("ENTER_PRELOAD", 1);
        f227798e = eVar2;
        e eVar3 = new e("TOUCH_PRELOAD", 2);
        f227799f = eVar3;
        e eVar4 = new e("KARA_PREDICT_PRELOAD", 3);
        f227800g = eVar4;
        e eVar5 = new e("CLOSE_GUIDE_PRELOAD", 4);
        f227801h = eVar5;
        e eVar6 = new e("SERVICE_NOTIFY_PRELOAD", 5);
        f227802i = eVar6;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5, eVar6};
        f227803m = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f227803m.clone();
    }
}
