package lq0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final e f299255d;

    /* renamed from: e, reason: collision with root package name */
    public static final e f299256e;

    /* renamed from: f, reason: collision with root package name */
    public static final e f299257f;

    /* renamed from: g, reason: collision with root package name */
    public static final e f299258g;

    /* renamed from: h, reason: collision with root package name */
    public static final e f299259h;

    /* renamed from: i, reason: collision with root package name */
    public static final e f299260i;

    /* renamed from: m, reason: collision with root package name */
    public static final e f299261m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ e[] f299262n;

    static {
        e eVar = new e("Skimming", 0);
        f299255d = eVar;
        e eVar2 = new e("StorySegmentGeneralEditing", 1);
        f299256e = eVar2;
        e eVar3 = new e("StorySegmentTrimPrepare", 2);
        f299257f = eVar3;
        e eVar4 = new e("StorySegmentTrimming", 3);
        f299258g = eVar4;
        e eVar5 = new e("AnchoredSegmentGeneralEditing", 4);
        f299259h = eVar5;
        e eVar6 = new e("AnchoredSegmentTrimPrepare", 5);
        f299260i = eVar6;
        e eVar7 = new e("AnchoredSegmentTrimming", 6);
        f299261m = eVar7;
        e[] eVarArr = {eVar, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7};
        f299262n = eVarArr;
        wh5.b.a(eVarArr);
    }

    public e(String str, int i16) {
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f299262n.clone();
    }
}
